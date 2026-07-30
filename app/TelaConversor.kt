@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaConversor(onVoltar: () -> Unit) {
    // Variáveis que lembram o que foi digitado e o resultado
    var textoDigitado by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("Digite um valor") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Conversor de Temperatura", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        // Campo para o usuário digitar
        OutlinedTextField(
            value = textoDigitado,
            onValueChange = { textoDigitado = it },
            label = { Text("Graus em Celsius") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Botão que faz a conta
        Button(
            onClick = {
                // Tenta transformar o texto em número
                val celsius = textoDigitado.toDoubleOrNull()

                if (celsius != null) {
                    // Se deu certo, faz a conta matemática
                    val fahrenheit = (celsius * 1.8) + 32
                    resultado = "$fahrenheit °F"
                } else {
                    // Se o campo estava vazio ou com letras
                    resultado = "Por favor, digite um número válido!"
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7))
        ) {
            Text("Converter para Fahrenheit")
        }

        Spacer(modifier = Modifier.height(24.dp))
        // Mostra o resultado na tela
        Text(text = resultado, fontSize = 24.sp, color = Color(0xFF0284C7), fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(48.dp))
        // Botão para voltar para o menu principal
        OutlinedButton(onClick = onVoltar) {
            Text("Voltar ao Menu")
        }
    }
}
