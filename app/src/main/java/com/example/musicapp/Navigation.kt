package com.example.musicapp

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(
    navController: NavController,
    viewModel: MainViewModel,
    paddingValues: PaddingValues
){
  NavHost(
      navController = navController as NavHostController,
      startDestination = Screen.BottomBarScreen.Home.route,
      modifier = Modifier.padding(paddingValues)
  ) {

      composable(Screen.BottomBarScreen.Home.route){
            Home()
      }
      composable(Screen.BottomBarScreen.Search.route){
            BrowseScreen()
      }
      composable(Screen.BottomBarScreen.Library.route){
            LibraryScreen()
      }


      composable(Screen.DrawerScreen.Account.route){
            AccountView()
      }
      composable(Screen.DrawerScreen.Subscriptions.route){
          SubscriptionView()
      }

      composable(Screen.DrawerScreen.Settings.route){
            SettingView()
      }
  }
}