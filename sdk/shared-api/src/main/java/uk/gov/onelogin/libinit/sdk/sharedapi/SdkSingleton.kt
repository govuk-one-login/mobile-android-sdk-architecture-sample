package uk.gov.onelogin.libinit.sdk.sharedapi

interface SdkSingleton {
    val component: SdkSingletonComponent
    fun clearData()
}