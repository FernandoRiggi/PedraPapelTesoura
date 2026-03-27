package br.edu.ifsp.scl.bes.prdm.sc304453x.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.bes.prdm.sc304453x.pedrapapeltesoura.ui.theme.PedraPapelTesouraTheme

enum class Move(val moveName: String, @DrawableRes val imageResId: Int) {
    ROCK("Pedra", R.drawable.ic_rock),
    PAPER("Papel", R.drawable.ic_paper),
    SCISSOR("Tesoura", R.drawable.ic_scissor)
}

fun playGame(userMove: Move, numberOfBots: Int): Pair<List<Move>, String> {
    val botMoves = List(numberOfBots) { Move.values().random() }

    val allMoves = listOf(userMove) + botMoves

    val uniqueMoves = allMoves.toSet()

    val result = if (uniqueMoves.size == 1 || uniqueMoves.size == 3){
        "Empate"
    } else {
        val movesList = uniqueMoves.toList()
        val moveA = movesList[0]
        val moveB = movesList[1]

        val winningMove = when {
            moveA == Move.ROCK && moveB == Move.SCISSOR -> Move.ROCK
            moveB == Move.ROCK && moveA == Move.SCISSOR -> Move.ROCK

            moveA == Move.SCISSOR && moveB == Move.PAPER -> Move.SCISSOR
            moveB == Move.SCISSOR && moveA == Move.PAPER -> Move.SCISSOR

            moveA == Move.PAPER && moveB == Move.ROCK -> Move.PAPER
            moveB == Move.PAPER && moveA == Move.ROCK -> Move.PAPER

            else -> moveA
        }

        if (userMove == winningMove) "Vitória" else "Derrota"
    }

    return Pair(botMoves, result)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PedraPapelTesouraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    JoKenPoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun JoKenPoScreen(modifier: Modifier = Modifier) {
    var userMove by remember { mutableStateOf<Move?>(null) }
    var botMove by remember { mutableStateOf<Move?>(null) }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Escolha sua jogada:", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

            Button(onClick = {
                userMove = Move.ROCK
                val round = playAgainstBot(Move.ROCK)
                botMove = round.first
                result = round.second
            }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = Move.ROCK.imageResId),
                        contentDescription = "Pedra",
                        modifier = Modifier.size(48.dp) // Tamanho da imagem
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(Move.ROCK.moveName)
                }
            }

            Button(onClick = {
                userMove = Move.PAPER
                val round = playAgainstBot(Move.PAPER)
                botMove = round.first
                result = round.second
            }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = Move.PAPER.imageResId),
                        contentDescription = "Papel",
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(Move.PAPER.moveName)
                }
            }

            Button(onClick = {
                userMove = Move.SCISSOR
                val round = playAgainstBot(Move.SCISSOR)
                botMove = round.first
                result = round.second
            }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Image(
                        painter = painterResource(id = Move.SCISSOR.imageResId),
                        contentDescription = "Tesoura",
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(Move.SCISSOR.moveName)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (userMove != null && botMove != null) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.width(250.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Você", fontSize = 18.sp)
                    Image(
                        painter = painterResource(id = userMove!!.imageResId),
                        contentDescription = userMove!!.moveName,
                        modifier = Modifier.size(64.dp)
                    )
                }

                Text("VS", fontSize = 24.sp)

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Bot", fontSize = 18.sp)
                    Image(
                        painter = painterResource(id = botMove!!.imageResId),
                        contentDescription = botMove!!.moveName,
                        modifier = Modifier.size(64.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Resultado: $result",
                fontSize = 28.sp
            )
        }
    }
}