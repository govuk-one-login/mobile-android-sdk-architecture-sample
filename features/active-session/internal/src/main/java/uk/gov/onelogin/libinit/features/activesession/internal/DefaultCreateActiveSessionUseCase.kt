package uk.gov.onelogin.libinit.features.activesession.internal

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionApi
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionStore
import uk.gov.onelogin.libinit.features.activesession.internalapi.CreateActiveSessionUseCase
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@ContributesBinding(SdkScope::class)
@Inject
class DefaultCreateActiveSessionUseCase(
    private val activeSessionApi: ActiveSessionApi,
    private val activeSessionStore: ActiveSessionStore,
) : CreateActiveSessionUseCase {
    override fun execute() {
        activeSessionApi.createActiveSession()
        activeSessionStore.write(true)
    }
}

