package uk.gov.onelogin.libinit.features.developersettings.internal

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import uk.gov.onelogin.libinit.features.activesession.internalapi.CreateActiveSessionUseCase
import uk.gov.onelogin.libinit.features.activesession.internalapi.ExpireActiveSessionUseCase
import uk.gov.onelogin.libinit.features.activesession.internalapi.GetActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkViewModelScope
import uk.gov.onelogin.libinit.libraries.di.ViewModelKey

@ContributesIntoMap(SdkViewModelScope::class, binding = binding<ViewModel>())
@ViewModelKey(DeveloperSettingsViewModel::class)
@Inject
class DeveloperSettingsViewModel(
    private val getActiveSessionUseCase: GetActiveSessionUseCase,
    private val createActiveSessionUseCase: CreateActiveSessionUseCase,
    private val expireActiveSession: ExpireActiveSessionUseCase,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {
    fun isActiveSession(): Flow<Boolean> = getActiveSessionUseCase.execute()

    fun onExpireSessionClick() = viewModelScope.launch {
        expireActiveSession.execute()
    }

    fun onCreateSessionClick() = viewModelScope.launch {
        createActiveSessionUseCase.execute()
    }
}

