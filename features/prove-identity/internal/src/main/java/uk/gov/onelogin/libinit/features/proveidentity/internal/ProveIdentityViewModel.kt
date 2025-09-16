package uk.gov.onelogin.libinit.features.proveidentity.internal

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import uk.gov.onelogin.libinit.features.activesession.internalapi.GetActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkViewModelScope
import uk.gov.onelogin.libinit.libraries.di.ViewModelKey

@ContributesIntoMap(SdkViewModelScope::class, binding = binding<ViewModel>())
@ViewModelKey(ProveIdentityViewModel::class)
@Inject
internal class ProveIdentityViewModel(
    private val getActiveSessionUseCase: GetActiveSessionUseCase,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {
    fun isActiveSession() = getActiveSessionUseCase.execute()
}
