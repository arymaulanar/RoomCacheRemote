package com.paopeye.data.mapper

import androidx.paging.PagingSource
import androidx.paging.PagingState

class PagingSourceMapper<Key : Any, From : Any, To : Any>(
    private val original: PagingSource<Key, From>,
    private val mapper: (From) -> To
) : PagingSource<Key, To>() {

    init {
        original.registerInvalidatedCallback {
            this.invalidate()
        }
    }

    override fun getRefreshKey(state: PagingState<Key, To>): Key? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey ?: anchorPage?.nextKey
        }
    }

    override suspend fun load(params: LoadParams<Key>): LoadResult<Key, To> {
        return when (val result = original.load(params)) {
            is LoadResult.Page -> {
                LoadResult.Page(
                    data = result.data.map(mapper),
                    prevKey = result.prevKey,
                    nextKey = result.nextKey,
                    itemsBefore = result.itemsBefore,
                    itemsAfter = result.itemsAfter
                )
            }
            is LoadResult.Error -> LoadResult.Error(result.throwable)
            is LoadResult.Invalid -> LoadResult.Invalid()
        }
    }
}
