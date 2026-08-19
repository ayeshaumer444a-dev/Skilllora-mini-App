package com.example.skillora.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skillora.components.WorkshopCard
import com.example.skillora.model.Workshop

private val Blue = Color(0xFF0868C9)
private val DarkText = Color(0xFF202124)
private val SecondaryText = Color(0xFF525967)
private val Background = Color(0xFFF9F9FC)

@Composable
fun SuccessScreen(
    workshops: List<Workshop>,
    onCategorySelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    val categories = listOf(
        "All",
        "Android",
        "UI/UX",
        "Cyber Security",
        "Public Speaking"
    )

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 22.dp
                )
        ) {

            Text(
                text = "Discover Workshops",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                maxLines = 1
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "Level up your skills with student-led sessions",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 16.sp,
                color = SecondaryText,
            )

            Spacer(
                modifier = Modifier.height(24.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),

                contentPadding = PaddingValues(
                    end = 10.dp
                )
            ) {

                items(categories) { category ->

                    FilterChip(

                        selected = selectedCategory == category,

                        onClick = {

                            selectedCategory = category

                            onCategorySelected(category)
                        },

                        label = {

                            Text(
                                text = category,
                                fontSize = 16.sp
                            )
                        },

                        shape = RoundedCornerShape(50.dp),

                        colors = FilterChipDefaults.filterChipColors(

                            selectedContainerColor = Blue,

                            selectedLabelColor = Color.White,

                            containerColor = Background,

                            labelColor = SecondaryText
                        ),

                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selectedCategory == category,
                            borderColor = Color(0xFFC4CCDC),
                            selectedBorderColor = Blue
                        )
                    )
                }
            }
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),

            verticalArrangement = Arrangement.spacedBy(20.dp),

            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                bottom = 24.dp
            )
        ) {

            items(
                items = workshops,
                key = { workshop ->
                    workshop.title
                }
            ) { workshop ->

                WorkshopCard(
                    workshop = workshop
                )
            }
        }
    }
}