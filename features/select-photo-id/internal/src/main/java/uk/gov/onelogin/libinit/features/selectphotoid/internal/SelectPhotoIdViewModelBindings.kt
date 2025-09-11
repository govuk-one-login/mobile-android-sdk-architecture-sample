package uk.gov.onelogin.libinit.features.selectphotoid.internal

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.zacsweers.metro.BindingContainer
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Named
import dev.zacsweers.metro.Provides
import uk.gov.onelogin.libinit.libraries.di.SdkScope

@BindingContainer
@ContributesTo(SdkScope::class)
object SelectPhotoIdViewModelBindings {
    const val FACTORY_NAME = "SelectPhotoIdViewModelFactory"

    @Provides
    @Named(FACTORY_NAME)
    public fun provideFactory(): ViewModelProvider.Factory = viewModelFactory {
        initializer {
            SelectPhotoIdViewModel()
        }
    }
}
