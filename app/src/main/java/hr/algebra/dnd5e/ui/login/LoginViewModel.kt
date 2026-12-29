package hr.algebra.dnd5e.ui.login


import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import hr.algebra.dnd5e.Dnd5eApplication
import hr.algebra.dnd5e.framework.toUserMessage
import hr.algebra.dnd5e.repository.AuthRepository
import kotlinx.coroutines.launch


data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val username: String = "",
    val isRegister: Boolean=false,
    val isLoading: Boolean = false,
    val error: String? = null
)
class LoginViewModel(private val authRepository: AuthRepository) : ViewModel() {

    var uiState by mutableStateOf(LoginUiState())
        private set

    val passwordState = TextFieldState()

    fun onEmailChange(value: String) {
        uiState= uiState.copy(email = value, error=null)
    }

    fun onUsernameChange(value: String) {
        uiState= uiState.copy(username = value, error=null)
    }

    fun toggleMode(){
        uiState= uiState.copy(isRegister = !uiState.isRegister)
    }


    fun submit(){
        viewModelScope.launch{
            uiState= uiState.copy(isLoading = true, error=null)
            try {
                if(uiState.isRegister){
                    authRepository.register(uiState.email, uiState.password, uiState.username)
                }else{
                    authRepository.login(uiState.email, passwordState.text.toString())
                }
                }catch (e: Exception){
                    uiState= uiState.copy(error=e.toUserMessage())
            }finally {
                uiState=uiState.copy(isLoading = false)
            }

        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Dnd5eApplication
                LoginViewModel(app.repositoryFactory.authRepository)
            }
        }
    }
}
