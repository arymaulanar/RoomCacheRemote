import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.paopeye.data.constant.Pokemon.DEFAULT_LIMIT
import com.paopeye.data.datasource.DataStateBoundResource
import com.paopeye.data.datasource.cache.PokemonCacheDataSource
import com.paopeye.data.datasource.remote.PokemonRemoteDataSource
import com.paopeye.data.entity.PokemonEntity
import com.paopeye.data.entity.RemoteKeyEntity
import com.paopeye.domain.datastate.DataState
import com.paopeye.kit.extensions.*

@OptIn(ExperimentalPagingApi::class)
class PokemonListRemoteMediator(
    private val remoteDataSource: PokemonRemoteDataSource,
    private val cacheDataSource: PokemonCacheDataSource
) : RemoteMediator<Int, PokemonEntity>() {

    override suspend fun initialize(): InitializeAction {
        return InitializeAction.SKIP_INITIAL_REFRESH
    }

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, PokemonEntity>
    ): MediatorResult {
        return try {
            val offset = when (loadType) {
                LoadType.REFRESH -> {
                    val remoteKeys = getRemoteKeyClosestToCurrentPosition(state)
                    remoteKeys?.nextKey?.minus(DEFAULT_LIMIT).orEmpty()
                }

                LoadType.PREPEND -> {
                    val remoteKeys = getRemoteKeyForFirstItem(state)
                    val prevKey = remoteKeys?.prevKey
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    prevKey
                }

                LoadType.APPEND -> {
                    val remoteKeys = getRemoteKeyForLastItem(state)
                    val nextKey = remoteKeys?.nextKey
                        ?: return MediatorResult.Success(endOfPaginationReached = remoteKeys != null)
                    nextKey
                }
            }

            val response = remoteDataSource.getPokemonList(
                limit = state.config.pageSize,
                offset = offset
            )

            val pokemonList = response.data
            val endOfPaginationReached = pokemonList?.results?.isEmpty().orFalse()

            cacheDataSource.withTransaction {
                if (loadType == LoadType.REFRESH) {
                    cacheDataSource.clearRemoteKeys()
                    cacheDataSource.clearAllPokemon()
                }

                val keys = pokemonList?.results?.map { pokemon ->
                    RemoteKeyEntity(
                        id = pokemon.detailUrl?.extractPokemonId(),
                        prevKey = pokemonList.previous?.extractOffset(),
                        nextKey = pokemonList.next?.extractOffset()
                    )
                }

                cacheDataSource.saveRemoteKeys(keys.orEmpty())
                cacheDataSource.savePokemon(pokemonList?.results.orEmpty())
            }

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyClosestToCurrentPosition(
        state: PagingState<Int, PokemonEntity>
    ): RemoteKeyEntity? {
        return state.anchorPosition?.let { position ->
            state.closestItemToPosition(position)?.id?.let { id ->
                cacheDataSource.getRemoteKeyForId(id)
            }
        }
    }

    private suspend fun getRemoteKeyForFirstItem(
        state: PagingState<Int, PokemonEntity>
    ): RemoteKeyEntity? {
        return state.pages.firstOrNull { it.data.isNotEmpty() }?.data?.firstOrNull()
            ?.let { pokemon -> cacheDataSource.getRemoteKeyForId(pokemon.id.orEmptyIndex()) }
    }

    private suspend fun getRemoteKeyForLastItem(
        state: PagingState<Int, PokemonEntity>
    ): RemoteKeyEntity? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.data?.lastOrNull()
            ?.let { pokemon -> cacheDataSource.getRemoteKeyForId(pokemon.id.orEmptyIndex()) }
    }
}
