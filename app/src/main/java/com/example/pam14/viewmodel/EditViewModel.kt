package com.example.pam14.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam14.modeldata.DetailSiswa
import com.example.pam14.modeldata.UIStateSiswa
import com.example.pam14.modeldata.toDataSiswa
import com.example.pam14.modeldata.toUiStateSiswa
import com.example.pam14.repositori.RepositorySiswa
import com.example.pam14.view.route.DestinasiDetail
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositorySiswa: RepositorySiswa
) : ViewModel() {
    private val itemId: Long = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    init {
        viewModelScope.launch {
            repositorySiswa.getSiswaById(itemId)?.let { siswa ->
                uiStateSiswa = siswa.toUiStateSiswa(true)
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = detailSiswa.nama.isNotBlank() && detailSiswa.alamat.isNotBlank() && detailSiswa.telpon.isNotBlank()
        )
    }

    suspend fun updateSiswa() {
        if (uiStateSiswa.isEntryValid) {
            repositorySiswa.updateSiswa(uiStateSiswa.detailSiswa.toDataSiswa())
        }
    }
}
