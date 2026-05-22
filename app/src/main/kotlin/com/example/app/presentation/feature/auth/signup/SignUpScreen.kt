package com.example.app.presentation.feature.auth.signup

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.app.R
import com.example.app.presentation.components.AuthScreenScaffold
import com.example.app.presentation.components.AuthTextField
import com.example.app.presentation.navigation.Routes
import com.example.app.presentation.theme.UniGold
import com.example.app.presentation.theme.UniOnPrimary

@Composable
fun SignUpScreen(
    onNavigate: (String) -> Unit,
    viewModel: SignUpViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.signUpSuccess) {
        if (state.signUpSuccess) {
            viewModel.onSignUpHandled()
            onNavigate(Routes.HOME)
        }
    }

    AuthScreenScaffold(
        title = stringResource(R.string.sign_up_title),
        subtitle = stringResource(R.string.sign_up_subtitle),
    ) {
        AuthTextField(
            value = state.fullName,
            onValueChange = viewModel::onFullNameChange,
            label = stringResource(R.string.label_full_name),
            leadingIcon = Icons.Default.Person,
            enabled = !state.isLoading,
        )
        Spacer(modifier = Modifier.height(16.dp))
        AuthTextField(
            value = state.studentId,
            onValueChange = viewModel::onStudentIdChange,
            label = stringResource(R.string.label_student_id),
            leadingIcon = Icons.Default.Badge,
            enabled = !state.isLoading,
        )
        Spacer(modifier = Modifier.height(16.dp))
        AuthTextField(
            value = state.email,
            onValueChange = viewModel::onEmailChange,
            label = stringResource(R.string.label_email),
            leadingIcon = Icons.Default.Email,
            keyboardType = KeyboardType.Email,
            enabled = !state.isLoading,
        )
        Spacer(modifier = Modifier.height(16.dp))
        AuthTextField(
            value = state.password,
            onValueChange = viewModel::onPasswordChange,
            label = stringResource(R.string.label_password),
            leadingIcon = Icons.Default.Lock,
            isPassword = true,
            passwordVisible = state.passwordVisible,
            onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
            enabled = !state.isLoading,
        )
        Spacer(modifier = Modifier.height(16.dp))
        AuthTextField(
            value = state.confirmPassword,
            onValueChange = viewModel::onConfirmPasswordChange,
            label = stringResource(R.string.label_confirm_password),
            leadingIcon = Icons.Default.Lock,
            isPassword = true,
            passwordVisible = state.passwordVisible,
            onTogglePasswordVisibility = viewModel::onTogglePasswordVisibility,
            imeAction = ImeAction.Done,
            onImeAction = viewModel::signUp,
            enabled = !state.isLoading,
        )

        state.errorMessage?.let { message ->
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = viewModel::signUp,
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = UniOnPrimary,
            ),
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    color = UniGold,
                    strokeWidth = 2.dp,
                    modifier = Modifier.height(24.dp),
                )
            } else {
                Text(stringResource(R.string.action_sign_up))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        TextButton(
            onClick = { onNavigate(Routes.LOGIN) },
            enabled = !state.isLoading,
        ) {
            Text(stringResource(R.string.action_has_account))
        }
    }
}
