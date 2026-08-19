package com.example.skillora.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skillora.model.Workshop

private val SkilloraBlue = Color(0xFF0868C9)
private val DarkText = Color(0xFF202124)
private val SecondaryText = Color(0xFF5F6673)
private val BadgeColor = Color(0xFFDDE6F4)
private val ProgressBackground = Color(0xFFE1E1E5)

@Composable
fun WorkshopCard(
    workshop: Workshop,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            // Workshop Image
            Image(
                painter = painterResource(
                    id = workshop.image
                ),
                contentDescription = workshop.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(
                        RoundedCornerShape(
                            topStart = 15.dp,
                            topEnd = 15.dp
                        )
                    ),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                // Category
                Text(
                    text = workshop.category,
                    modifier = Modifier
                        .background(
                            color = BadgeColor,
                            shape = RoundedCornerShape(5.dp)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 6.dp
                        ),
                    fontSize = 13.sp,
                    color = SecondaryText,
                    fontWeight = FontWeight.Medium
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // Workshop Name
                Text(
                    text = workshop.title,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText,
                    lineHeight = 32.sp
                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                // Instructor
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Instructor",
                        tint = SecondaryText
                    )

                    Text(
                        text = workshop.instructor,
                        modifier = Modifier.padding(
                            start = 10.dp
                        ),
                        fontSize = 16.sp,
                        color = SecondaryText
                    )
                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // Date
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "Date",
                        tint = SecondaryText
                    )

                    Text(
                        text = workshop.date,
                        modifier = Modifier.padding(
                            start = 10.dp
                        ),
                        fontSize = 16.sp,
                        color = SecondaryText
                    )
                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // Seats
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Groups,
                        contentDescription = "Seats",
                        tint = SecondaryText
                    )

                    Text(
                        text = "Seats: ${workshop.seats}/${workshop.totalSeats}",
                        modifier = Modifier.padding(
                            start = 10.dp
                        ),
                        fontSize = 16.sp,
                        color = SecondaryText
                    )
                }

                Spacer(
                    modifier = Modifier.height(20.dp)
                )

                // Progress Bar
                LinearProgressIndicator(
                    progress = {
                        (
                                workshop.seats.toFloat() /
                                        workshop.totalSeats.toFloat()
                                ).coerceIn(0f, 1f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(9.dp),
                    color = SkilloraBlue,
                    trackColor = ProgressBackground
                )

                Spacer(
                    modifier = Modifier.height(22.dp)
                )

                // Register Button
                Button(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SkilloraBlue
                    )
                ) {

                    Text(
                        text = "Register",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}