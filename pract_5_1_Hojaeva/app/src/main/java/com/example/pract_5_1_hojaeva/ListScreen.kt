package com.example.pract_5_1_hojaeva

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navController: NavHostController,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    val specialties = SpecialtyRepository.specialties

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = R.string.list_title)) },
                actions = {
                    IconButton(onClick = onToggleTheme) {
                        Icon(
                            imageVector = if (isDark) Icons.Default.LightMode
                            else Icons.Default.DarkMode,
                            contentDescription = if (isDark) stringResource(id = R.string.theme_light)
                            else stringResource(id = R.string.theme_dark)
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Text(
                    text = stringResource(id = R.string.bottom_bar_text),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 10.dp)
        ) {
            items(specialties, key = { it.id }) { spec ->
                SpecialtyCard(
                    spec = spec,
                    onClick = { navController.navigate("detail/${spec.id}") }
                )
            }
        }
    }
}

@Composable
fun SpecialtyCard(spec: Specialty, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = spec.title,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(Modifier.height(5.dp))
            Text(
                text = stringResource(id = R.string.code_prefix, spec.code),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Preview(showBackground = true, name = "Главный экран")
@Composable
fun ListScreenPreview() {
    MaterialTheme {
        ListScreen(
            navController = rememberNavController(),
            isDark = false,
            onToggleTheme = {}
        )
    }
}