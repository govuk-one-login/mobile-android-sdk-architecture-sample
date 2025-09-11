package uk.gov.onelogin.libinit.features.proveidentity.internal

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import uk.gov.onelogin.libinit.features.activesession.internalapi.GetActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@BindingContainer
@ContributesTo(SdkScope::class)
object ProveIdentityViewModelBindings {
    const val FACTORY_NAME = "ProveIdentityViewModelFactory"

    @Provides
    @Named(FACTORY_NAME)
    public fun provideFactory(
        getActiveSessionUseCase: GetActiveSessionUseCase,
    ): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            ProveIdentityViewModel(
                getActiveSessionUseCase = getActiveSessionUseCase,
                savedStateHandle = createSavedStateHandle(),
            )
        }
    }
}
