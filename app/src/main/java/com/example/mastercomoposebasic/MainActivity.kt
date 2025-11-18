package com.example.mastercomoposebasic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowRowOverflow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon

import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.mastercomoposebasic.ui.theme.MasterComoposeBasicTheme
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MasterComoposeBasicTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MasterComoposeBasicTheme {
        Greeting("Android")
    }
}

// Row and Column
@Composable
fun RowColumnDemo(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(Color.Red)
                .weight(1f)
        )
        Column(
            modifier = Modifier
                .weight(3f)
        ) {
            Box(
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxSize()
                    .background(Color.Blue)
            )
            Box(
                modifier = Modifier
                    .height
                        (50.dp)
                    .fillMaxWidth()
                    .background(Color.Yellow)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun RowColumnDemoPreview() {
    MasterComoposeBasicTheme {
        RowColumnDemo()
    }
}

@Composable
private fun BoxDemo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.living_room),
            contentDescription = null,
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black
                        )
                    )
                )
        )
        IconButton(
            onClick = {},
            modifier = Modifier
                .align(Alignment.BottomCenter)
        ) {
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = null,
                tint = Color.Yellow
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun BoxDemoPreview() {
    MasterComoposeBasicTheme {
        BoxDemo()
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowLayoutDemo(modifier: Modifier = Modifier) {
    FlowRow(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        maxLines = 6,
        overflow = FlowRowOverflow.expandOrCollapseIndicator(
            expandIndicator = {
                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = Color.Blue
                    )
                }
            },
            collapseIndicator = {
                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowUp,
                        contentDescription = null,
                        tint = Color.Blue
                    )
                }
            }
        )
    ) {
        (1..30).forEach {
            AssistChip(
                onClick = {},
                label = {
                    Text(text = "Item $it")
                })
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun FlexLayoutDemoPreview() {
    MasterComoposeBasicTheme {
        FlowLayoutDemo()
    }
}

@Composable
fun LazyListDemo(modifier: Modifier = Modifier) {
    LazyRow(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(100) { i ->
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(Random.nextInt()))
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun ListLayoutDemoPreview() {
    MasterComoposeBasicTheme {
        LazyListDemo()
    }
}


@Composable
fun LazyColumnDemo(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(100) { i ->
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color(Random.nextInt()))
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun LazyColumnDemoPreview() {
    MasterComoposeBasicTheme {
        LazyColumnDemo()
    }
}

@Composable
fun LazyGridDemo(modifier: Modifier = Modifier) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(5),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalItemSpacing = 16.dp
    ) {
        items(100) {
            Box(
                modifier = Modifier
                    .height(
                        Random.nextInt(100, 300).dp
                    )
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(Random.nextInt()))
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun GridLayoutDemoPreview() {
    MasterComoposeBasicTheme {
        LazyGridDemo()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldDemo(modifier: Modifier = Modifier) {
    val snackBarState = remember {
        SnackbarHostState()
    }
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Scaffold Demo") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Go back"
                        )
                    }
                }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackBarState)
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                scope.launch {
                    snackBarState.showSnackbar("Hello")
                }
            }) {
                Icon(imageVector = Icons.Default.Add, contentDescription = null)
            }
        },
        bottomBar = {
            BottomAppBar {
                NavigationBarItem(
                    selected = true, onClick = { /*TODO*/ },
                    icon = {
                        Icon(imageVector = Icons.Default.Star, contentDescription = null)
                    },
                    label = { Text(text = "Home") })

                NavigationBarItem(
                    selected = false, onClick = { /*TODO*/ },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    },
                    label = {
                        Text(text = "Search")
                    }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Green)
        ) {
            Text(text = "Hello world")
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun ScaffoldDemoPreview() {
    MasterComoposeBasicTheme {
        ScaffoldDemo()
    }
}