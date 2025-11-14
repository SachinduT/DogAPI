
package com.example.dogviewer.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dogviewer.data.network.DogApi // Check this import
import kotlinx.coroutines.launch
import java.io.IOException

class DogViewModel : ViewModel() {

    private val _photoUrls = mutableStateListOf<String>()
    val photoUrls: List<String> = _photoUrls

    var isLoading by mutableStateOf(false)
        private set
    var hasError by mutableStateOf(false)
        private set

    init {
        loadMorePhotos()
    }

    fun loadMorePhotos(count: Int = 10) {
        if (isLoading) return

        viewModelScope.launch {
            isLoading = true
            hasError = false
            try {
                val newPhotos = DogApi.retrofitService.getRandomPhotos(count)
                _photoUrls.addAll(newPhotos.photoUrls)
            } catch (e: IOException) {
                hasError = true
            } catch (e: Exception) {
                hasError = true
            } finally {
                isLoading = false
            }
        }
    }
}
