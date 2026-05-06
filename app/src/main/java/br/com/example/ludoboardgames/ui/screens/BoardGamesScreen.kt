package br.com.example.ludoboardgames.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.example.ludoboardgames.model.GamePublisher
import br.com.example.ludoboardgames.repository.getAllBoardGames
import br.com.example.ludoboardgames.repository.getAllGamesPublishers
import br.com.example.ludoboardgames.repository.getBoardGamesBy
import br.com.example.ludoboardgames.ui.components.BoardGameCardList
import br.com.example.ludoboardgames.ui.components.GamePublisherCard
import br.com.example.ludoboardgames.ui.components.LudoBGTopBar
import br.com.example.ludoboardgames.ui.components.NotFound


@Composable
fun BoardGamesScreen() {

    val gamePublisherState by remember { mutableStateOf(getAllGamesPublishers()) }
    var boardGamesListState by remember { mutableStateOf(getAllBoardGames()) }

    Scaffold(
        topBar = { LudoBGTopBar(
            actions = {
                IconButton(
                    onClick = {},
                    content = { Icon(Icons.Default.Notifications, contentDescription = "Notificações") }
                )
            }
        ) }
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
        LazyRow (
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ){
            item {
                GamePublisherCard(GamePublisher("Todos")){
                    boardGamesListState = getAllBoardGames()
                }
            }
            items(gamePublisherState){ gamePublisher ->
                GamePublisherCard(gamePublisher){
                    boardGamesListState = getBoardGamesBy(it)
                }
            }
        }
            if (boardGamesListState.isEmpty()){
                NotFound()
            }else{
                Spacer(modifier = Modifier.height(16.dp))
                LazyColumn {
                    items(boardGamesListState){boardGame ->
                        BoardGameCardList(boardGame)
                    }
                }
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun BoardGamesScreenPreview() {
    BoardGamesScreen()
}