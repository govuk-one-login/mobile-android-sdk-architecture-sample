package uk.gov.onelogin.libinit.sdk.internal

import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.createGraphFactory
import uk.gov.onelogin.libinit.features.cleardata.api.ClearDataUseCase
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingletonGraph

class SdkSingletonImpl : SdkSingleton {
    private val baseGraph =
        createGraphFactory<BaseSdkSingletonGraph.Factory>().create()

    override val graph: SdkSingletonGraph = baseGraph as SdkSingletonGraph

    init {
        baseGraph.inject(this)
    }

    @Inject
    lateinit var clearDataUseCase: ClearDataUseCase

    override fun clearData() =
        clearDataUseCase.clearData()
}