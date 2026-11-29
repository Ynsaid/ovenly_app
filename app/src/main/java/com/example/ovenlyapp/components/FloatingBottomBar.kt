package com.example.ovenlyapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ovenlyapp.R
import com.example.ovenlyapp.screens.BottomNavItem

@Composable
fun FloatingBottomBar(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    val items = listOf(
        BottomNavItem.VectorIcon(Icons.Default.Home),
        BottomNavItem.DrawableIcon(R.drawable.menu_book_icon),
        BottomNavItem.DrawableIcon(R.drawable.bag_icon),
        BottomNavItem.DrawableIcon(R.drawable.favorite_icon),
        BottomNavItem.DrawableIcon(R.drawable.person_icon)
    )

    val bgColor = Color(0xFF121212)
    val iconColor = Color.White

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .clip(RoundedCornerShape(50.dp))
                .background(bgColor)
                .padding(horizontal = 12.dp),

            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            items.forEachIndexed { index, item ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable {
                            onItemSelected(index)
                        },
                    contentAlignment = Alignment.Center
                ) {

                    when (item) {

                        is BottomNavItem.VectorIcon -> {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = null,
                                tint = iconColor,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        is BottomNavItem.DrawableIcon -> {
                            Icon(
                                painter = painterResource(
                                    id = item.resId
                                ),
                                contentDescription = null,
                                tint = iconColor,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
