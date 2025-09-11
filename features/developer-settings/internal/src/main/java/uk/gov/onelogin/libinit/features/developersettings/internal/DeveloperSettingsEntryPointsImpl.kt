package uk.gov.onelogin.libinit.features.developersettings.internal

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Named
import uk.gov.onelogin.libinit.features.developersettings.internalapi.DeveloperSettingsEntryPoints
import uk.gov.onelogin.libinit.libraries.di.ActivityScope
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@ActivityScope
@ContributesBinding(SdkScope::class)
@Inject
class DeveloperSettingsEntryPointsImpl(
    @Named(DeveloperSettingsViewModelBindings.FACTORY_NAME)
    private val viewModelProviderFactory: ViewModelProvider.Factory,
) : DeveloperSettingsEntryPoints {
    @Composable
    override fun DeveloperSettingsCardEntryPoint(
        modifier: Modifier,
        debugCounter: Int,
        onClickDebugCounter: () -> Unit
    ) {
        DeveloperSettingsCard(
            viewModel = viewModel(factory = viewModelProviderFactory),
            modifier = modifier,
            debugCounter = debugCounter,
            onClickDebugCounter = onClickDebugCounter,
        )
    }
}