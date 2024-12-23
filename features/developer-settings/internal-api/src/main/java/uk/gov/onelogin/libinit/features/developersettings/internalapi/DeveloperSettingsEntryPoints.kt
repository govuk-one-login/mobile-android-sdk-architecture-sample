package uk.gov.onelogin.libinit.features.developersettings.internalapi

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.squareup.anvil.annotations.ContributesTo
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope

interface DeveloperSettingsEntryPoints {
    @Composable
    fun DeveloperSettingsCardEntryPoint(
        modifier: Modifier,
        debugCounter: Int,
        onClickDebugCounter: () -> Unit
    )
}

@ActivityScope
@ContributesTo(SdkScope::class)
interface DeveloperSettingsEntryPointsComponent {
    fun developerSettingsEntryPoints(): DeveloperSettingsEntryPoints
}
