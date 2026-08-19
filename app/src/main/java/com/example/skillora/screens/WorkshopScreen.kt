package com.example.skillora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skillora.components.BottomNavigationBar
import com.example.skillora.viewmodel.WorkshopUiState
import com.example.skillora.viewmodel.WorkshopViewModel

private val SkilloraBackground = Color(0xFFF9F9FC)
private val SkilloraBlue = Color(0xFF0868C9)
private val SecondaryText = Color(0xFF4E5563)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkshopScreen(
    workshopViewModel: WorkshopViewModel = viewModel(),
    showDemoErrorButton: Boolean = false
) {

    val uiState by
    workshopViewModel.uiState.collectAsState()

    Scaffold(

        containerColor = SkilloraBackground,

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Skillora",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        color = SkilloraBlue
                    )
                },

                navigationIcon = {

                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = "Skillora",
                        tint = SecondaryText
                    )
                },

                actions = {

                    if (showDemoErrorButton) {

                        IconButton(
                            onClick = {
                                workshopViewModel
                                    .showErrorForDemo()
                            }
                        ) {

                            Text(
                                text = "!"
                            )
                        }
                    }

                    IconButton(
                        onClick = {}
                    ) {

                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = SecondaryText
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SkilloraBackground
                )
            )
        },

        bottomBar = {

            BottomNavigationBar(
                selectedItem = 0
            )
        }

    ) { paddingValues ->

        when (val state = uiState) {

            is WorkshopUiState.Loading -> {

                LoadingScreen(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            SkilloraBackground
                        )
                        .padding(paddingValues)
                )
            }

            is WorkshopUiState.Success -> {

                SuccessScreen(
                    workshops = state.workshops,

                    onCategorySelected = { category ->

                        workshopViewModel
                            .filterByCategory(category)
                    },

                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )
            }

            is WorkshopUiState.Error -> {

                ErrorScreen(
                    message = state.message,

                    onRetry = {
                        workshopViewModel.retry()
                    },

                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            SkilloraBackground
                        )
                        .padding(paddingValues)
                )
            }
        }
    }
}