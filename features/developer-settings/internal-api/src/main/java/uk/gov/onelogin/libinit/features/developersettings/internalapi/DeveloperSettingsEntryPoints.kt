package uk.gov.onelogin.libinit.features.developersettings.internalapi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.zacsweers.metro.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.SdkScope

interface DeveloperSettingsEntryPoints {
    @Composable
    fun DeveloperSettingsCardEntryPoint(
        modifier: Modifier,
        debugCounter: Int,
        onClickDebugCounter: () -> Unit
    )
}

@ContributesTo(SdkScope::class)
interface DeveloperSettingsEntryPointsProviders {
    fun developerSettingsEntryPoints(): DeveloperSettingsEntryPoints
}
