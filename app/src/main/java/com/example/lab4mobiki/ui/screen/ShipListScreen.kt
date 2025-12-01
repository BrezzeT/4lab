package com.example.lab4mobiki.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lab4mobiki.di.AppModule
import com.example.lab4mobiki.ui.viewmodel.FilterType
import com.example.lab4mobiki.ui.viewmodel.ShipListViewModel
import com.example.lab4mobiki.ui.viewmodel.ShipListViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShipListScreen(
    onShipClick: (String) -> Unit,
    viewModel: ShipListViewModel = viewModel(
        factory = ShipListViewModelFactory(AppModule.repository)
    )
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.refreshShips()
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SpaceX Кораблі") },
                actions = {
                    if (uiState.isRefreshing) {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .size(24.dp)
                                .padding(16.dp)
                        )
                    } else {
                        IconButton(onClick = { viewModel.refreshShips() }) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = "Оновити"
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        when {
            uiState.isLoading && uiState.ships.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.error != null && uiState.ships.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = uiState.error ?: "Помилка",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { viewModel.refreshShips() }) {
                            Text("Спробувати знову")
                        }
                    }
                }
            }
            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                ) {
                    // Фільтр
                    FilterSection(
                        currentFilter = uiState.filterType,
                        onFilterChange = { viewModel.setFilter(it) },
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (uiState.error != null) {
                            item {
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.errorContainer
                                    ),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = "Помилка: ${uiState.error}. Показано дані з кешу.",
                                        modifier = Modifier.padding(16.dp),
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }
                        items(uiState.filteredShips) { ship ->
                            ShipListItem(
                                ship = ship,
                                onClick = { onShipClick(ship.ship_id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FilterSection(
    currentFilter: FilterType,
    onFilterChange: (FilterType) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = currentFilter == FilterType.ALL,
            onClick = { onFilterChange(FilterType.ALL) },
            label = { Text("Всі") }
        )
        FilterChip(
            selected = currentFilter == FilterType.ACTIVE,
            onClick = { onFilterChange(FilterType.ACTIVE) },
            label = { Text("Активні") }
        )
        FilterChip(
            selected = currentFilter == FilterType.INACTIVE,
            onClick = { onFilterChange(FilterType.INACTIVE) },
            label = { Text("Неактивні") }
        )
    }
}

@Composable
fun ShipListItem(
    ship: com.example.lab4mobiki.data.model.Ship,
    onClick: () -> Unit
) {
    val isActive = ship.active == true
    val backgroundColor = if (isActive) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
    } else {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = ship.ship_name ?: "Невідомий корабель",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            if (ship.ship_type != null) {
                Text(
                    text = "Тип: ${ship.ship_type}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if (ship.home_port != null) {
                Text(
                    text = "Порт: ${ship.home_port}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            if (ship.active != null) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Статус:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Surface(
                        color = if (ship.active) 
                            MaterialTheme.colorScheme.primaryContainer 
                        else 
                            MaterialTheme.colorScheme.errorContainer,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = if (ship.active) "Активний" else "Неактивний",
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}

