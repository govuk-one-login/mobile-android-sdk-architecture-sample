package uk.gov.onelogin.libinit.features.activesession.internalapi

import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.SingleIn
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@ContributesTo(SdkSingletonScope::class)
interface ActiveSessionProviders {
    fun activeSessionStore(): ActiveSessionStore
}
