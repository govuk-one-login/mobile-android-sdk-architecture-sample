package uk.gov.onelogin.libinit.features.activesession.internalapi

import dev.zacsweers.metro.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Singleton

@Singleton
@ContributesTo(SdkSingletonScope::class)
interface ActiveSessionComponent {
    fun activeSessionStore(): ActiveSessionStore
}
