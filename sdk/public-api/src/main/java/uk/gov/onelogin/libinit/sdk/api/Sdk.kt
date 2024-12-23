package uk.gov.onelogin.libinit.sdk.api

import uk.gov.onelogin.libinit.sdk.sharedapi.SdkSingleton
import uk.gov.onelogin.libinit.sdk.internal.SdkSingletonImpl

object Sdk {
    fun createInstance(): SdkSingleton = SdkSingletonImpl()
}