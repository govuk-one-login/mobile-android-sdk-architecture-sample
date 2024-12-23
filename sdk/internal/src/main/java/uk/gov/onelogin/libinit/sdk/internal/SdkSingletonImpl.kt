package uk.gov.onelogin.libinit.sdk.internal

import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataUseCase
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingletonComponent
import javax.inject.Inject

class SdkSingletonImpl : SdkSingleton {
    private val mergedComponent =
        DaggerMergedBaseSdkSingletonComponent.factory().create()

    override val component: SdkSingletonComponent = mergedComponent

    init {
        mergedComponent.inject(this)
    }

    @Inject
    lateinit var clearDataUseCase: ClearDataUseCase

    override fun clearData() =
        clearDataUseCase.clearData()
}