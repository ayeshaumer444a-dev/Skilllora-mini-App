package com.example.skillora.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Blue = Color(0xFF0868C9)
private val BottomBackground = Color(0xFFF3F2F7)

@Composable
fun BottomNavigationBar(
    selectedItem: Int = 0,
    onItemSelected: (Int) -> Unit = {}
) {

    val items = listOf(

        BottomNavItem(
            label = "Workshops",
            icon = Icons.Default.CalendarMonth
        ),

        BottomNavItem(
            label = "My Skills",
            icon = Icons.Default.Psychology
        ),

        BottomNavItem(
            label = "Saved",
            icon = Icons.Default.BookmarkBorder
        ),

        BottomNavItem(
            label = "Profile",
            icon = Icons.Default.Person
        )
    )

    NavigationBar(
        containerColor = BottomBackground
    ) {

        items.forEachIndexed { index, item ->

            NavigationBarItem(

                selected = selectedItem == index,

                onClick = {
                    onItemSelected(index)
                },

                icon = {

                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },

                label = {

                    Text(
                        text = item.label,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                },

                colors = NavigationBarItemDefaults.colors(

                    selectedIconColor = Blue,

                    selectedTextColor = Color(0xFF30343B),

                    indicatorColor = Color(0xFFDDEAFF),

                    unselectedIconColor = Color(0xFF5F6673),

                    unselectedTextColor = Color(0xFF5F6673)
                )
            )
        }
    }
}

private data class BottomNavItem(
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)