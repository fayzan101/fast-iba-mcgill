package com.example.app.presentation.feature.auth.login

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Lock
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
import androidx.compose.ui.text.style.TextAlign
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
fun LoginScreen(
    onNavigate: (String) -> Unit,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.loginSuccess) {
        if (state.loginSuccess) {
            viewModel.onLoginHandled()
            onNavigate(Routes.HOME)
        }
    }

    AuthScreenScaffold(
        title = stringResource(R.string.login_title),
        subtitle = stringResource(R.string.login_subtitle),
    ) {
        AuthTextField(
            value = state.studentId,
            onValueChange = viewModel::onStudentIdChange,
            label = stringResource(R.string.label_student_id),
            leadingIcon = Icons.Default.Badge,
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
            imeAction = ImeAction.Done,
            onImeAction = viewModel::signIn,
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

        Spacer(modifier = Modifier.height(8.dp))
        TextButton(
            onClick = { onNavigate(Routes.FORGOT_PASSWORD) },
            enabled = !state.isLoading,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = stringResource(R.string.action_forgot_password),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End,
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = viewModel::signIn,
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
                Text(stringResource(R.string.action_sign_in))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        TextButton(
            onClick = { onNavigate(Routes.SIGN_UP) },
            enabled = !state.isLoading,
        ) {
            Text(stringResource(R.string.action_no_account))
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = stringResource(R.string.demo_credentials),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
        )
    }
}
