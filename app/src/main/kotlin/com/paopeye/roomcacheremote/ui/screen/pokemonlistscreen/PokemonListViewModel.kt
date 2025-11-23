package com.paopeye.roomcacheremote.ui.screen.pokemonlistscreen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.paopeye.domain.model.Pokemon
import com.paopeye.domain.repository.PokemonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonListViewModel @Inject constructor(
    pokemonRepository: PokemonRepository
) : ViewModel() {
    val pokemonPagingFlow: Flow<PagingData<Pokemon>> =
        pokemonRepository.observePokemons().onEach { value ->
            Log.d("FlowTrack", "Emitted: $value")
        }.flowOn(Dispatchers.IO)
            .cachedIn(viewModelScope)

//    private val _selectedPokemon = MutableStateFlow<PokemonDetail?>(null)
//    val selectedPokemon = _selectedPokemon.asStateFlow()

    private val _isLoadingDetail = MutableStateFlow(false)
    val isLoadingDetail = _isLoadingDetail.asStateFlow()

    fun loadPokemonDetail(name: String) {
        viewModelScope.launch {
            _isLoadingDetail.value = true
//            val result = repository.getPokemonDetail(name)
//            result.onSuccess {
//                _selectedPokemon.value = it
//            }
            _isLoadingDetail.value = false
        }
    }
}
