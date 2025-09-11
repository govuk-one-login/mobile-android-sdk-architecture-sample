package uk.gov.onelogin.libinit.features.developersettings.internal

import androidx.lifecycle.ViewModelProvider
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Named
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@ActivityScope
@ContributesTo(SdkScope::class)
interface DeveloperSettingsProviders {
    @Named(DeveloperSettingsViewModelBindings.FACTORY_NAME)
    fun viewModelProviderFactory(): ViewModelProvider.Factory
}

