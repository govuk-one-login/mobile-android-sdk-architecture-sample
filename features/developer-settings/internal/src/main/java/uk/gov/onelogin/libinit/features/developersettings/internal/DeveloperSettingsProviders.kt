package uk.gov.onelogin.libinit.features.developersettings.internal

import androidx.lifecycle.ViewModelProvider
import dev.zacsweers.metro.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@ContributesTo(SdkScope::class)
interface DeveloperSettingsProviders {
    fun viewModelProviderFactory(): ViewModelProvider.Factory
}

