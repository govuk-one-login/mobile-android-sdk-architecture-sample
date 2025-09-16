package uk.gov.onelogin.libinit.sdk.internal

import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.SingleIn
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope

@DependencyGraph(SdkSingletonScope::class)
interface BaseSdkSingletonGraph {

    @DependencyGraph.Factory
    interface Factory {
        fun create(): BaseSdkSingletonGraph
    }

    fun inject(sdkSingletonImpl: SdkSingletonImpl)
}