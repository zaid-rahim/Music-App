package com.example.musicapp.ui

import AccountDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.rememberModalBottomSheetState
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.musicapp.MainViewModel
import com.example.musicapp.MoreOptionSheet
import com.example.musicapp.Navigation
import kotlinx.coroutines.launch
import com.example.musicapp.Screen
import com.example.musicapp.Screen.BottomBarScreen.Home.title
import com.example.musicapp.ScreensInBottomBar
import com.example.musicapp.ScreensInDrawer

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun MainView() {
    val scaffoldState: ScaffoldState = rememberScaffoldState()
    val vi: MainViewModel = viewModel()
    val scope = rememberCoroutineScope()
    val controller: NavController = rememberNavController()

    val navBackStackEntry by controller.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val DialogOpen = remember { mutableStateOf(false) }
    val isSheetFullScreen = remember { mutableStateOf(false) }
    val modifier = if (isSheetFullScreen.value) Modifier.fillMaxSize() else Modifier.fillMaxWidth()

    val modalSheetState = rememberModalBottomSheetState(
        initialValue = ModalBottomSheetValue.Hidden,
        confirmValueChange = { it != ModalBottomSheetValue.HalfExpanded }
    )
    val roundedCornerRadius = if (isSheetFullScreen.value) 0.dp else 16.dp

    // Get current title from route
    val currentTitle = remember(currentRoute) {
        (ScreensInBottomBar + ScreensInDrawer)
            .find { it.route == currentRoute }
            ?.title ?: "Music App"
    }

    val bottomBar: @Composable () -> Unit = {
        if (ScreensInBottomBar.any { it.route == currentRoute } || currentRoute == Screen.BottomBarScreen.Home.route) {
            BottomNavigation(
                Modifier.wrapContentSize(Alignment.CenterEnd)
            ) {
                ScreensInBottomBar.forEach { screen ->
                    val tint = if (currentRoute == screen.route) Color.White else Color.Black
                    BottomNavigationItem(
                        icon = {
                            Icon(
                                painter = painterResource(id = screen.icon),
                                contentDescription = screen.title,
                                tint = tint
                            )
                        },
                        label = { Text(screen.title, color = tint) },
                        selected = currentRoute == screen.route,
                        unselectedContentColor = Color.White,
                        selectedContentColor = Color.Black,
                        onClick = {
                            controller.navigate(screen.route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    }

    ModalBottomSheetLayout(
        sheetContent = { MoreOptionSheet(modifier) },
        sheetState = modalSheetState,
        sheetShape = RoundedCornerShape(topStart = roundedCornerRadius, topEnd = roundedCornerRadius),
        scrimColor = Color.Black.copy(alpha = 0.32f),
        modifier = Modifier.fillMaxSize()
    ) {
        Scaffold(
            bottomBar = bottomBar,
            topBar = {
                TopAppBar(
                    title = { Text(currentTitle) },
                    actions = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    if (modalSheetState.isVisible) modalSheetState.hide()
                                    else modalSheetState.show()
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "More Options",
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = { scope.launch { scaffoldState.drawerState.open() } }
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Account",
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colors.primary
                    )
                )
            },
            scaffoldState = scaffoldState,
            drawerContent = {
                DrawerHeader()
                Divider()
                LazyColumn {
                    items(ScreensInDrawer) { item ->
                        DrawerItems(
                            selected = currentRoute == item.route,
                            onDrawerItemClick = {
                                scope.launch { scaffoldState.drawerState.close() }
                                if (item.route == "add_account") {
                                    DialogOpen.value = true
                                } else {
                                    controller.navigate(item.route) {
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            item = item
                        )
                    }
                }
            },
        ) {
            Navigation(navController = controller, viewModel = vi, paddingValues = it)
            if (DialogOpen.value) {
                AccountDialog(dialogOpen = DialogOpen)
            }
        }
    }
}

@Composable
fun DrawerHeader() {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colors.primary)
            .padding(vertical = 32.dp),
        color = MaterialTheme.colors.primary
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 24.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Drawer",
                tint = Color.White,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Music App",
                style = MaterialTheme.typography.h4,
                color = Color.White
            )
        }
    }
}
@Composable
fun DrawerItems(
    selected: Boolean,
    onDrawerItemClick: () -> Unit,
    item: Screen.DrawerScreen
) {
    val background = if (selected) Brush.horizontalGradient(
        colors = listOf(MaterialTheme.colors.primary, MaterialTheme.colors.secondary)
    ) else Brush.horizontalGradient(
        colors = listOf(MaterialTheme.colors.surface, MaterialTheme.colors.surface)
    )

    Card(
        shape = RoundedCornerShape(12.dp),
        elevation = if (selected) 8.dp else 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .shadow(if (selected) 8.dp else 2.dp, RoundedCornerShape(12.dp))
            .background(Color.Transparent)
            .clickable { onDrawerItemClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(background)
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            Icon(
                painter = painterResource(id = item.icon),
                contentDescription = item.title,
                tint = if (selected) Color.White else MaterialTheme.colors.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.h6,
                color = if (selected) Color.White else MaterialTheme.colors.onSurface
            )
        }
    }
}
/*package com.example.musicapp.ui

import AccountDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.Scaffold
import androidx.compose.material.ScaffoldState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.musicapp.MainViewModel
import com.example.musicapp.Navigation
import com.example.musicapp.Screen
import com.example.musicapp.ScreensInDrawer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView() {
    val scaffoldState: ScaffoldState = rememberScaffoldState()
    val scope: CoroutineScope = rememberCoroutineScope()
    val controller: NavController = rememberNavController()
    val navBackStackEntry by controller.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val viewModel:MainViewModel= viewModel()
    val currentScreen=remember{
        viewModel.currentScreen.value
    }
    val title=remember{
        mutableStateOf(currentScreen.title)
    }
    val DialogOpen = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Music App") },
                modifier = Modifier.padding(8.dp),
                navigationIcon = {
                    IconButton(
                        onClick = {
                            scope.launch {
                                scaffoldState.drawerState.open()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = "Account",
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            )
        },
        scaffoldState = scaffoldState,
        drawerContent = {
            LazyColumn {
                items(ScreensInDrawer) { item ->
                    DrawerItems(
                        selected = currentRoute == item.route,
                        onDrawerItemClick = {
                            scope.launch {
                                scaffoldState.drawerState.close()
                            }
                            if (item.route == "add_account") {
                                // open dialog
                                DialogOpen.value = true
                            } else {
                                controller.navigate(item.route)
                                title.value = item.title
                            }
                        },
                        item = item
                    )
                }
            }
        },
    ) {
        Navigation(navController = controller,viewModel=viewModel, paddingValues = it)
        AccountDialog(
            dialogOpen = DialogOpen
        )
    }
}

@Composable
fun DrawerItems(
    selected: Boolean,
    onDrawerItemClick: () -> Unit,
    item: Screen.DrawerScreen
) {
    val background = if (selected) MaterialTheme.colors.primary else MaterialTheme.colors.surface
    Row(
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 16.dp)
            .fillMaxWidth()
            .background(background)
            .clickable { onDrawerItemClick() }
    ) {
        Icon(
            painter = painterResource(id = item.icon),
            contentDescription = item.title,
            modifier = Modifier.padding(end = 8.dp, top = 4.dp)
        )
        Text(
            text = item.title,
            style = MaterialTheme.typography.h5,
        )
    }
}*/