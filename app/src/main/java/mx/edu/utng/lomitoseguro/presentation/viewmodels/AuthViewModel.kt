package mx.edu.utng.lomitoseguro.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import mx.edu.utng.lomitoseguro.data.models.Usuario
import mx.edu.utng.lomitoseguro.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _usuario = MutableStateFlow<Usuario?>(null)
    val usuario: StateFlow<Usuario?> = _usuario.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun login(correo: String, contrasena: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = authRepository.login(correo, contrasena)
            result.onSuccess { usuario ->
                _usuario.value = usuario
            }.onFailure { error ->
                _error.value = error.message
            }

            _isLoading.value = false
        }
    }

    fun register(nombre: String, correo: String, telefono: String, contrasena: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            val result = authRepository.register(nombre, correo, telefono, contrasena)
            result.onSuccess { usuario ->
                _usuario.value = usuario
            }.onFailure { error ->
                _error.value = error.message
            }

            _isLoading.value = false
        }
    }

    fun logout() {
        _usuario.value = null
    }
}