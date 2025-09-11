package uk.gov.onelogin.libinit.features.developersettings.api

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import uk.gov.onelogin.libinit.features.developersettings.internalapi.DeveloperSettingsEntryPointsProviders
import uk.gov.onelogin.libinit.sdk.sharedapi.SdkGraph

/**
 * A card that allows a user to access developer settings for the library.
 *
 * @param graph The state of the library.
 * @param modifier See [Modifier].
 */
@Composable
fun DeveloperSettingsCard(
    graph: SdkGraph,
    modifier: Modifier = Modifier,
    debugCounter: Int,
    onClickDebugCounter: () -> Unit,
) {
    (graph as DeveloperSettingsEntryPointsProviders).developerSettingsEntryPoints().DeveloperSettingsCardEntryPoint(
        modifier = modifier,
        debugCounter = debugCounter,
        onClickDebugCounter = onClickDebugCounter,
    )
}