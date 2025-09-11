package uk.gov.onelogin.libinit.features.cleardata.api

import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.SingleIn
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@SingleIn(SdkSingletonScope::class)
@ContributesTo(SdkSingletonScope::class)
interface ClearDataComponent {
    fun clearDataUseCase(): ClearDataUseCase
}
