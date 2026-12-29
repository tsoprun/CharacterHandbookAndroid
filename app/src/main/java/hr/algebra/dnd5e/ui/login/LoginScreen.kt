package hr.algebra.dnd5e.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable

fun LoginScreen(viewModel: LoginViewModel = viewModel(factory = LoginViewModel.Factory)) {

    val state = viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = if (state.isRegister) "Register" else "Log in",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(Modifier.height(24.dp))


    if(state.isRegister){
        OutlinedTextField(
            value = state.username,
            onValueChange=viewModel::onUsernameChange,
            label = { Text("Username") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
    }

    OutlinedTextField(
        value = state.email,
        onValueChange=viewModel::onEmailChange,
        label = { Text("Email") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(12.dp))


    OutlinedTextField(
        value = state.password,
        onValueChange=viewModel::onPasswordChange,
        label = { Text("Password") },
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = Modifier.fillMaxWidth()
    )


    state.error?.let{
        Spacer(Modifier.height(12.dp))
        Text(it, color = MaterialTheme.colorScheme.error)
    }


    Spacer(Modifier.height(24.dp))
    Button(
        onClick = viewModel::submit,
        enabled = !state.isLoading,
        modifier=Modifier.fillMaxWidth()
    ) {
        if(state.isLoading)
            CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
        else
        Text(if (state.isRegister) "Register" else "Log in")
    }

    TextButton(onClick = viewModel::toggleMode, modifier=Modifier.fillMaxWidth())  {
        Text(if (state.isRegister) "Already have an account? Log in" else "Register")
    }
    }
}