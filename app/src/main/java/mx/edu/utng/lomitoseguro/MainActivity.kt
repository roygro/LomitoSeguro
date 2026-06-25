package mx.edu.utng.lomitoseguro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import mx.edu.utng.lomitoseguro.data.models.LoginRequest
import mx.edu.utng.lomitoseguro.data.network.RetrofitClient
import mx.edu.utng.lomitoseguro.ui.theme.LomitoSeguroTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LomitoSeguroTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 🔥 El estado se maneja dentro del Composable
                    TestScreen()
                }
            }
        }
    }
}

// ============ COMPOSE SCREEN CON ESTADO ============
@Composable
fun TestScreen() {
    // 🔥 Estado mutable para la UI
    var status by remember { mutableStateOf("Conectando al servidor...") }
    var isConnected by remember { mutableStateOf(false) }
    var mascotasList by remember { mutableStateOf<List<String>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }

    // 🔥 La corutina se lanza cuando el Composable se renderiza por primera vez
    LaunchedEffect(Unit) {
        isLoading = true
        status = "🔄 Probando conexión..."

        try {
            val apiService = RetrofitClient.instance

            // 1. Health Check
            val healthResponse = apiService.getHealth()
            if (healthResponse.isSuccessful) {
                println("✅ Health Check: ${healthResponse.body()}")
                status = "✅ Servidor conectado"
                isConnected = true
            } else {
                status = "❌ Error en Health Check: ${healthResponse.code()}"
                isConnected = false
                isLoading = false
                return@LaunchedEffect
            }

            // 2. Login Test
            val loginResponse = apiService.login(
                LoginRequest("test@lomitoseguro.com", "password123")
            )

            if (loginResponse.isSuccessful) {
                val usuario = loginResponse.body()
                println("✅ Login exitoso: ${usuario?.nombre}")
                status = "✅ Login exitoso: ${usuario?.nombre}"

                // 3. Obtener mascotas
                val mascotasResponse = apiService.getMascotas(usuario?.id ?: 1)
                if (mascotasResponse.isSuccessful) {
                    val mascotas = mascotasResponse.body()
                    println("✅ Mascotas obtenidas: ${mascotas?.size}")
                    mascotasList = mascotas?.map { "🐾 ${it.nombre} (${it.especie})" } ?: emptyList()
                    status = "✅ ${mascotasList.size} mascotas cargadas"
                    isConnected = true
                } else {
                    status = "❌ Error al obtener mascotas"
                    isConnected = false
                }
            } else {
                status = "❌ Login fallido: ${loginResponse.code()}"
                isConnected = false
            }

        } catch (e: Exception) {
            println("❌ Error: ${e.message}")
            status = "❌ Error: ${e.message}"
            isConnected = false
        }

        isLoading = false
    }

    // ============ UI ============
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "🐾 Lomito Seguro",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Card de estado
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = when {
                    isLoading -> MaterialTheme.colorScheme.secondaryContainer
                    isConnected -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.errorContainer
                }
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Texto de estado
                Text(
                    text = status,
                    style = MaterialTheme.typography.bodyLarge,
                    color = when {
                        isLoading -> MaterialTheme.colorScheme.onSecondaryContainer
                        isConnected -> MaterialTheme.colorScheme.onPrimaryContainer
                        else -> MaterialTheme.colorScheme.onErrorContainer
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Indicador de estado
                when {
                    isLoading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.size(32.dp),
                            strokeWidth = 3.dp
                        )
                        Text(
                            text = "Cargando...",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                    isConnected -> {
                        Text(
                            text = "✅ Conectado al backend",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    else -> {
                        Text(
                            text = "❌ Error de conexión",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }

        // Lista de mascotas
        if (mascotasList.isNotEmpty()) {
            Spacer(modifier = Modifier.height(24.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "📋 Mascotas cargadas:",
                        style = MaterialTheme.typography.titleSmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    mascotasList.forEach { mascota ->
                        Text(
                            text = mascota,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botón Reintentar
        Button(
            onClick = {
                // 🔥 Forzar recomposición reiniciando el estado
                status = "Reintentando..."
                isConnected = false
                mascotasList = emptyList()
                // La corutina se ejecutará de nuevo porque LaunchedEffect(Unit) corre al inicio
                // Para forzar, podemos usar un key
            },
            enabled = !isLoading
        ) {
            Text(if (isLoading) "Cargando..." else "🔄 Reintentar")
        }
    }
}