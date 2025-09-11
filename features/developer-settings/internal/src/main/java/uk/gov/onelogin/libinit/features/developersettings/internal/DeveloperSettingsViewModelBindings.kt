package uk.gov.onelogin.libinit.features.developersettings.internal

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import uk.gov.onelogin.libinit.features.activesession.internalapi.CreateActiveSessionUseCase
import uk.gov.onelogin.libinit.features.activesession.internalapi.ExpireActiveSessionUseCase
import uk.gov.onelogin.libinit.features.activesession.internalapi.GetActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@BindingContainer
@ContributesTo(SdkScope::class)
object DeveloperSettingsViewModelBindings {
    const val FACTORY_NAME = "DeveloperSettingsViewModelFactory"

    @Provides
    @Named(FACTORY_NAME)
    public fun provideFactory(
        toggleActiveSession: ExpireActiveSessionUseCase,
        getActiveSessionUseCase: GetActiveSessionUseCase,
        createActiveSessionUseCase: CreateActiveSessionUseCase,
    ): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            DeveloperSettingsViewModel(
                expireActiveSession = toggleActiveSession,
                getActiveSessionUseCase = getActiveSessionUseCase,
                createActiveSessionUseCase = createActiveSessionUseCase,
                savedStateHandle = createSavedStateHandle()
            )
        }
    }
}
