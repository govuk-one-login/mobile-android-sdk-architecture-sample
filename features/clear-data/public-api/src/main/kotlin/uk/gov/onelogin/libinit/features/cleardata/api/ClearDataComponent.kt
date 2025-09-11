package uk.gov.onelogin.libinit.features.cleardata.api

import dev.zacsweers.metro.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Singleton

@Singleton
@ContributesTo(SdkSingletonScope::class)
interface ClearDataComponent {
    fun clearDataUseCase(): ClearDataUseCase
}
