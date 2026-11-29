package com.example.ovenlyapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ovenlyapp.R
import com.example.ovenlyapp.Route
import com.example.ovenlyapp.ui.theme.Bg_Color_Primary
import com.example.ovenlyapp.ui.theme.Bg_color_Second
import com.example.ovenlyapp.ui.theme.Black
import com.example.ovenlyapp.ui.theme.Btn_Color
import com.example.ovenlyapp.ui.theme.Sub_Text_Color
import com.example.ovenlyapp.ui.theme.White

@Composable
fun HomeScreen(navController: NavHostController) {
    var searchText by remember { mutableStateOf("") }
    var selectedIndex by remember { mutableIntStateOf(0) }

    val allPizzas = listOf("Margherita", "Pepperoni", "Cheese Lovers")
    val vegetarianPizzas = listOf("Veggie Deluxe", "Mushroom Spinach", "Tomato Basil")
    val specials = listOf("BBQ Chicken", "Seafood Supreme", "Spicy Beef")

    val selectedList = when (selectedIndex) {
        0 -> allPizzas
        1 -> vegetarianPizzas
        2 -> specials
        else -> emptyList()
    }


    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        // الموقع والإشعارات
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Location",
                        color = Sub_Text_Color,
                        fontSize = 14.sp
                    )

                    Row(
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.location_icon),
                            contentDescription = "Location",
                            modifier = Modifier.size(16.dp),
                            tint = Bg_Color_Primary
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            text = "New York, USA",
                            color = Sub_Text_Color,
                            fontSize = 14.sp
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Icon(
                            painter = painterResource(id = R.drawable.arrow_down_icon),
                            contentDescription = "Dropdown",
                            modifier = Modifier.size(16.dp),
                            tint = Sub_Text_Color
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Bg_color_Second),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.notifications_icon),
                        contentDescription = "Notifications",
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        // شريط البحث
        item {
            SearchBar(
                searchText = searchText,
                onSearchTextChange = { searchText = it },
                onFilterClick = {
                    // Handle filter icon click
                }
            )
        }

        // بطاقة العرض الخاص
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(horizontal = 16.dp, vertical = 16.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.card_bg),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Special Offer",
                            color = Color.Black,
                            fontSize = 16.sp,
                            fontFamily = FontFamily(Font(R.font.poppins_bold))
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "Discount 20% off applied at checkout",
                            color = Sub_Text_Color,
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.poppins_regular))
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                // Handle button click
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Bg_Color_Primary,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(50.dp),
                            contentPadding = PaddingValues(
                                horizontal = 16.dp,
                                vertical = 0.dp
                            ),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Text(
                                text = "Order now",
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Image(
                        painter = painterResource(id = R.drawable.pizza_image_bg),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .height(180.dp)
                            .width(150.dp)
                    )
                }
            }
        }

        // عنوان Popular Pizza
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Popular Pizza",
                    color = Color.Black,
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.poppins_bold))
                )

                Text(
                    text = "See All",
                    color = Bg_Color_Primary,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.poppins_medium))
                )
            }
        }

        // أزرار التصنيفات
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                CategoryBtn(
                    selectedIndex = selectedIndex,
                    onItemSelected = { index ->
                        selectedIndex = index
                    }
                )
            }
        }

        // بطاقات البيتزا
        items(
            items = selectedList,
            key = { it }
        ) { pizza ->
            Box(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                PizzaCard(
                    pizzaName = pizza,
                    navController = navController
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchBar(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onFilterClick: () -> Unit
) {
    OutlinedTextField(
        value = searchText,
        onValueChange = onSearchTextChange,
        placeholder = {
            Text(text = "Search your favourite pizza")
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(50.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Bg_color_Second,
            unfocusedContainerColor = Bg_color_Second,
            focusedBorderColor = Bg_Color_Primary,
            unfocusedBorderColor = Color.Transparent
        ),
        trailingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.filter_icon),
                contentDescription = "Filter",
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        onFilterClick()
                    },
                tint = Color.Black
            )
        },
        leadingIcon = {
            Icon(
                painter = painterResource(id = R.drawable.search_icon),
                contentDescription = "Search",
                modifier = Modifier.size(24.dp),
                tint = Sub_Text_Color
            )
        }
    )
}

@Composable
fun CategoryBtn(
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    val selectedColor = Color(0xFF9B4C2C)
    val unselectedColor = Bg_color_Second
    val textColor = Color.White
    val textUnselectedBtn = Btn_Color

    val categories = listOf(
        "All Pizzas",
        "Vegetarian",
        "Specials"
    )

    Row(
        horizontalArrangement = Arrangement.spacedBy(28.dp, Alignment.Start),
        modifier = Modifier.fillMaxWidth()
    ) {
        categories.forEachIndexed { index, title ->
            val isSelected = index == selectedIndex

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(
                        if (isSelected) selectedColor else unselectedColor
                    )
                    .clickable {
                        onItemSelected(index)
                    }
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = title,
                    color = if (isSelected) textColor else textUnselectedBtn,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun PizzaCard(
    pizzaName: String,
    navController: NavHostController
) {
    val isFavorite = remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(128.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Bg_color_Second)
            .padding(horizontal = 16.dp)
            .clickable {
                navController.navigate(Route.Details)
            }
    ) {
        Row(
            modifier = Modifier.matchParentSize()
        ) {
            Image(
                painter = painterResource(id = R.drawable.pepperoni_pizza),
                contentDescription = pizzaName,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(128.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = pizzaName,
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_bold))
                    )

                    Icon(
                        painter = painterResource(
                            id = if (isFavorite.value) {
                                R.drawable.selected_heart_icon
                            } else {
                                R.drawable.unselected_heart_icon
                            }
                        ),
                        contentDescription = "Favorite",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) {
                                isFavorite.value = !isFavorite.value
                            }
                    )
                }

                Text(
                    text = "Offer valid today only",
                    color = Sub_Text_Color,
                    fontSize = 14.sp,
                    fontFamily = FontFamily(Font(R.font.poppins_regular))
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "20 min",
                        color = Sub_Text_Color,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_regular))
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "•",
                        color = Sub_Text_Color,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_regular))
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "4.5",
                        color = Sub_Text_Color,
                        fontSize = 14.sp,
                        fontFamily = FontFamily(Font(R.font.poppins_regular))
                    )

                    Icon(
                        painter = painterResource(id = R.drawable.star_icon),
                        contentDescription = "Rating",
                        modifier = Modifier.size(20.dp),
                        tint = Color.Unspecified
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row {
                        Text(
                            text = "$10.00",
                            color = Black,
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.poppins_bold))
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "25% Off",
                            color = White,
                            fontSize = 8.sp,
                            fontFamily = FontFamily(Font(R.font.poppins_regular)),
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(Bg_Color_Primary)
                                .padding(horizontal = 8.dp)
                        )
                    }
                    Icon(
                        painter = painterResource(id = R.drawable.add_icon),
                        contentDescription = "Add to cart",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}