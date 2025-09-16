package uk.gov.onelogin.libinit.features.cleardata.api

import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.SingleIn
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@ContributesTo(SdkSingletonScope::class)
interface ClearDataProviders {
    fun clearDataUseCase(): ClearDataUseCase
}
