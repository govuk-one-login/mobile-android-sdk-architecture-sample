package uk.gov.onelogin.libinit.sdk.internal

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import uk.gov.onelogin.libinit.libraries.di.SdkScope
import uk.gov.onelogin.libinit.libraries.di.ViewModelKey
import kotlin.reflect.KClass

/**
 * A [ViewModelProvider.Factory] that uses an injected map of [KClass] to [ViewModel] providers.
 *
 * Use [ViewModelKey] to contribute view models to this factory.
 */
@ContributesBinding(SdkScope::class)
@Inject
class ViewModelProviderFactory(
    private val graphFactory: ViewModelGraph.Factory,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: KClass<T>,
        extras: CreationExtras,
    ): T {
        val provider =
            graphFactory
                .createViewModelGraph(creationExtras = extras)
                .viewModelProviders[modelClass]
                ?: throw IllegalArgumentException("Unknown view model class $modelClass")

        return provider() as T
    }
}
