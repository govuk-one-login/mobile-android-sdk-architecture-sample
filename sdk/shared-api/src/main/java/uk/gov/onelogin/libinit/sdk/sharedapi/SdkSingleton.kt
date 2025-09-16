package uk.gov.onelogin.libinit.sdk.sharedapi

interface SdkSingleton {
    val graph: SdkSingletonGraph
    fun clearData()
}