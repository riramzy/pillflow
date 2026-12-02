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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
import com.riramzy.pillfllow.ui.components.custom.PillFlowEmptyStateCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowInputField
import com.riramzy.pillfllow.ui.components.custom.PillFlowLegalAndAccountCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowLoadingCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowScreenHeaderCard
import com.riramzy.pillfllow.ui.components.custom.PillFlowSnackbar
import com.riramzy.pillfllow.ui.components.custom.PillFlowTopAppBar
import com.riramzy.pillfllow.ui.components.settings.PillFlowConnectedUserCard
import com.riramzy.pillfllow.ui.components.settings.PillFlowPatientPairingCard
import com.riramzy.pillfllow.ui.components.settings.PillFlowUserProfileCard
import com.riramzy.pillfllow.ui.sheets.ConfirmPairingSheet
import com.riramzy.pillfllow.ui.sheets.UpdateProfileSheet
import com.riramzy.pillfllow.ui.state.dashboard.PairedPatientUiModel
import com.riramzy.pillfllow.ui.state.settings.CaregiverSettingsAction
import com.riramzy.pillfllow.ui.state.settings.CaregiverSettingsState
import com.riramzy.pillfllow.ui.theme.PillFlowTheme
import com.riramzy.pillfllow.ui.viewmodel.settings.CaregiverSettingsViewModel
import com.riramzy.pillfllow.utils.app.Screen
import com.riramzy.pillfllow.utils.platform.openPhoneDialer
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import pillfllow.shared.generated.resources.Res
import pillfllow.shared.generated.resources.avatar1
import pillfllow.shared.generated.resources.avatar2
import pillfllow.shared.generated.resources.user_patient

@Composable
fun CaregiverSettingsScreen(
    modifier: Modifier = Modifier,
    caregiverSettingsViewModel: CaregiverSettingsViewModel = koinViewModel(),
    notificationsRepo: NotificationsRepo = koinInject(),
    onNavigateToHome: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToPrescriptions: () -> Unit = {},
    onSignOutSuccess: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
) {
    val state by caregiverSettingsViewModel.state.collectAsStateWithLifecycle()
    val notificationState by notificationsRepo.state.collectAsStateWithLifecycle()

    CaregiverSettingsScreenContent(
        state = state,
        hasUnreadNotifications = notificationState.hasUnread,
        onAction = caregiverSettingsViewModel::onAction,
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
fun CaregiverSettingsScreenContent(
    modifier: Modifier = Modifier,
    state: CaregiverSettingsState = CaregiverSettingsState(),
    hasUnreadNotifications: Boolean = false,
    onAction: (CaregiverSettingsAction) -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onNavigateToHistory: () -> Unit = {},
    onNavigateToPrescriptions: () -> Unit = {},
    onSignOutSuccess: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onNotificationsClick: () -> Unit = {},
) {
    if (state.isConfirmSheetOpen) {
        ModalBottomSheet(
            onDismissRequest = { onAction(CaregiverSettingsAction.DismissConfirmSheet) },
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            ConfirmPairingSheet(
                patient = state.pendingPatientToLink,
                relation = state.relationInput,
                onRelationChange = { onAction(CaregiverSettingsAction.RelationChanged(it)) },
                onConfirmClick = { onAction(CaregiverSettingsAction.ConfirmLink) },
            )
        }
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
                        CaregiverSettingsAction.UpdateProfile(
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
                        onAction(CaregiverSettingsAction.SignOut(onSignedOut = onSignOutSuccess))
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

    var patientToUnlink by remember { mutableStateOf<PairedPatientUiModel?>(null) }

    if (patientToUnlink != null) {
        PillFlowCustomAlertDialog(
            onDismissRequest = { patientToUnlink = null },
            title = "Unlink Patient",
            body = {
                Text(
                    text = "Are you sure you want to unlink ${patientToUnlink?.name}?",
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
                        patientToUnlink?.let { patient ->
                            onAction(CaregiverSettingsAction.UnpairPatient(patient.id, patient.pairingId))
                        }
                        patientToUnlink = null
                    }
                )
            },
            dismissButton = {
                PillFlowButton(
                    text = "Cancel",
                    customColor = MaterialTheme.colorScheme.surface,
                    customTextColor = MaterialTheme.colorScheme.onSurface,
                    onClick = { patientToUnlink = null }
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
                            CaregiverSettingsAction.DeleteAccount(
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

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.errorMessage) {
        state.errorMessage?.let { error ->
            snackbarHostState.showSnackbar(error)
            onAction(CaregiverSettingsAction.DismissError)
        }
    }

    LaunchedEffect(state.successMessage) {
        state.successMessage?.let { success ->
            snackbarHostState.showSnackbar(success)
            onAction(CaregiverSettingsAction.DismissSuccess)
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
                        subtitle = "Caregiver link codes, active patients & profile settings",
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
                    PillFlowPatientPairingCard(
                        pairingCode = state.inputCode,
                        onCodeChange = { onAction(CaregiverSettingsAction.InputCodeChanged(it)) },
                        onLinkClick = { onAction(CaregiverSettingsAction.InitiateLink(state.inputCode)) },
                        modifier = Modifier.padding(horizontal = 15.dp)
                    )
                }

                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(20.dp),
                        horizontalAlignment = Alignment.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 15.dp)
                    ) {
                        Text(
                            text = "Active Patients",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )


                        if (state.activePatients.isEmpty()) {
                            PillFlowEmptyStateCard(
                                title = "No Linked Patients Yet",
                                description = "Enter a 6-digit code provided by your patient above to link accounts and monitor their daily adherence.",
                                icon = Res.drawable.user_patient
                            )
                        } else {
                            state.activePatients.forEach { patient ->
                                PillFlowConnectedUserCard(
                                    patient = patient,
                                    onPatientClick = {
                                        if (patient.phoneNumber.isNotBlank()) {
                                            openPhoneDialer(patient.phoneNumber)
                                        }
                                    },
                                    onUnlinkClick = { patientToUnlink = patient }
                                )
                            }
                        }
                    }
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
fun CaregiverSettingsScreenPreview() {
    PillFlowTheme {
        CaregiverSettingsScreenContent(
            state = CaregiverSettingsState(
                user = UserEntity(
                    id = "1",
                    firstName = "John",
                    lastName = "Doe",
                    email = "johndoe@gmai.com",
                    phoneNumber = "1234567890",
                    avatarRes = "avatar1",
                    createdAt = 1234567890L,
                    userType = "CAREGIVER"
                ),
                userName = "John Doe",
                userEmail = "johndoe@gmai.com",
                activePatients = listOf(
                    PairedPatientUiModel(
                        id = "1",
                        name = "Mary",
                        relation = "Mom",
                        avatar = Res.drawable.avatar2
                    ),
                    PairedPatientUiModel(
                        id = "2",
                        name = "John",
                        relation = "Dad",
                        avatar = Res.drawable.avatar1
                    ),
                ),
                isLoading = false,
                errorMessage = null
            )
        )
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES)
@Composable
fun CaregiverSettingsScreenPreviewDark() {
    PillFlowTheme {
        CaregiverSettingsScreenContent(
            state = CaregiverSettingsState(
                user = UserEntity(
                    id = "1",
                    firstName = "John",
                    lastName = "Doe",
                    email = "johndoe@gmai.com",
                    phoneNumber = "1234567890",
                    avatarRes = "avatar1",
                    createdAt = 1234567890L,
                    userType = "CAREGIVER"
                ),
                userName = "John Doe",
                userEmail = "johndoe@gmai.com",
                activePatients = listOf(
                    PairedPatientUiModel(
                        id = "1",
                        name = "Mary",
                        relation = "Mom",
                        avatar = Res.drawable.avatar2
                    ),
                    PairedPatientUiModel(
                        id = "2",
                        name = "John",
                        relation = "Dad",
                        avatar = Res.drawable.avatar1
                    ),
                ),
                isLoading = false,
                errorMessage = null
            )
        )
    }
}