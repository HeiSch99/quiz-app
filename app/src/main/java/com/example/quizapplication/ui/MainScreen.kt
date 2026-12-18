package com.example.quizapplication.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.quizapplication.BottomNavItem
import com.example.quizapplication.R
import com.example.quizapplication.ui.theme.QuizApplicationTheme

@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    val navItemList = listOf(
        BottomNavItem(R.string.home, R.drawable.home_icon),
        BottomNavItem(R.string.add_quiz, R.drawable.add_circle_icon),
        BottomNavItem(R.string.library, R.drawable.book_icon)
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = true,
                        onClick = { },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.home_icon),
                                contentDescription = stringResource(R.string.home)
                            )
                        },
                        /*label = {
                            Text(text = navItem.label)
                        }*/
                    )
                }
            }
        }
    ) { innerPadding ->
        ContentScreen(modifier = Modifier.padding(innerPadding))

    }
}

@Composable
fun ContentScreen(modifier: Modifier = Modifier) { /* TODO */ }

@Preview(showSystemUi = true)
@Composable
fun MainScreenPreviews() {
    QuizApplicationTheme {
        Surface {
            MainScreen()
        }
    }
}