package com.devakisatya0003.mobproasesmen3.utils

import android.content.Context
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.ClearCredentialException
import androidx.credentials.exceptions.GetCredentialException
import com.devakisatya0003.mobproasesmen3.BuildConfig
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException

data class GoogleUserData(
    val name: String,
    val email: String,
    val photoUrl: String
)

class GoogleAuthHelper(private val context: Context) {

    suspend fun signIn(): GoogleUserData? {
        val googleIdOption: GetGoogleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(BuildConfig.API_KEY)
            .build()

        val request: GetCredentialRequest = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        return try {
            val credentialManager = CredentialManager.create(context)
            val result = credentialManager.getCredential(context, request)
            handleSignIn(result)
        } catch (e: GetCredentialException) {
            null
        }
    }

    private fun handleSignIn(result: GetCredentialResponse): GoogleUserData? {
        val credential = result.credential
        if (credential is androidx.credentials.CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
            return try {
                val googleId = GoogleIdTokenCredential.createFrom(credential.data)
                GoogleUserData(
                    name = googleId.displayName ?: "",
                    email = googleId.id,
                    photoUrl = googleId.profilePictureUri?.toString() ?: ""
                )
            } catch (e: GoogleIdTokenParsingException) {
                null
            }
        }
        return null
    }

    suspend fun signOut() {
        try {
            val credentialManager = CredentialManager.create(context)
            credentialManager.clearCredentialState(ClearCredentialStateRequest())
        } catch (e: ClearCredentialException) {
            // ignore
        }
    }
}