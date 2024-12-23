package uk.gov.onelogin.libinit.features.cleardata.internal

import com.squareup.anvil.annotations.ContributesBinding
import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataUseCase
import uk.gov.onelogin.libinit.features.activesession.internalapi.ActiveSessionStore
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Inject

@ContributesBinding(SdkSingletonScope::class)
class ClearDataUseCaseImpl @Inject constructor(
    private val activeSessionStore: ActiveSessionStore
): ClearDataUseCase {
    override fun clearData() {
        activeSessionStore.write(false)
    }
}