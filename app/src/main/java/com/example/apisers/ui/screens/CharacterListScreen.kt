package com.example.apisers.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.apisers.ui.components.CharacterCard
import com.example.apisers.ui.components.ErrorView
import com.example.apisers.ui.components.LoadingView
import com.example.apisers.ui.theme.BibBlack
import com.example.apisers.ui.theme.BibDivider
import com.example.apisers.ui.theme.BibGold
import com.example.apisers.ui.theme.BibGoldLight
import com.example.apisers.ui.theme.BibGrey
import com.example.apisers.ui.viewmodel.CharacterViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    onCharacterClick: (Int) -> Unit,
    viewModel: CharacterViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "BEAUTY",
                            fontWeight = FontWeight.Light,
                            fontSize = 26.sp,
                            color = Color.White,
                            letterSpacing = 8.sp
                        )
                        Row {
                            Box(
                                modifier = Modifier
                                    .width(28.dp)
                                    .height(1.dp)
                                    .background(BibGold)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "IN BLACK",
                                fontSize = 12.sp,
                                color = BibGold,
                                letterSpacing = 3.sp,
                                fontStyle = FontStyle.Italic
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BibBlack
                )
            )
        },
        containerColor = BibBlack
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BibBlack)
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.searchCharacters(it) },
                placeholder = {
                    Text("Buscar en el elenco...", color = BibGrey)
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = BibGold)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp),
                singleLine = true,
                shape = RoundedCornerShape(2.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BibGold,
                    unfocusedBorderColor = BibDivider,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = BibGold
                )
            )

            when {
                uiState.isLoading -> LoadingView()
                uiState.errorMessage != null -> ErrorView(message = uiState.errorMessage!!)
                else -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    ) {
                        Text(
                            text = "EL ELENCO",
                            color = BibGoldLight,
                            fontSize = 11.sp,
                            letterSpacing = 2.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "· ${uiState.characters.size}",
                            color = BibGrey,
                            fontSize = 11.sp
                        )
                    }
                    LazyColumn {
                        items(uiState.characters) { character ->
                            CharacterCard(
                                character = character,
                                onClick = { onCharacterClick(character.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
