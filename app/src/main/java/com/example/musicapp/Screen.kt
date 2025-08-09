package com.example.musicapp

import androidx.annotation.DrawableRes

sealed class Screen(val title: String, val route: String) {
    sealed class BottomBarScreen(
        bTitle: String, bRoute: String, @DrawableRes val icon: Int
    ) : Screen(bTitle, bRoute) {
        object Home : BottomBarScreen(
            bTitle = "Home",
            bRoute = "home",
            icon = com.example.musicapp.R.drawable.baseline_home_24
        )
        object Search : BottomBarScreen(
            bTitle = "Browse",
            bRoute = "browse",
            icon = com.example.musicapp.R.drawable.baseline_manage_search_24
        )
        object Library : BottomBarScreen(
            bTitle = "Library",
            bRoute = "library",
            icon = com.example.musicapp.R.drawable.baseline_library_music_24
        )
    }
    sealed class DrawerScreen(dTitle: String, dRoute: String,@DrawableRes val icon: Int)
        : Screen(dTitle, dRoute) {
        object Account : DrawerScreen(
            dTitle = "Account",
            dRoute = "account",
            icon = com.example.musicapp.R.drawable.ic_account
        )
        object Subscriptions : DrawerScreen(
            dTitle = "Subscriptions",
            dRoute = "subscriptions",
            icon = com.example.musicapp.R.drawable.baseline_approval_24
        )
        object AddAccount : DrawerScreen(
            dTitle = "Add Account",
            dRoute = "add_account",
            icon = com.example.musicapp.R.drawable.ic_addaccount
        )
        object Settings : DrawerScreen(
            dTitle = "Settings",
            dRoute = "settings",
            icon = com.example.musicapp.R.drawable.baseline_display_settings_24
        )
    }

}
val ScreensInBottomBar = listOf(
    Screen.BottomBarScreen.Home,
    Screen.BottomBarScreen.Search,
    Screen.BottomBarScreen.Library
)
val ScreensInDrawer = listOf(
    Screen.DrawerScreen.Account,
    Screen.DrawerScreen.Subscriptions,
    Screen.DrawerScreen.AddAccount,
    Screen.DrawerScreen.Settings
)