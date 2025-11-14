
package com.example.dogviewer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.dogviewer.ui.DogViewModel
import com.example.dogviewer.ui.theme.DogViewerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DogViewerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DogListScreen()
                }///
            }//
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogListScreen(dogViewModel: DogViewModel = viewModel()) { // Error happens here
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dog Viewer", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            if (dogViewModel.hasError && dogViewModel.photoUrls.isEmpty()) {
                ErrorScreen(onRetry = { dogViewModel.loadMorePhotos() })
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(dogViewModel.photoUrls) { photoUrl ->
                        DogPhotoCard(photoUrl = photoUrl)
                    }
                    item {
                        if (dogViewModel.isLoading) {
                            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp), contentAlignment = Alignment.Center) {
                                CircularProgressIndicator()
                            }
                        } else {
                            Button(
                                onClick = { dogViewModel.loadMorePhotos() },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Load More")
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun DogPhotoCard(photoUrl: String) {
    Card(elevation = CardDefaults.cardElevation(defaultElevation = 8.dp), shape = RoundedCornerShape(12.dp)) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current).data(photoUrl).crossfade(true).build(),
            contentDescription = "A random dog photo",
            placeholder = painterResource(id = R.drawable.ic_launcher_background),
            error = painterResource(id = R.drawable.ic_launcher_foreground),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(250.dp).clip(RoundedCornerShape(12.dp))
        )
    }
}

@Composable
fun ErrorScreen(onRetry: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center, modifier = Modifier.padding(16.dp)) {
        Text("Failed to load images", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry) { Text("Try Again") }
    }
}

@Preview(showBackground = true)
@Composable
fun DogListScreenPreview() {
    DogViewerTheme {
        DogPhotoCard(photoUrl = "")
    }
}
