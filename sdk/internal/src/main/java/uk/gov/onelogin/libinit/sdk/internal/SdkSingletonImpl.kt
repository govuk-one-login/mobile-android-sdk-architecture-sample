package uk.gov.onelogin.libinit.sdk.internal

import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.createGraphFactory
import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataUseCase
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingletonComponent

class SdkSingletonImpl : SdkSingleton {
    private val mergedComponent =
        createGraphFactory<BaseSdkSingletonComponent.Factory>().create()

    override val component: SdkSingletonComponent = mergedComponent as SdkSingletonComponent

    init {
        mergedComponent.inject(this)
    }

    @Inject
    lateinit var clearDataUseCase: ClearDataUseCase

    override fun clearData() =
        clearDataUseCase.clearData()
}