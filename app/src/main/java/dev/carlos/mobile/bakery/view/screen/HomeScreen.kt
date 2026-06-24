package dev.carlos.mobile.bakery.view.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.time.LocalTime

@Composable
fun HomeScreen() {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {

            Text(
                text = "🥖 Padaria Comunitária",
                style = MaterialTheme.typography.headlineLarge
            )

            Text(
                text = "Feita pela comunidade, para a comunidade.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        item {

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Nossa Missão",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "A Padaria Comunitária é um espaço onde moradores do bairro podem divulgar e vender seus produtos artesanais. Além dos pães produzidos pela própria padaria através da tradicional massa comunitária, também apoiamos pequenos produtores locais, fortalecendo a economia da região."
                    )
                }
            }
        }

        item {

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "🔥 Fornadas do Dia",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    BakeSchedule()

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = "🟢 Em andamento • 🟡 Próxima • 🔴 Encerrada",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "🕒 Horário de Funcionamento",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text("Segunda a Sábado")
                    Text("05:00 às 20:00")
                }
            }
        }

        item {

            ElevatedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "🤝 Faça Parte",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Produz bolos, doces, pães, salgados ou outros alimentos artesanais? Cadastre seus produtos e divulgue seu trabalho para toda a comunidade através da nossa plataforma."
                    )
                }
            }
        }
    }
}

@Composable
fun BakeSchedule() {

    val currentHour = LocalTime.now().hour

    val bakeTimes = listOf(
        BakeTime("05h", 5),
        BakeTime("08h", 8),
        BakeTime("11h", 11),
        BakeTime("13h", 13),
        BakeTime("15h", 15),
        BakeTime("18h", 18)
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {

        bakeTimes.forEach { bake ->

            val color = when {

                currentHour == bake.hour ->
                    Color(0xFF4CAF50)

                currentHour > bake.hour ->
                    Color(0xFFE53935)

                bake.hour ==
                        bakeTimes.firstOrNull {
                            it.hour > currentHour
                        }?.hour ->
                    Color(0xFFFFC107)

                else ->
                    Color.LightGray
            }

            Text(
                text = bake.label,
                color = color,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

data class BakeTime(
    val label: String,
    val hour: Int
)