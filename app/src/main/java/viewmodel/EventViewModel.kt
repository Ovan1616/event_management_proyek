package com.example.eventmanagement.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventmanagement.api.RetrofitClient
import com.example.eventmanagement.model.Event
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Idle : UiState()
    object Loading : UiState()
    data class Success(val message: String = "") : UiState()
    data class Error(val message: String) : UiState()
}

class EventViewModel : ViewModel() {

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val events: StateFlow<List<Event>> = _events.asStateFlow()

    private val _uiState = MutableStateFlow<UiState>(UiState.Idle)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private val _selectedEvent = MutableStateFlow<Event?>(null)
    val selectedEvent: StateFlow<Event?> = _selectedEvent.asStateFlow()

    init {
        loadEvents()
    }

    // GET - Ambil semua events
    fun loadEvents() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.getAllEvents()
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 200) {
                        _events.value = apiResponse.data ?: emptyList()
                        _uiState.value = UiState.Success()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to load events")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    // GET - Ambil event by ID
    fun loadEventById(id: Int) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.getEventById(id)
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 200) {
                        _selectedEvent.value = apiResponse.data
                        _uiState.value = UiState.Success()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to load event")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    // POST - Tambah event baru
    fun createEvent(event: Event, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.createEvent(event)
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 201) {
                        _uiState.value = UiState.Success("Event created successfully")
                        loadEvents() // Refresh list
                        onSuccess()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to create event")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    // PUT - Update event
    fun updateEvent(id: Int, event: Event, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.updateEvent(id, event)
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 200) {
                        _uiState.value = UiState.Success("Event updated successfully")
                        loadEvents() // Refresh list
                        onSuccess()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to update event")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    // DELETE - Hapus event
    fun deleteEvent(id: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.deleteEvent(id)
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 200) {
                        _uiState.value = UiState.Success("Event deleted successfully")
                        loadEvents() // Refresh list
                        onSuccess()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to delete event")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    // TAMBAHKAN FUNCTION BARU INI
    // GET - Ambil events berdasarkan tanggal
    fun loadEventsByDate(date: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.apiService.getEventsByDate(date)
                if (response.isSuccessful && response.body() != null) {
                    val apiResponse = response.body()!!
                    if (apiResponse.status == 200) {
                        _events.value = apiResponse.data ?: emptyList()
                        _uiState.value = UiState.Success()
                    } else {
                        _uiState.value = UiState.Error(apiResponse.message)
                    }
                } else {
                    _uiState.value = UiState.Error("Failed to load events by date")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun clearSelectedEvent() {
        _selectedEvent.value = null
    }

    fun resetUiState() {
        _uiState.value = UiState.Idle
    }
}