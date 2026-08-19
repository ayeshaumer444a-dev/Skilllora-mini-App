package com.example.skillora.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skillora.R
import com.example.skillora.model.Workshop
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WorkshopViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow<WorkshopUiState>(
            WorkshopUiState.Loading
        )

    val uiState: StateFlow<WorkshopUiState> =
        _uiState.asStateFlow()


    private val allWorkshops = listOf(

        Workshop(
            title = "Android App Development",
            instructor = "Muhammad Ismail",
            date = "Oct 24, 2024",
            seats = 15,
            totalSeats = 20,
            category = "Android",
            image = R.drawable.android_workshop
        ),

        Workshop(
            title = "UI/UX Bootcamp",
            instructor = "Afifa Iqbal",
            date = "Oct 26, 2024",
            seats = 5,
            totalSeats = 30,
            category = "UI/UX",
            image = R.drawable.uiux_workshop
        ),

        Workshop(
            title = "Cyber Security Lab",
            instructor = "Ayesha Umer",
            date = "Oct 28, 2024",
            seats = 12,
            totalSeats = 25,
            category = "Cyber Security",
            image = R.drawable.cyber_security
        ),

        Workshop(
            title = "Public Speaking",
            instructor = "Maryam Akhbar",
            date = "Oct 30, 2024",
            seats = 8,
            totalSeats = 20,
            category = "Public Speaking",
            image = R.drawable.public_speaking
        ),

        Workshop(
            title = "Advanced Android Development",
            instructor = "Muhammad Jamshaid",
            date = "Nov 2, 2024",
            seats = 10,
            totalSeats = 20,
            category = "Android",
            image = R.drawable.advanced_android
        )
    )

    init {
        loadWorkshops()
    }


    fun loadWorkshops() {

        viewModelScope.launch {

            _uiState.value =
                WorkshopUiState.Loading

            delay(2000)

            _uiState.value =
                WorkshopUiState.Success(
                    workshops = allWorkshops
                )
        }
    }


    fun retry() {
        loadWorkshops()
    }


    fun showErrorForDemo() {

        _uiState.value =
            WorkshopUiState.Error(
                message = "Unable to load workshops. Please try again."
            )
    }


    fun filterByCategory(category: String) {

        if (category == "All") {

            _uiState.value =
                WorkshopUiState.Success(
                    workshops = allWorkshops
                )

        } else {

            val filteredWorkshops =
                allWorkshops.filter {

                    it.category.equals(
                        category,
                        ignoreCase = true
                    )
                }

            _uiState.value =
                WorkshopUiState.Success(
                    workshops = filteredWorkshops
                )
        }
    }
}