package com.example.myapplication

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.speech.tts.TextToSpeech
import android.os.Bundle
import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.speech.RecognizerIntent
import android.speech.RecognitionListener
import android.speech.SpeechRecognizer
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.EnergySavingsLeaf
import androidx.compose.material.icons.outlined.Power
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.AccentBlue
import com.example.myapplication.ui.theme.AccentRed
import com.example.myapplication.ui.theme.AccentYellow
import com.example.myapplication.ui.theme.CardDark
import com.example.myapplication.ui.theme.CardLight
import com.example.myapplication.ui.theme.Forest
import com.example.myapplication.ui.theme.GrayBorder
import com.example.myapplication.ui.theme.GrayText
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.Sand
import com.example.myapplication.ui.theme.SurfaceOverlay
import com.example.myapplication.ui.theme.TealDeep
import com.example.myapplication.ai.AIAssistantViewModel
import com.example.myapplication.ai.InsightsViewModel
import com.example.myapplication.ai.ChatMessage
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.min
import android.os.Bundle as AndroidBundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.core.content.ContextCompat
import android.widget.Toast

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                VerdeHomeApp()
            }
        }
    }
}

private enum class RootRoute(val route: String) {
    Splash("splash"),
    Auth("auth"),
    Shell("shell"),
    ControlsDetail("controlsDetail/{roomId}")
}

private enum class TabRoute(val route: String, val label: String) {
    Home("home", "Home"),
    Monitor("monitor", "Monitor"),
    Controls("controls", "Controls"),
    Alerts("alerts", "Alerts"),
    Profile("profile", "Profile")
}

@Composable
private fun VerdeHomeApp() {
    val navController = rememberNavController()
    val feedback = rememberFeedback()
    NavHost(
        navController = navController,
        startDestination = RootRoute.Splash.route,
        enterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { -it }) },
        popEnterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { it }) }
    ) {
        composable(RootRoute.Splash.route) {
            SplashScreen(onFinished = {
                feedback.playPositive()
                navController.navigate(RootRoute.Auth.route) {
                    popUpTo(RootRoute.Splash.route) { inclusive = true }
                }
            })
        }
        composable(RootRoute.Auth.route) {
            AuthScreen(
                onSignIn = {
                    feedback.playPositive()
                    navController.navigate(RootRoute.Shell.route) {
                        popUpTo(RootRoute.Auth.route) { inclusive = true }
                    }
                },
                onForgot = { feedback.playSoft() },
                onSignUp = { feedback.playSoft() }
            )
        }
        composable(RootRoute.Shell.route) {
            MainShell(navController = navController, feedback = feedback)
        }
        composable(RootRoute.ControlsDetail.route) { entry ->
            val roomId = entry.arguments?.getString("roomId") ?: ""
            ControlsDetailScreen(
                roomId = roomId,
                onBack = { navController.popBackStack() },
                feedback = feedback
            )
        }
    }
}

@Composable
private fun rememberFeedback(): FeedbackController {
    val haptic = LocalHapticFeedback.current
    val toneGenerator = remember { ToneGenerator(AudioManager.STREAM_NOTIFICATION, 60) }
    DisposableEffect(Unit) {
        onDispose { toneGenerator.release() }
    }
    return remember {
        FeedbackController(toneGenerator, haptic)
    }
}

private class FeedbackController(
    private val tone: ToneGenerator,
    private val haptic: androidx.compose.ui.hapticfeedback.HapticFeedback
) {
    fun playPositive() {
        haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
        tone.startTone(ToneGenerator.TONE_PROP_ACK, 120)
    }

    fun playSoft() {
        haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
        tone.startTone(ToneGenerator.TONE_PROP_BEEP, 80)
    }

    fun playToggle(on: Boolean) {
        val type = if (on) ToneGenerator.TONE_PROP_PROMPT else ToneGenerator.TONE_PROP_NACK
        haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.TextHandleMove)
        tone.startTone(type, 80)
    }
}

@Composable
private fun SplashScreen(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(1500)
        onFinished()
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Outlined.EnergySavingsLeaf,
                contentDescription = null,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFFEAF7F1))
                    .padding(20.dp),
                tint = Forest
            )
            Spacer(Modifier.height(32.dp))
            Text("VerdeHome", style = MaterialTheme.typography.displayLarge, color = Sand)
            Spacer(Modifier.height(8.dp))
            Text(
                "Your smart home, made sustainable",
                style = MaterialTheme.typography.bodyMedium,
                color = Sand.copy(alpha = 0.9f)
            )
        }
    }
}

@Composable
private fun AuthScreen(onSignIn: () -> Unit, onForgot: () -> Unit, onSignUp: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(24.dp))
            Icon(
                imageVector = Icons.Outlined.EnergySavingsLeaf,
                contentDescription = null,
                modifier = Modifier
                    .size(88.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Sand)
                    .padding(18.dp),
                tint = Forest
            )
            Spacer(Modifier.height(16.dp))
            Text("VerdeHome", style = MaterialTheme.typography.headlineMedium, color = Sand)
            Text(
                "Your smart home, made sustainable",
                style = MaterialTheme.typography.bodyMedium,
                color = Sand.copy(alpha = 0.9f)
            )
            Spacer(Modifier.height(32.dp))
            AuthField(
                value = email,
                onValueChange = { email = it },
                label = "Email",
                leading = Icons.Filled.Notifications
            )
            Spacer(Modifier.height(16.dp))
            AuthField(
                value = password,
                onValueChange = { password = it },
                label = "Password",
                leading = Icons.Outlined.Power,
                isPassword = true
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Forgot Password?",
                color = Sand,
                style = MaterialTheme.typography.labelLarge,
                modifier = Modifier
                    .align(Alignment.Start)
                    .clickable { onForgot() }
            )
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = onSignIn,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Forest),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Sign In", color = Sand, modifier = Modifier.padding(vertical = 4.dp))
            }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = onSignUp,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Sand)
            ) {
                Text("Sign Up", color = Sand, modifier = Modifier.padding(vertical = 4.dp))
            }
        }
    }
}

@Composable
private fun AuthField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    leading: androidx.compose.ui.graphics.vector.ImageVector,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(leading, contentDescription = null, tint = TealDeep) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
private fun MainShell(navController: NavHostController, feedback: FeedbackController) {
    val tabs = TabRoute.values().toList()
    val childNavController = rememberNavController()
    val backstack by childNavController.currentBackStackEntryAsState()
    val currentRoute = backstack?.destination?.route ?: TabRoute.Home.route

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        selected = currentRoute == tab.route,
                        onClick = {
                            feedback.playSoft()
                            childNavController.navigate(tab.route) {
                                popUpTo(TabRoute.Home.route) { 
                                    saveState = true
                                    inclusive = false
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { BottomIcon(tab) },
                        label = { Text(tab.label, style = MaterialTheme.typography.labelLarge) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Forest,
                            selectedTextColor = Forest,
                            indicatorColor = Sand
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = childNavController,
            startDestination = TabRoute.Home.route,
            modifier = Modifier.padding(innerPadding),
            enterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { it }) },
            exitTransition = { slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { -it / 3 }) },
            popEnterTransition = { slideInHorizontally(animationSpec = tween(300), initialOffsetX = { -it / 3 }) },
            popExitTransition = { slideOutHorizontally(animationSpec = tween(300), targetOffsetX = { it }) }
        ) {
            homeGraph(childNavController, feedback)
            monitorGraph()
            controlsGraph(navController, feedback)
            alertsGraph(feedback)
            profileGraph(feedback)
        }
    }
}

private fun NavGraphBuilder.homeGraph(navController: NavController, feedback: FeedbackController) {
    composable(TabRoute.Home.route) {
        HomeScreen(onOpenAssistant = { feedback.playPositive() }, onDeviceToggled = { on -> feedback.playToggle(on) })
    }
}

private fun NavGraphBuilder.monitorGraph() {
    composable(TabRoute.Monitor.route) {
        MonitorScreen()
    }
}

private fun NavGraphBuilder.controlsGraph(navController: NavController, feedback: FeedbackController) {
    composable(TabRoute.Controls.route) {
        ControlsListScreen(onRoomSelected = { roomId ->
            feedback.playSoft()
            navController.navigate("${RootRoute.ControlsDetail.route.substringBefore("/{")}/$roomId")
        })
    }
}

private fun NavGraphBuilder.alertsGraph(feedback: FeedbackController) {
    composable(TabRoute.Alerts.route) {
        AlertsScreen(onAction = { feedback.playSoft() })
    }
}

private fun NavGraphBuilder.profileGraph(feedback: FeedbackController) {
    composable(TabRoute.Profile.route) {
        ProfileScreen(onEdit = { feedback.playSoft() }, onLogout = { feedback.playPositive() })
    }
}

@Composable
private fun BottomIcon(tab: TabRoute) {
    val vector = when (tab) {
        TabRoute.Home -> Icons.Filled.Home
        TabRoute.Monitor -> Icons.Filled.Tune
        TabRoute.Controls -> Icons.Filled.Settings
        TabRoute.Alerts -> Icons.Filled.Notifications
        TabRoute.Profile -> Icons.Filled.Person
    }
    Icon(vector, contentDescription = tab.label)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeScreen(
    onOpenAssistant: () -> Unit,
    onDeviceToggled: (Boolean) -> Unit,
    insightsViewModel: InsightsViewModel = viewModel()
) {
    var assistantVisible by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()
    val insight by insightsViewModel.insight.collectAsState()
    val insightLoading by insightsViewModel.isLoading.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { HomeHeader(onAssistant = { assistantVisible = true; onOpenAssistant() }) }
            item { FamilyRow() }
            item { EnergySavingCard() }
            item { GoalProgressCard() }
            item { InsightsCard(insight = insight, isLoading = insightLoading, onRefresh = { insightsViewModel.refreshInsight() }) }
            item { TopDevicesCard(onDeviceToggled) }
            item { Spacer(Modifier.height(40.dp)) }
        }

        if (assistantVisible) {
            ModalBottomSheet(
                onDismissRequest = {
                    assistantVisible = false
                    onOpenAssistant()
                },
                sheetState = sheetState,
                containerColor = Sand,
                dragHandle = null,
                tonalElevation = 8.dp,
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            ) {
                AIAssistantSheet(onClose = {
                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                        assistantVisible = false
                    }
                })
            }
        }
    }
}

@Composable
private fun HomeHeader(onAssistant: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Hi Phoon", style = MaterialTheme.typography.headlineMedium, color = Sand)
            Text("Last Sync 2 mins ago", style = MaterialTheme.typography.bodyMedium, color = Sand.copy(0.8f))
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(4) {
                    Image(
                        painter = painterResource(R.drawable.ic_profile_placeholder),
                        contentDescription = "Family member",
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(CardLight),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
        IconButton(
            onClick = onAssistant,
            modifier = Modifier
                .size(54.dp)
                .background(Sand, CircleShape)
        ) {
            Icon(Icons.Filled.TipsAndUpdates, contentDescription = "Assistant", tint = Forest)
        }
    }
}

@Composable
private fun FamilyRow() {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Family Members", style = MaterialTheme.typography.titleMedium, color = Sand)
        Row(horizontalArrangement = Arrangement.spacedBy((-12).dp)) {
            repeat(3) {
                Image(
                    painter = painterResource(R.drawable.ic_profile_placeholder),
                    contentDescription = "Family member",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .border(2.dp, Sand, CircleShape)
                        .background(CardLight),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}

@Composable
private fun EnergySavingCard() {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Energy Saving", style = MaterialTheme.typography.titleLarge, color = CardDark)
                Text("+35%", style = MaterialTheme.typography.headlineMedium, color = Forest)
                Text("23.5 kWh", style = MaterialTheme.typography.bodyMedium, color = GrayText)
            }
            Icon(
                Icons.Outlined.Bolt,
                contentDescription = null,
                tint = AccentYellow,
                modifier = Modifier.size(56.dp)
            )
        }
    }
}

@Composable
private fun GoalProgressCard() {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        ProgressCircle(title = "Energy", value = 0.62f, color = Forest, modifier = Modifier.fillMaxWidth(0.5f))
        ProgressCircle(title = "Water", value = 0.59f, color = AccentRed, modifier = Modifier.fillMaxWidth())
    }
}

@Composable
private fun ProgressCircle(title: String, value: Float, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(120.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawArc(
                        color = GrayBorder,
                        startAngle = -90f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = 14f, cap = StrokeCap.Round)
                    )
                    drawArc(
                        brush = Brush.sweepGradient(listOf(color, color.copy(alpha = 0.6f), color)),
                        startAngle = -90f,
                        sweepAngle = 360f * value,
                        useCenter = false,
                        style = Stroke(width = 14f, cap = StrokeCap.Round)
                    )
                }
                Text("${(value * 100).toInt()}%", color = color, style = MaterialTheme.typography.titleLarge)
            }
            Spacer(Modifier.height(8.dp))
            Text(title, style = MaterialTheme.typography.bodyMedium, color = CardDark)
        }
    }
}

@Composable
private fun InsightsCard(insight: String?, isLoading: Boolean, onRefresh: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("AI Insights", style = MaterialTheme.typography.titleMedium, color = CardDark)
                IconButton(onClick = onRefresh, enabled = !isLoading) {
                    Icon(Icons.Filled.TipsAndUpdates, contentDescription = "Refresh insight", tint = if (isLoading) GrayText else Forest)
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = if (isLoading) "Generating insight..." else (insight ?: "Loading..."),
                style = MaterialTheme.typography.bodyMedium,
                color = if (isLoading) GrayText else CardDark
            )
        }
    }
}

@Composable
private fun TopDevicesCard(onDeviceToggled: (Boolean) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Top Devices", style = MaterialTheme.typography.titleMedium, color = CardDark)
            DeviceToggleRow("Aircond - Living Room", true, onDeviceToggled)
            DeviceToggleRow("Heater - Toilet 1", false, onDeviceToggled)
        }
    }
}

@Composable
private fun DeviceToggleRow(title: String, initial: Boolean, onToggle: (Boolean) -> Unit) {
    var checked by remember { mutableStateOf(initial) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge, color = CardDark)
        Switch(
            checked = checked,
            onCheckedChange = {
                checked = it
                onToggle(it)
            },
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Forest)
        )
    }
}

private data class TtsController(
    val speak: (String) -> Unit,
    val ready: Boolean
)

private data class SttController(
    val start: () -> Unit,
    val stop: () -> Unit,
    val isListening: Boolean,
    val ready: Boolean
)

@Composable
private fun rememberTtsSpeaker(): TtsController {
    val context = LocalContext.current
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var ready by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose {
            tts?.stop()
            tts?.shutdown()
        }
    }

    LaunchedEffect(context) {
        val instance = TextToSpeech(context) { status ->
            ready = status == TextToSpeech.SUCCESS
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
            }
        }
        tts = instance
    }

    val speaker = remember {
        { text: String ->
            if (ready && text.isNotBlank()) {
                tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ai-${'$'}{text.hashCode()}")
            }
        }
    }

    return remember(ready) { TtsController(speak = speaker, ready = ready) }
}

@Composable
private fun rememberSttListener(
    onResult: (String) -> Unit,
    onError: (String) -> Unit
): SttController {
    val context = LocalContext.current
    val speechRecognizer = remember {
        if (SpeechRecognizer.isRecognitionAvailable(context)) SpeechRecognizer.createSpeechRecognizer(context) else null
    }
    var isListening by remember { mutableStateOf(false) }
    var ready by remember { mutableStateOf(speechRecognizer != null) }

    DisposableEffect(speechRecognizer) {
        onDispose { speechRecognizer?.destroy() }
    }

    LaunchedEffect(speechRecognizer) {
        speechRecognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: AndroidBundle?) { ready = true }
            override fun onBeginningOfSpeech() { isListening = true }
            override fun onEndOfSpeech() { isListening = false }
            override fun onError(error: Int) {
                isListening = false
                onError("Speech error $error")
            }
            override fun onResults(results: android.os.Bundle?) {
                isListening = false
                val text = results
                    ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull().orEmpty()
                if (text.isNotBlank()) onResult(text)
            }
            override fun onPartialResults(partialResults: android.os.Bundle?) {}
            override fun onEvent(eventType: Int, params: AndroidBundle?) {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
        })
    }

    val start = remember(speechRecognizer) {
        {
            if (speechRecognizer != null) {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault())
                    putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
                }
                isListening = true
                speechRecognizer.startListening(intent)
            }
        }
    }

    val stop = remember(speechRecognizer) {
        {
            if (speechRecognizer != null) {
                speechRecognizer.stopListening()
                isListening = false
            }
        }
    }

    return remember(isListening, ready) {
        SttController(start = start, stop = stop, isListening = isListening, ready = ready)
    }
}

@Composable
private fun AIAssistantSheet(onClose: () -> Unit, viewModel: AIAssistantViewModel = viewModel()) {
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val tts = rememberTtsSpeaker()
    val context = LocalContext.current
    val stt = rememberSttListener(
        onResult = { spoken ->
            messageText = spoken
            if (spoken.isNotBlank()) {
                viewModel.sendMessage(spoken)
                messageText = ""
            }
        },
        onError = { err ->
            Toast.makeText(context, err, Toast.LENGTH_SHORT).show()
        }
    )
    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) stt.start() else Toast.makeText(context, "Mic permission denied", Toast.LENGTH_SHORT).show()
    }
    
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
    
    Column(
        Modifier
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("AI Assistant", style = MaterialTheme.typography.titleLarge, color = CardDark)
                Text("Powered by Gemini", style = MaterialTheme.typography.bodyMedium, color = GrayText)
            }
            IconButton(onClick = onClose) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Close", tint = AccentRed)
            }
        }
        
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(messages) { message ->
                ChatBubble(message, onSpeak = { tts.speak(message.text) }, ttsReady = tts.ready)
            }
            
            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = CardLight),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text(
                                "Thinking...",
                                modifier = Modifier.padding(12.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                color = GrayText
                            )
                        }
                    }
                }
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = messageText,
                onValueChange = { messageText = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask me anything...", color = GrayText) },
                shape = RoundedCornerShape(24.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(
                    onSend = {
                        if (messageText.isNotBlank()) {
                            viewModel.sendMessage(messageText)
                            messageText = ""
                        }
                    }
                )
            )
            IconButton(
                onClick = {
                    if (stt.isListening) {
                        stt.stop()
                    } else {
                        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                            stt.start()
                        } else {
                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .background(if (stt.isListening) AccentRed else CardLight, CircleShape)
            ) {
                Icon(
                    Icons.Filled.Mic,
                    contentDescription = if (stt.isListening) "Stop listening" else "Start voice input",
                    tint = if (stt.isListening) Sand else Forest
                )
            }
            IconButton(
                onClick = {
                    if (messageText.isNotBlank()) {
                        viewModel.sendMessage(messageText)
                        messageText = ""
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .background(Forest, CircleShape)
            ) {
                Icon(Icons.Filled.Send, contentDescription = "Send", tint = Sand)
            }
        }
    }
}

@Composable
private fun ChatBubble(message: ChatMessage, onSpeak: (String) -> Unit, ttsReady: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = if (message.isUser) Forest else CardLight
            ),
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp,
                bottomStart = if (message.isUser) 16.dp else 4.dp,
                bottomEnd = if (message.isUser) 4.dp else 16.dp
            ),
            modifier = Modifier.fillMaxWidth(0.85f)
        ) {
            Box(Modifier.padding(12.dp)) {
                Text(
                    text = message.text,
                    modifier = Modifier.padding(end = if (message.isUser) 0.dp else 32.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (message.isUser) Sand else CardDark
                )
                if (!message.isUser) {
                    IconButton(
                        onClick = { onSpeak(message.text) },
                        enabled = ttsReady,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.VolumeUp,
                            contentDescription = "Play message",
                            tint = if (ttsReady) Forest else GrayText
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MonitorScreen() {
    var tab by remember { mutableStateOf(0) }
    val titles = listOf("Energy" to "200 kWh", "Water" to "850 L", "Gas" to "2.6 m³")
    val costs = listOf("$1.67", "$3.40", "$4.05")
    val tips = listOf(
        "Considering setting your AC to 78ºF to save energy",
        "Running full laundry loads can save up to 40% water.",
        "Using a pressure cooker can reduce gas by 30%."
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(horizontal = 18.dp, vertical = 16.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("MONITOR", style = MaterialTheme.typography.headlineMedium, color = Sand)
            TabRowSegmented(tab, onSelect = { tab = it }, titles.map { it.first })
            ChartCard()
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth().height(100.dp)) {
                MonitorStat("Today's Usage", titles[tab].second, Color.Black.copy(alpha = 0.75f), Modifier.fillMaxWidth(0.33f))
                MonitorStat("Cost Estimation", costs[tab], AccentBlue, Modifier.fillMaxWidth(0.5f))
                MonitorStat(
                    if (tab == 0) "Solar Generation" else if (tab == 1) "Saved" else "Efficient",
                    if (tab == 0) "2.1 kWh" else if (tab == 1) "12%" else "18%",
                    Forest,
                    Modifier.fillMaxWidth()
                )
            }
            TipCard(tips[tab])
            PeriodSelector(selected = "Day")
        }
    }
}

@Composable
private fun TabRowSegmented(selected: Int, onSelect: (Int) -> Unit, labels: List<String>) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0x33000000)),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        labels.forEachIndexed { index, label ->
            val active = index == selected
            Text(
                text = label,
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .fillMaxWidth()
                    .clickable { onSelect(index) },
                color = if (active) Sand else Sand.copy(0.7f),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
private fun ChartCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Usage", style = MaterialTheme.typography.titleMedium, color = CardDark)
            Spacer(Modifier.height(12.dp))
            SimpleChart()
        }
    }
}

@Composable
private fun SimpleChart() {
    val values = listOf(4f, 7f, 5f, 8f, 6f, 7f)
    val maxVal = values.maxOrNull() ?: 1f
    Canvas(modifier = Modifier
        .fillMaxWidth()
        .height(180.dp)) {
        val barWidth = size.width / (values.size * 2)
        values.forEachIndexed { index, v ->
            val x = barWidth + index * barWidth * 2
            val barHeight = (v / maxVal) * size.height * 0.7f
            drawRoundRect(
                color = GrayBorder,
                topLeft = Offset(x - barWidth / 2, size.height - barHeight),
                size = androidx.compose.ui.geometry.Size(barWidth, barHeight),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(12f, 12f)
            )
        }
        val points = values.mapIndexed { idx, v ->
            val x = barWidth + idx * barWidth * 2
            val y = size.height - (v / maxVal) * size.height * 0.7f
            Offset(x, y)
        }
        for (i in 0 until points.lastIndex) {
            drawLine(
                color = Forest,
                start = points[i],
                end = points[i + 1],
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )
        }
        points.forEach { point ->
            drawCircle(Color.White, radius = 10f, center = point)
            drawCircle(Forest, radius = 6f, center = point)
        }
    }
}

@Composable
private fun MonitorStat(title: String, value: String, tint: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxHeight(),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            Modifier
                .padding(12.dp)
                .fillMaxSize(), 
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(title, style = MaterialTheme.typography.bodyMedium, color = GrayText)
            Text(value, style = MaterialTheme.typography.titleLarge, color = tint)
        }
    }
}

@Composable
private fun TipCard(text: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.TipsAndUpdates, contentDescription = null, tint = AccentYellow, modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(12.dp))
            Text(text, style = MaterialTheme.typography.bodyLarge, color = CardDark)
        }
    }
}

@Composable
private fun PeriodSelector(selected: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0x33000000)),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        listOf("Day", "Week", "Month").forEach {
            val active = it == selected
            Text(
                it,
                color = if (active) Sand else Sand.copy(0.8f),
                modifier = Modifier
                    .padding(vertical = 12.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
private fun ControlsListScreen(onRoomSelected: (String) -> Unit) {
    val rooms = listOf(
        Room("living", "Living Room", 6, "35 kWh", Icons.Filled.Home),
        Room("bed1", "Bedroom 1", 4, "10 kWh", Icons.Filled.Home),
        Room("bath", "Bathroom", 1, "2 kWh", Icons.Outlined.WaterDrop),
        Room("bed2", "Bedroom 2", 3, "15 kWh", Icons.Filled.Home),
        Room("dining", "Dining Room", 2, "20 kWh", Icons.Filled.Home),
        Room("study", "Study Room", 4, "17 kWh", Icons.Filled.Home),
        Room("bath2", "Bathroom 2", 1, "3 kWh", Icons.Outlined.WaterDrop)
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("CONTROLS", style = MaterialTheme.typography.headlineMedium, color = Sand)
            rooms.forEach { room ->
                ControlRoomCard(room = room, onClick = { onRoomSelected(room.id) })
            }
        }
    }
}

@Composable
private fun ControlRoomCard(room: Room, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Forest.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(room.icon, contentDescription = null, tint = Forest)
                }
                Column {
                    Text(room.name, style = MaterialTheme.typography.titleMedium, color = CardDark)
                    Text("${room.devices} Devices", style = MaterialTheme.typography.bodyMedium, color = GrayText)
                }
            }
            Text(room.usage, style = MaterialTheme.typography.titleMedium, color = Forest)
        }
    }
}

@Composable
private fun ControlsDetailScreen(roomId: String, onBack: () -> Unit, feedback: FeedbackController) {
    val devices = remember {
        listOf(
            Device("Lighting", true),
            Device("Samsung Smart TV", false),
            Device("LG Air Conditioner", true),
            Device("HK Studio", false),
            Device("Fan", true)
        )
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = "Back", tint = Sand) }
                Text("CONTROLS", style = MaterialTheme.typography.headlineMedium, color = Sand)
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = CardLight),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(roomId.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }, style = MaterialTheme.typography.titleLarge, color = CardDark)
                    Button(
                        onClick = { feedback.playPositive() },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Sand, contentColor = CardDark),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("Turn On Eco Mode") }
                    FlowGrid(devices = devices, onToggle = { on -> feedback.playToggle(on) })
                }
            }
        }
    }
}

@Composable
private fun FlowGrid(devices: List<Device>, onToggle: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        devices.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                row.forEach { device ->
                    DeviceTile(device = device, modifier = Modifier.weight(1f), onToggle = onToggle)
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun DeviceTile(device: Device, modifier: Modifier = Modifier, onToggle: (Boolean) -> Unit) {
    var on by remember { mutableStateOf(device.on) }
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = if (on) Sand else CardLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(device.name, style = MaterialTheme.typography.titleMedium, color = CardDark)
            Text("Set Schedule >", style = MaterialTheme.typography.labelLarge, color = AccentBlue)
            Switch(
                checked = on,
                onCheckedChange = {
                    on = it
                    onToggle(it)
                },
                colors = SwitchDefaults.colors(checkedTrackColor = Forest, checkedThumbColor = Color.White)
            )
        }
    }
}

@Composable
private fun AlertsScreen(onAction: () -> Unit) {
    val alerts = listOf(
        Alert("Possible leak in Bathroom", "Unusually high water usage detected in last 24 hours", "Shut Water", AccentRed),
        Alert("Peak Pricing 6PM - 9PM", "Save money by reducing usage during this time", "Set Schedule", Forest),
        Alert("Wash cold to save 0.5kWh", "Use cold water for laundry to reduce energy usage", "Dismiss", GrayText)
    )
    var tab by remember { mutableStateOf("All") }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("ALERTS", style = MaterialTheme.typography.headlineMedium, color = Sand)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                listOf("All", "Critical", "Tips").forEach { label ->
                    val active = tab == label
                    Text(
                        label,
                        color = if (active) Sand else Sand.copy(0.7f),
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (active) Color(0x33000000) else Color.Transparent)
                            .clickable { tab = label }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
            }
            alerts.forEach { alert ->
                AlertCard(alert = alert, onAction = onAction)
            }
        }
    }
}

@Composable
private fun AlertCard(alert: Alert, onAction: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardLight),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(alert.title, style = MaterialTheme.typography.titleMedium, color = CardDark)
            Spacer(Modifier.height(4.dp))
            Text(alert.subtitle, style = MaterialTheme.typography.bodyMedium, color = GrayText)
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(
                    onClick = onAction,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = alert.tint, contentColor = Sand)
                ) { Text(alert.cta) }
            }
        }
    }
}

@Composable
private fun ProfileScreen(onEdit: () -> Unit, onLogout: () -> Unit) {
    val menu = listOf(
        "User Profile" to listOf("Settings", "Billings"),
        "Statistics" to listOf("Reports", "Goals"),
        "Support" to listOf("Help Desk")
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(TealDeep, Forest)))
            .padding(18.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("MY PROFILE", style = MaterialTheme.typography.headlineMedium, color = Sand)
            Card(
                colors = CardDefaults.cardColors(containerColor = CardLight),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(R.drawable.ic_profile_placeholder),
                        contentDescription = "Profile picture",
                        modifier = Modifier
                            .size(96.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("Phoon Yuk Guan", style = MaterialTheme.typography.titleLarge, color = CardDark)
                    Text("ygphoon@gmail.com", style = MaterialTheme.typography.bodyMedium, color = GrayText)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = onEdit, colors = ButtonDefaults.buttonColors(containerColor = Forest, contentColor = Sand), shape = RoundedCornerShape(12.dp)) {
                        Text("Edit")
                    }
                }
            }
            menu.forEach { (section, items) ->
                Text(section, style = MaterialTheme.typography.titleMedium, color = Sand)
                items.forEach { item ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = CardLight),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item, style = MaterialTheme.typography.bodyLarge, color = CardDark)
                            Icon(Icons.Filled.ArrowForward, contentDescription = null, tint = GrayText)
                        }
                    }
                }
            }
            OutlinedButton(onClick = onLogout, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Text("Log Out", color = Sand)
            }
        }
    }
}

private data class Room(val id: String, val name: String, val devices: Int, val usage: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)
private data class Device(val name: String, val on: Boolean)
private data class Alert(val title: String, val subtitle: String, val cta: String, val tint: Color)