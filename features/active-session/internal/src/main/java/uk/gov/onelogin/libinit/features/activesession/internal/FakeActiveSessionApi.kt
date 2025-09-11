package uk.gov.onelogin.libinit.features.activesession.internal

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionApi
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope
import uk.gov.onelogin.libinit.libraries.network.AuthenticatedHttpClient

@ActivityScope
@ContributesBinding(SdkScope::class)
@Inject
class FakeActiveSessionApi(
    private val authenticatedHttpClient: AuthenticatedHttpClient,
) : ActiveSessionApi {
    override fun getActiveSession(): Boolean =
        authenticatedHttpClient.makeAuthenticatedCall(
            request = "get-active-session"
        )

    override fun createActiveSession() {
        authenticatedHttpClient.makeAuthenticatedCall(
            request = "create-active-session"
        )
    }

    override fun expireActiveSession() {
        authenticatedHttpClient.makeAuthenticatedCall(
            request = "expire-active-session"
        )
    }
}

