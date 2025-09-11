package uk.gov.onelogin.libinit.features.activesession.internal

import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import timber.log.Timber
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionStore
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@SingleIn(SdkSingletonScope::class)
@ContributesBinding(SdkSingletonScope::class)
@Inject
class InMemoryActiveSessionStore() : ActiveSessionStore {
    private var isActiveSession: MutableStateFlow<Boolean> = MutableStateFlow(false)
    override fun read(): StateFlow<Boolean> =
        isActiveSession.asStateFlow()

    override fun write(value: Boolean) {
        Timber.d("Writing $value to active session store")
        isActiveSession.value = value
    }
}

