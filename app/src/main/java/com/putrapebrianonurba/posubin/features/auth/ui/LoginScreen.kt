package com.putrapebrianonurba.posubin.features.auth.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.putrapebrianonurba.posubin.R
import com.putrapebrianonurba.posubin.core.components.ErrorToast
import com.putrapebrianonurba.posubin.core.components.OutlinedTextField
import com.putrapebrianonurba.posubin.core.components.TextButton
import com.putrapebrianonurba.posubin.core.constants.AppConstants
import com.putrapebrianonurba.posubin.features.auth.presentation.LoginViewModel
import kotlinx.coroutines.delay

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: (String) -> Unit
) {
    // UI STATE
    val uiState by viewModel.uiState.collectAsState()

    // TOAST
    LaunchedEffect(uiState.errorMessage) {
        uiState.errorMessage?.let {
            delay(3000)
            viewModel.resetErrorMessage()
        }
    }

    // LOGIN
    LaunchedEffect(uiState.role) {
        if (uiState.role.isNotBlank()) {
            onLoginSuccess(uiState.role)
        }
    }

    // CONTAINER
    Box (
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(
                start = 14.dp,
                end = 14.dp,
                top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding(),
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 5.dp
            )
    ) {
        // CONTENT
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // WELCOMING TEXT
            Text(
                text = AppConstants.AUTHENTICATION_WELCOMING_TEXT,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Start,
                lineHeight = 25.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            // INFORMATION TEXT
            Text(
                text = AppConstants.AUTHENTICATION_INFORMATION_TEXT,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary,
                textAlign = TextAlign.Start,
                lineHeight = 17.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(15.dp))

            // ILLUSTRATION IMAGE
            Image(
                painter = painterResource(R.drawable.ic_authentication),
                contentDescription = R.drawable.ic_authentication.toString(),
                modifier = Modifier
                    .height(284.dp)
                    .width(256.dp),
            )

            Spacer(modifier = Modifier.height(15.dp))

            // FIELD INPUT (USERNAME & PASSWORD)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                OutlinedTextField(
                    value = uiState.username,
                    onValueChange = { viewModel.onUsernameChange(it) },
                    label = AppConstants.AUTHENTICATION_INPUT_FIELD_USERNAME_LABEL,
                    placeholder = AppConstants.AUTHENTICATION_INPUT_FIELD_USERNAME_PLACEHOLDER
                )

                OutlinedTextField(
                    isPassword = true,
                    value = uiState.password,
                    onValueChange = { viewModel.onPasswordChange(it) },
                    label = AppConstants.AUTHENTICATION_INPUT_FIELD_PASSWORD_LABEL,
                    placeholder = AppConstants.AUTHENTICATION_INPUT_FIELD_PASSWORD_PLACEHOLDER
                )
            }
        }
        
        // BUTTON
        TextButton(
            label = AppConstants.AUTHENTICATION_LOGIN_BUTTON_LABEL,
            modifier = Modifier.align(Alignment.BottomCenter),
            handleClick = { viewModel.performLogin() }
        )

        // TOAST
        AnimatedVisibility(
            visible = !uiState.errorMessage.isNullOrBlank(),
            enter = slideInVertically { it } + fadeIn(),
            exit = slideOutVertically { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp)
        ) {
            ErrorToast(message = uiState.errorMessage.orEmpty(),)
        }
    }
}