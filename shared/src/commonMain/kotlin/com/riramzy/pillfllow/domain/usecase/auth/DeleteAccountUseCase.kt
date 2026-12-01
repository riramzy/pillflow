package com.riramzy.pillfllow.domain.usecase.auth

import com.riramzy.pillfllow.data.local.database.PillFlowDatabase
import com.riramzy.pillfllow.domain.hardware.PlatformNotifier
import com.riramzy.pillfllow.domain.repo.AuthRepo
import com.riramzy.pillfllow.domain.session.SessionManager
import com.riramzy.pillfllow.utils.app.Result
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext

class DeleteAccountUseCase(
    private val authRepo: AuthRepo,
    private val sessionManager: SessionManager,
    private val database: PillFlowDatabase,
    private val platformNotifier: PlatformNotifier
) {
    fun isPasswordAccount(): Boolean = authRepo.isPasswordAccount()

    suspend operator fun invoke(password: String? = null): Result<Unit> {
        val result = authRepo.deleteAccount(password)

        if (result !is Result.Success) {
            return result
        } else {
            platformNotifier.cancelAllReminders()
            sessionManager.clearUser()

            withContext(Dispatchers.IO) {
                database.clearDatabase()
            }

            return Result.Success(Unit)
        }
    }
}