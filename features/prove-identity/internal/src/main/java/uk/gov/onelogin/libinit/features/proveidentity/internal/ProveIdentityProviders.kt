package uk.gov.onelogin.libinit.features.proveidentity.internal

import androidx.lifecycle.ViewModelProvider
import dev.zacsweers.metro.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope
import uk.gov.onelogin.libinit.features.proveidentity.internalapi.ProveIdentityNavGraphProvider

@ActivityScope
@ContributesTo(SdkScope::class)
interface ProveIdentityProviders {
    fun proveIdentityViewModelFactory(): ViewModelProvider.Factory

    fun proveIdentityNavGraphProviders(): Set<ProveIdentityNavGraphProvider>
}
