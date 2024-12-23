package uk.gov.onelogin.libinit.sdk.internal

import com.squareup.anvil.annotations.MergeComponent
import uk.gov.onelogin.libinit.libraries.di.SdkSingletonScope
import javax.inject.Singleton

@Singleton
@MergeComponent(SdkSingletonScope::class)
interface BaseSdkSingletonComponent {

    @MergeComponent.Factory
    interface Factory {
        fun create(): BaseSdkSingletonComponent
    }

    fun inject(sdkSingletonImpl: SdkSingletonImpl)
}