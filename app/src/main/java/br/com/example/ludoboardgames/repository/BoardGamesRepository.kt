package br.com.example.ludoboardgames.repository

import br.com.example.ludoboardgames.model.BoardGame
import br.com.example.ludoboardgames.model.GamePublisher

fun getAllBoardGames(): List<BoardGame>{
    return listOf(
        BoardGame("Azul", listOf(Asmodee)),
        BoardGame("Ticket To Ride", listOf(Asmodee)),
        BoardGame("Quem foi?", listOf(PaperGames))
    )
}

fun getBoardGamesBy(gamePublisher: GamePublisher): List<BoardGame>{
    return getAllBoardGames().filter { it.gamePublisher.contains(gamePublisher) }
}