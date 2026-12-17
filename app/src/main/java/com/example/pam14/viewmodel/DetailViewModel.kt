package com.example.pam14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam14.modeldata.UIStateSiswa
import com.example.pam14.modeldata.toUiStateSiswa
import com.example.pam14.repositori.RepositorySiswa
import com.example.pam14.view.route.DestinasiDetail
import kotlinx.coroutines.launch

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val itemId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    init {
        getSiswaById()
    }

    private fun getSiswaById() {
        viewModelScope.launch {
            repositorySiswa.getSiswaById(itemId)?.let { siswa ->
                uiStateSiswa = siswa.toUiStateSiswa(true)
            }
        }
    }

    suspend fun deleteSiswa() {
        repositorySiswa.deleteSiswa(itemId)
    }
}
