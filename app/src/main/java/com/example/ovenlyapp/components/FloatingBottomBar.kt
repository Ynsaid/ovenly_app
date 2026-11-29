package com.example.ovenlyapp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
    // Icons.Default is ImageVector and R.drawble is int so we have issues
    // to fix this issus we should use  sealed class

    val items = listOf(
        BottomNavItem.VectorIcon(Icons.Default.Home),
        BottomNavItem.DrawableIcon(R.drawable.menu_book_icon),
        BottomNavItem.DrawableIcon(R.drawable.bag_icon),
        BottomNavItem.DrawableIcon(R.drawable.favorite_icon),
        BottomNavItem.DrawableIcon(R.drawable.person_icon)
    )

    val bgColor = Color(0xFF121212) // bg of navBar
    val selectedColor = Color(0xFF9B4C2C) // color of selected item
    val unselectedColor = Color.Gray // color of unselected item

    Box(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        // row to display all items
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(bgColor)
                .padding(vertical = 12.dp, horizontal = 20.dp)
                .fillMaxWidth(0.95f),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // loop to display all items
            items.forEachIndexed { index, item ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { onItemSelected(index) }
                ) {
                    if (index == selectedIndex) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White, CircleShape)
                        )
                    }

                    when (item) {
                        is BottomNavItem.VectorIcon -> {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = null,
                                tint = if (index == selectedIndex) selectedColor else unselectedColor,
                                modifier = Modifier.size(if (index == selectedIndex) 20.dp else 24.dp)
                            )
                        }

                        is BottomNavItem.DrawableIcon -> {
                            Icon(
                                painter = painterResource(id = item.resId),
                                contentDescription = null,
                                tint = if (index == selectedIndex) selectedColor else unselectedColor,
                                modifier = Modifier.size(if (index == selectedIndex) 20.dp else 24.dp)
                            )
                        }
                    }
                }
            }

        }
    }
}