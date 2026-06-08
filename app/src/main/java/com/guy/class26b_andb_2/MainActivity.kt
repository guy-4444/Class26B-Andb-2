package com.guy.class26b_andb_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import com.guy.class26b_andb_2.ui.theme.Class26BAndb2Theme
import com.guy.mylogger.MinLog
import com.guy.mylogger.MyLogger
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

//        // Initialize Logger
//        MyLogger.init(applicationContext)

        // Log Lifecycle Created event
        lifecycleScope.launch {
            MyLogger.log("Life", "Activity Created")
        }

        setContent {
            Class26BAndb2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoggerScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun LoggerScreen(modifier: Modifier = Modifier) {
    var logs by remember { mutableStateOf<List<MinLog>>(emptyList()) }
    var filterType by remember { mutableStateOf("ALL") }
    val coroutineScope = rememberCoroutineScope()

    fun refreshLogs() {
        coroutineScope.launch {
            logs = when (filterType) {
                "ANDROID" -> MyLogger.getLogsByTag("android")
                "APPLE" -> MyLogger.getLogsByTag("apple")
                else -> MyLogger.getAllLogs()
            }
        }
    }

    // Refresh logs on start and when filterType changes or updates
    LaunchedEffect(filterType) {
        refreshLogs()
    }

    LoggerContent(
        logs = logs,
        filterType = filterType,
        modifier = modifier,
        onFilterChange = { filterType = it },
        onRemoveAll = {
            coroutineScope.launch {
                MyLogger.deleteAllLogs()
                refreshLogs()
            }
        },
        onAddAppleLog = {
            coroutineScope.launch {
                MyLogger.log("apple", "Apple Clicked")
                refreshLogs()
            }
        },
        onAddAndroidLog = {
            coroutineScope.launch {
                MyLogger.log("android", "Android Clicked")
                refreshLogs()
            }
        }
    )
}

@Composable
fun LoggerContent(
    logs: List<MinLog>,
    filterType: String,
    modifier: Modifier = Modifier,
    onFilterChange: (String) -> Unit = {},
    onRemoveAll: () -> Unit = {},
    onAddAppleLog: () -> Unit = {},
    onAddAndroidLog: () -> Unit = {}
) {
    val dateFormat = remember { SimpleDateFormat("MM/dd HH:mm:ss", Locale.getDefault()) }

    Box(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .background(Color(0xFF00796B)) // Dark Teal
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "External Logger Demo App",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = {}) {
                    Text(
                        text = "⋮",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                }
            }

            // Top Buttons Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Remove all logs
                Button(
                    onClick = onRemoveAll,
                    modifier = Modifier.weight(1f).height(64.dp),
                    shape = RoundedCornerShape(4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0E5E3F)),
                    contentPadding = PaddingValues(4.dp)
                ) {
                    Text(
                        text = "REMOVE\nALL LOGS",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 12.sp
                    )
                }

                // Show Android events
                Button(
                    onClick = { onFilterChange("ANDROID") },
                    modifier = Modifier.weight(1f).height(64.dp),
                    shape = RoundedCornerShape(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (filterType == "ANDROID") Color(0xFF004D40) else Color(0xFF0E5E3F)
                    ),
                    contentPadding = PaddingValues(4.dp)
                ) {
                    Text(
                        text = "SHOW\nANDROID\nEVENTS",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 12.sp
                    )
                }

                // Show Apple events
                Button(
                    onClick = { onFilterChange("APPLE") },
                    modifier = Modifier.weight(1f).height(64.dp),
                    shape = RoundedCornerShape(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (filterType == "APPLE") Color(0xFF004D40) else Color(0xFF0E5E3F)
                    ),
                    contentPadding = PaddingValues(4.dp)
                ) {
                    Text(
                        text = "SHOW\nAPPLE\nEVENTS",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 12.sp
                    )
                }

                // Show from last
                Button(
                    onClick = { onFilterChange("ALL") },
                    modifier = Modifier.weight(1f).height(64.dp),
                    shape = RoundedCornerShape(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (filterType == "ALL") Color(0xFF004D40) else Color(0xFF0E5E3F)
                    ),
                    contentPadding = PaddingValues(4.dp)
                ) {
                    Text(
                        text = "SHOW\nALL",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 12.sp
                    )
                }
            }

            // Monospace Logs list
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                items(logs) { log ->
                    val timeString = dateFormat.format(Date(log.time))
                    Text(
                        text = "${log.id}. $timeString - ${log.tag} ${log.message}",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 13.sp,
                        color = Color.Black,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
        }

        // Left FAB (Apple logo)
        FloatingActionButton(
            onClick = onAddAppleLog,
            containerColor = Color(0xFF0E5E3F),
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
                .size(72.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_apple),
                contentDescription = "Insert Apple log",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }

        // Right FAB (Android logo)
        FloatingActionButton(
            onClick = onAddAndroidLog,
            containerColor = Color(0xFF0E5E3F),
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .size(72.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_android),
                contentDescription = "Insert Android log",
                tint = Color.White,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoggerScreenPreview() {
    Class26BAndb2Theme {
        LoggerContent(
            logs = listOf(
                MinLog(id = 99, tag = "Life", message = "Activity Created", time = System.currentTimeMillis() - 50000),
                MinLog(id = 100, tag = "android", message = "Android Clicked", time = System.currentTimeMillis() - 40000),
                MinLog(id = 101, tag = "apple", message = "Apple Clicked", time = System.currentTimeMillis() - 30000),
                MinLog(id = 102, tag = "android", message = "Android Clicked", time = System.currentTimeMillis() - 20000)
            ),
            filterType = "ALL"
        )
    }
}