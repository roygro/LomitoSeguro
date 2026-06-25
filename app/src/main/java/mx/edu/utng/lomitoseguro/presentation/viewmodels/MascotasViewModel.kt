package mx.edu.utng.lomitoseguro.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import mx.edu.utng.lomitoseguro.data.models.Mascota
import mx.edu.utng.lomitoseguro.data.repository.MascotaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MascotasViewModel(
    private val repository: MascotaRepository
) : ViewModel() {

    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun loadMascotas(ownerId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.getMascotas(ownerId)
            result.onSuccess { mascotas ->
                _mascotas.value = mascotas
            }.onFailure { error ->
                _error.value = error.message
            }

            _isLoading.value = false
        }
    }

    fun createMascota(mascota: Mascota) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.createMascota(mascota)
            result.onSuccess { newMascota ->
                _mascotas.value = _mascotas.value + newMascota
            }.onFailure { error ->
                _error.value = error.message
            }

            _isLoading.value = false
        }
    }

    fun deleteMascota(id: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = repository.deleteMascota(id)
            result.onSuccess {
                _mascotas.value = _mascotas.value.filter { it.id != id }
            }.onFailure { error ->
                _error.value = error.message
            }

            _isLoading.value = false
        }
    }
}