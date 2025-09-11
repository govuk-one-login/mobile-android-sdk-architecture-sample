package uk.gov.onelogin.libinit.features.selectphotoid.internal

import androidx.lifecycle.ViewModel
import dev.zacsweers.metro.ContributesIntoMap
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding
import uk.gov.onelogin.libinit.libraries.di.SdkViewModelScope
import uk.gov.onelogin.libinit.libraries.di.ViewModelKey

@ContributesIntoMap(SdkViewModelScope::class, binding = binding<ViewModel>())
@ViewModelKey(SelectPhotoIdViewModel::class)
@Inject
class SelectPhotoIdViewModel : ViewModel()