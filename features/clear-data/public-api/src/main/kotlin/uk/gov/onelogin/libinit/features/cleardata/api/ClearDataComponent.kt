package uk.gov.onelogin.libinit.features.cleardata.api

import com.squareup.anvil.annotations.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Singleton

@Singleton
@ContributesTo(SdkSingletonScope::class)
interface ClearDataComponent {
    fun clearDataUseCase(): ClearDataUseCase
}
