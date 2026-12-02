package com.riramzy.pillfllow.ui.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.riramzy.pillfllow.data.local.entity.UserEntity
import com.riramzy.pillfllow.domain.repo.NotificationsRepo
import com.riramzy.pillfllow.ui.components.custom.PillFlowBottomNavBar
import com.riramzy.pillfllow.ui.components.custom.PillFlowButton
import com.riramzy.pillfllow.ui.components.custom.PillFlowCustomAlertDialog
import com.riramzy.pillfllow.ui.components.custom.PillFlowInputField
import com.riramzy.pillfllow.ui.components.custom.PillFlowLegalAndAccountCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowLoadingCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowScreenHeaderCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowSnackbar
import com.riramzy.pillfllow.ui.components.custom.PillFlowTopAppBar
import com.riramzy.pillfllow.ui.components.settings.PillFlowConnectedUserCard
import com.riramzy.pillfllow.ui.components.settings.PillFlowPairingCard
import com.riramzy.pillfllow.ui.components.settings.PillFlowPhysicsSensitivityCard
import com.riramzy.pillfllow.ui.components.settings.PillFlowUserProfileCard
import com.riramzy.pillfllow.ui.sheets.UpdateProfileSheet
import com.riramzy.pillfllow.ui.state.dashboard.PairedPatientUiModel
import com.riramzy.pillfllow.ui.state.settings.PatientSettingsAction
import com.riramzy.pillfllow.ui.state.settings.PatientSettingsState
import com.riramzy.pillfllow.ui.theme.PillFlowTheme
import com.riramzy.pillfllow.ui.viewmodel.settings.PatientSettingsViewModel
import com.riramzy.pillfllow.utils.app.Screen
import com.riramzy.pillfllow.utils.medication.ComplianceStatus
import com.riramzy.pillfllow.utils.physics.PhysicsSensitivity
import com.riramzy.pillfllow.utils.platform.copyToClipboard
import kotlinx.coroutines.launch
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PatientSettingsScreen(
    modifier: Modifier = Modifier,
    patientSettingsViewModel: PatientSettingsViewModel = koinViewModel(),
    notificationsRepo: NotificationsRepo = koinInject(),
    onNavigateToHome: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToPrescriptions: () -> Unit = {},
    onSignOutSuccess: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
) {
    val state by patientSettingsViewModel.state.collectAsStateWithLifecycle()
    val notificationState by notificationsRepo.state.collectAsStateWithLifecycle()

    PatientSettingsScreenContent(
        state = state,
        hasUnreadNotifications = notificationState.hasUnread,
        onAction = patientSettingsViewModel::onAction,
        onNavigateToHome = onNavigateToHome,
        onNavigateToHistory = onNavigateToHistory,
        onNavigateToPrescriptions = onNavigateToPrescriptions,
        onSignOutSuccess = onSignOutSuccess,
        onProfileClick = onProfileClick,
        onNotificationsClick = onNotificationsClick,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientSettingsScreenContent(
    modifier: Modifier = Modifier,
    state: PatientSettingsState = PatientSettingsState(),
    hasUnreadNotifications: Boolean = false,
    onAction: (PatientSettingsAction) -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToPrescriptions: () -> Unit = {},
    onSignOutSuccess: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
) {
    val coroutineScope = rememberCoroutineScope()

    var showSignOutDialog by remember { mutableStateOf(false) }

    if (showSignOutDialog) {
        PillFlowCustomAlertDialog(
            onDismissRequest = { showSignOutDialog = false },
            title = "Sign Out",
            body = {
                Text(
                    text = "Are you sure you want to sign out of your account?",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                PillFlowButton(
                    text = "Sign Out",
                    customColor = MaterialTheme.colorScheme.error,
                    customTextColor = MaterialTheme.colorScheme.onError,
                    onClick = {
                        showSignOutDialog = false
                        onAction(PatientSettingsAction.SignOut(onSignedOut = onSignOutSuccess))
                    }
                )
            },
            dismissButton = {
                PillFlowButton(
                    text = "Cancel",
                    customColor = MaterialTheme.colorScheme.surface,
                    customTextColor = MaterialTheme.colorScheme.onSurface,
                    onClick = { showSignOutDialog = false }
                )
            }
        )
    }

    var showUpdateProfileSheet by remember { mutableStateOf(false) }

    if (showUpdateProfileSheet) {
        ModalBottomSheet(
            onDismissRequest = { showUpdateProfileSheet = false },
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            UpdateProfileSheet(
                initialFirstName = state.user?.firstName ?: "",
                initialLastName = state.user?.lastName ?: "",
                initialEmail = state.userEmail,
                initialAvatar = state.user?.avatarRes ?: "avatar1",
                onSaveProfile = { firstName, lastName, email, avatar ->
                    onAction(
                        PatientSettingsAction.UpdateProfile(
                            firstName = firstName,
                            lastName = lastName,
                            email = email,
                            avatarRes = avatar
                        )
                    )
                    showUpdateProfileSheet = false
                },
            )
        }
    }

    var showUnlinkDialog by remember { mutableStateOf(false) }

    if (showUnlinkDialog) {
        PillFlowCustomAlertDialog(
            onDismissRequest = { showUnlinkDialog = false },
            title = "Unlink Caregiver",
            body = {
                Text(
                    text = "Are you sure you want to unlink ${state.connectedCaregiverName}?",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                PillFlowButton(
                    text = "Unlink",
                    customColor = MaterialTheme.colorScheme.tertiary,
                    customTextColor = MaterialTheme.colorScheme.tertiaryContainer,
                    onClick = {
                        showUnlinkDialog = false
                        onAction(PatientSettingsAction.UnlinkCaregiver)
                    }
                )
            },
            dismissButton = {
                PillFlowButton(
                    text = "Cancel",
                    customColor = MaterialTheme.colorScheme.surface,
                    customTextColor = MaterialTheme.colorScheme.onSurface,
                    onClick = { showUnlinkDialog = false }
                )
            }
        )
    }

    var showDeleteAccountDialog by remember { mutableStateOf(false) }

    if (showDeleteAccountDialog) {
        var passwordVisible by remember { mutableStateOf(false) }
        var deletePassword by remember { mutableStateOf("") }

        PillFlowCustomAlertDialog(
            onDismissRequest = {
                if (!state.isDeletingAccount) {
                    showDeleteAccountDialog = false
                    deletePassword = ""
                }
            },
            title = "Delete Account",
            body = {
                Column(verticalArrangement = Arrangement.spacedBy(15.dp)) {
                    Text(
                        text = "Are you sure you want to delete your account permanently?",
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 16.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (state.requiresPasswordToDelete) {
                        PillFlowInputField(
                            label = "Enter your password to confirm",
                            placeholder = "Enter your password",
                            value = deletePassword,
                            onValueChange = { deletePassword = it },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password,
                                imeAction = ImeAction.Done
                            ),
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                    contentDescription = "Visibility Toggle",
                                    modifier = Modifier
                                        .size(20.dp)
                                        .clickable { passwordVisible = !passwordVisible }
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

            },
            confirmButton = {
                PillFlowButton(
                    text = if (state.isDeletingAccount) "Deleting..." else "Delete",
                    isEnabled = !state.isDeletingAccount && (!state.requiresPasswordToDelete || deletePassword.isNotBlank()),
                    customColor = MaterialTheme.colorScheme.error,
                    customTextColor = MaterialTheme.colorScheme.onError,
                    onClick = {
                        onAction(
                            PatientSettingsAction.DeleteAccount(
                                password = deletePassword.takeIf { state.requiresPasswordToDelete },
                                onDeleted = onSignOutSuccess
                            )
                        )
                    }
                )
            },
            dismissButton = {
                PillFlowButton(
                    text = "Cancel",
                    isEnabled = !state.isDeletingAccount,
                    customColor = MaterialTheme.colorScheme.surface,
                    customTextColor = MaterialTheme.colorScheme.onSurface,
                    onClick = {
                        showDeleteAccountDialog = false
                        deletePassword = ""
                    }
                )
            }
        )
    }

    if (state.pendingSensitivity != null) {
        PillFlowCustomAlertDialog(
            onDismissRequest = { onAction(PatientSettingsAction.DismissSensitivityDialog) },
            title = "Change Dish Sensitivity",
            body = {
                Text(
                    text = "Are you sure you want to change the dish physics sensitivity to ${state.pendingSensitivity.label}?",
                    style = MaterialTheme.typography.bodySmall,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            },
            confirmButton = {
                PillFlowButton(
                    text = "Confirm",
                    onClick = { onAction(PatientSettingsAction.ConfirmChangeSensitivity) }
                )
            },
            dismissButton = {
                PillFlowButton(
                    text = "Cancel",
                    customColor = MaterialTheme.colorScheme.surface,
                    customTextColor = MaterialTheme.colorScheme.onSurface,
                    onClick = { onAction(PatientSettingsAction.DismissSensitivityDialog) }
                )
            }
        )
    }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.successMessage) {
        state.successMessage?.let { success ->
            snackbarHostState.showSnackbar(success)
            onAction(PatientSettingsAction.DismissSuccess)
        }
    }

    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
            onAction(PatientSettingsAction.DismissError)
        }
    }

    Scaffold(
        topBar = {
            PillFlowTopAppBar(
                hasUnreadNotifications = hasUnreadNotifications,
                onProfileClick = onProfileClick,
                onNotificationsClick = onNotificationsClick,
                modifier = Modifier.padding(15.dp)
            )
                 },
        floatingActionButton = {
            PillFlowBottomNavBar(
                selectedPage = Screen.Settings.route,
                onHomeClick = onNavigateToHome,
                onHistoryClick = onNavigateToHistory,
                onPrescriptionsClick = onNavigateToPrescriptions
                )
                               },
        floatingActionButtonPosition = FabPosition.Center,
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
            ) { data ->
                PillFlowSnackbar(
                    snackbarData = data,
                    isError = state.errorMessage != null
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier.statusBarsPadding()
    ) { innerPadding ->
        if (state.isLoading) {
            PillFlowLoadingCard(
                message = "Loading...",
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                contentPadding = PaddingValues(bottom = 100.dp),
            ) {
                item {
                    PillFlowScreenHeaderCard(
                        isStatic = true,
                        title = "Settings",
                        subtitle = "Link codes, sensor calibration & profile settings",
                        modifier = Modifier
                            .padding(horizontal = 15.dp)
                    )
                }

                item {
                    PillFlowUserProfileCard(
                        userName = state.userName,
                        userEmail = state.userEmail,
                        avatar = state.avatarRes,
                        onEditClick = { showUpdateProfileSheet = true },
                        onSignOutClick = { showSignOutDialog = true },
                        onDeleteAccountClick = { showDeleteAccountDialog = true },
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                }

                item {
                    if (state.hasActivePairing) {
                        PillFlowConnectedUserCard(
                            modifier = Modifier.padding(horizontal = 15.dp),
                            patient = PairedPatientUiModel(
                                id = state.connectedCaregiverId ?: "",
                                name = state.connectedCaregiverName,
                                relation = state.connectedCaregiverRelation.ifBlank { "Caregiver" },
                                status = ComplianceStatus.DEFAULT
                            ),
                            onUnlinkClick = { showUnlinkDialog = true },
                            isCaregiver = true
                        )
                    } else {
                        PillFlowPairingCard(
                            pairingCode = state.pairingCode,
                            onCopyClick = {
                                if (state.pairingCode.isNotBlank()) {
                                    copyToClipboard(state.pairingCode)
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar("Pairing code copied to clipboard")
                                    }
                                }
                            },
                            onRegenerateClick = { onAction(PatientSettingsAction.RegenerateCode) },
                            isRegenerating = state.isRegenerating,
                            modifier = Modifier.padding(horizontal = 15.dp)
                        )
                    }
                }

                item {
                    PillFlowPhysicsSensitivityCard(
                        selectedSensitivity = state.physicsSensitivity,
                        onSensitivitySelected = { onAction(PatientSettingsAction.RequestChangeSensitivity(it)) },
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                }

                item {
                    PillFlowLegalAndAccountCard(
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun PatientSettingsScreenPreview() {
    PillFlowTheme {
        PatientSettingsScreenContent(
            state = PatientSettingsState(
                user = UserEntity(
                    id = "1",
                    firstName = "John",
                    lastName = "Doe",
                    email = "johndoe@gmai.com",
                    phoneNumber = "1234567890",
                    avatarRes = "avatar1",
                    createdAt = 1234567890L,
                    userType = "PATIENT"
                ),
                userName = "John Doe",
                userEmail = "johndoe@gmai.com",
                pairingCode = "123456",
                physicsSensitivity = PhysicsSensitivity.NORMAL,
                hasActivePairing = true,
                activePairingId = "",
                connectedCaregiverId = "",
                connectedCaregiverName = "Ramzy",
                connectedCaregiverRelation = "Son",
                isLoading = false,
                isRegenerating = false,
                errorMessage = null
            )
        )
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES)
@Composable
fun PatientSettingsScreenPreviewDark() {
    PillFlowTheme {
        PatientSettingsScreenContent(
            state = PatientSettingsState(
                user = UserEntity(
                    id = "1",
                    firstName = "John",
                    lastName = "Doe",
                    email = "johndoe@gmai.com",
                    phoneNumber = "1234567890",
                    avatarRes = "avatar1",
                    createdAt = 1234567890L,
                    userType = "PATIENT"
                ),
                userName = "John Doe",
                userEmail = "johndoe@gmai.com",
                pairingCode = "123456",
                physicsSensitivity = PhysicsSensitivity.NORMAL,
                hasActivePairing = true,
                activePairingId = "",
                connectedCaregiverId = "",
                connectedCaregiverName = "Ramzy",
                connectedCaregiverRelation = "Son",
                isLoading = false,
                isRegenerating = false,
                errorMessage = null
            )
        )
    }
}