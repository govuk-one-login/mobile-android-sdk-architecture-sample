package uk.gov.onelogin.libinit.features.proveidentity.api

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import uk.gov.onelogin.libinit.features.proveidentity.internalapi.ProveIdentityEntryPointsProviders
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkGraph

/**
 * A card that allows a user to start proving their identity.
 *
 * If a user has already proved their identity, this card will not display.
 *
 * @param graph The state of the library.
 * @param modifier See [Modifier].
 */
@Composable
fun ProveIdentityCard(
    graph: SdkGraph,
    modifier: Modifier = Modifier,
) {
    (graph as ProveIdentityEntryPointsProviders).proveIdentityEntryPoints().ProveIdentityCard(
        modifier = modifier
    )
}