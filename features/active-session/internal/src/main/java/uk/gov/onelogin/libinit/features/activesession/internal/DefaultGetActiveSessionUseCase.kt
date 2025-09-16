package uk.gov.onelogin.libinit.features.activesession.internal

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import kotlinx.coroutines.flow.StateFlow
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionApi
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionStore
import uk.gov.onelogin.libinit.features.activesession.internalapi.GetActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@ContributesBinding(SdkScope::class)
@Inject
class DefaultGetActiveSessionUseCase(
    private val activeSessionApi: ActiveSessionApi,
    private val activeSessionStore: ActiveSessionStore,
) : GetActiveSessionUseCase {
    override fun execute(): StateFlow<Boolean> {
        val isActiveSession = activeSessionApi.getActiveSession()
        activeSessionStore.write(isActiveSession)

        return activeSessionStore.read()
    }
}

