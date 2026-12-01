package com.riramzy.pillfllow.di

import com.riramzy.pillfllow.ui.viewmodel.auth.AuthViewModel
import com.riramzy.pillfllow.ui.viewmodel.dashboard.CaregiverDashboardViewModel
import com.riramzy.pillfllow.ui.viewmodel.dashboard.PatientDashboardViewModel
import com.riramzy.pillfllow.ui.viewmodel.history.HistoryViewModel
import com.riramzy.pillfllow.ui.viewmodel.notifications.NotificationsViewModel
import com.riramzy.pillfllow.ui.viewmodel.prescriptions.CaregiverPrescriptionsViewModel
import com.riramzy.pillfllow.ui.viewmodel.prescriptions.PatientPrescriptionsViewModel
import com.riramzy.pillfllow.ui.viewmodel.settings.CaregiverSettingsViewModel
import com.riramzy.pillfllow.ui.viewmodel.settings.PatientSettingsViewModel
import com.riramzy.pillfllow.ui.viewmodel.splash.SplashViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule: Module = module {
    viewModel {
        SplashViewModel(
            resolveStartDestinationUseCase = get()
        )
    }

    viewModel {
        AuthViewModel(
            signInUseCase = get(),
            signUpUseCase = get(),
            socialAuthBridge = get(),
            socialSignInUseCase = get(),
            completeSocialProfileUseCase = get(),
            getIncompleteAuthSessionUseCase = get()
        )
    }

    viewModel {
        PatientDashboardViewModel(
            observeCurrentUserUseCase = get(),
            getPendingDosesForUserUseCase = get(),
            logDoseTakenUseCase = get(),
            getPhysicsSensitivityUseCase = get(),
            getDoseHistoryForUserUseCase = get(),
            syncAndMaintainScheduleUseCase = get(),
            notificationsRepo = get(),
            getMedicationsForUserUseCase = get(),
            skipDoseUseCase = get(),
            logPrnDoseUseCase = get()
        )
    }

    viewModel {
        PatientPrescriptionsViewModel(
            observeCurrentUserUseCase = get(),
            getMedicationsForUserUseCase = get(),
            getPendingDosesForUserUseCase = get(),
            savePrescriptionUseCase = get(),
            deletePrescriptionUseCase = get(),
            syncAndMaintainScheduleUseCase = get(),
            refillPrescriptionUseCase = get()
        )
    }

    viewModel {
        PatientSettingsViewModel(
            observeCurrentUserUseCase = get(),
            getPatientPairingStatusUseCase = get(),
            generatePairingCodeUseCase = get(),
            updateUserProfileUseCase = get(),
            logoutUseCase = get(),
            getPhysicsSensitivityUseCase = get(),
            setPhysicsSensitivityUseCase = get(),
            unlinkPatientUseCase = get(),
            deleteAccountUseCase = get()
        )
    }

    viewModel {
        CaregiverDashboardViewModel(
            observeCurrentUserUseCase = get(),
            getCaregiverPatientsUseCase = get(),
            getPendingDosesForUserUseCase = get(),
            nudgePatientUseCase = get(),
            getDoseHistoryForUserUseCase = get(),
            sessionManager = get(),
            syncAndMaintainScheduleUseCase = get(),
            getPendingDosesForPatientsUseCase = get(),
            getMedicationsForUserUseCase = get()
        )
    }

    viewModel {
        CaregiverPrescriptionsViewModel(
            observeCurrentUserUseCase = get(),
            getCaregiverPatientsUseCase = get(),
            getPendingDosesForUserUseCase = get(),
            getMedicationsForUserUseCase = get(),
            savePrescriptionUseCase = get(),
            deletePrescriptionUseCase = get(),
            sessionManager = get(),
            syncAndMaintainScheduleUseCase = get(),
            refillPrescriptionUseCase = get()
        )
    }

    viewModel {
        CaregiverSettingsViewModel(
            observeCurrentUserUseCase = get(),
            getCaregiverPatientsUseCase = get(),
            initiatePairingUseCase = get(),
            confirmPairingUseCase = get(),
            unlinkPatientUseCase = get(),
            updateUserProfileUseCase = get(),
            logoutUseCase = get(),
            deleteAccountUseCase = get()
        )
    }

    viewModel {
        HistoryViewModel(
            observeCurrentUserUseCase = get(),
            getCaregiverPatientsUseCase = get(),
            getDoseHistoryForUserUseCase = get(),
            sessionManager = get(),
            syncAndMaintainScheduleUseCase = get()
        )
    }

    viewModel {
        NotificationsViewModel(
            notificationsRepo = get()
        )
    }
}