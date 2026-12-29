package com.example.projetopa.ui.crianca

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.projetopa.ui.theme.Green
import com.example.projetopa.ui.theme.GreenSoft
import com.example.projetopa.ui.theme.Rust
import com.example.projetopa.ui.theme.RustSoft

enum class Movimento { ABANAR, DESCER, PULSAR }

data class PassoCrianca(
    val frase: String,
    val emoji: String,
    val movimento: Movimento,
    @DrawableRes val imagem: Int? = null, // se existir, substitui o emoji
    val duracaoSegundos: Int? = null      // null = avança com o botão
)

data class GuiaCrianca(
    val id: String,
    val titulo: String,
    val emoji: String,
    val cor: Color,
    val corSuave: Color,
    val passos: List<PassoCrianca>
) {
    val automatico get() = passos.all { it.duracaoSegundos != null }
}

private val Azul = Color(0xFF1F5F99)
private val AzulSuave = Color(0xFFE3F0FB)

// TEXTOS PROVISÓRIOS: têm de ser validados pela ULSBE.
val guiasCrianca = listOf(
    GuiaCrianca(
        "maos", "Lavar as mãos", "🧼", Green, GreenSoft,
        listOf(
            PassoCrianca("Molha as mãos e põe sabão.", "🧴", Movimento.DESCER, duracaoSegundos = 7),
            PassoCrianca("Esfrega as palmas.", "👏", Movimento.PULSAR, duracaoSegundos = 7),
            PassoCrianca("Esfrega as costas das mãos.", "🤚", Movimento.ABANAR, duracaoSegundos = 7),
            PassoCrianca("Agora entre os dedos.", "🤝", Movimento.ABANAR, duracaoSegundos = 7),
            PassoCrianca("Não te esqueças dos polegares.", "👍", Movimento.PULSAR, duracaoSegundos = 7),
            PassoCrianca("Esfrega as unhas na palma.", "💅", Movimento.ABANAR, duracaoSegundos = 7),
            PassoCrianca("Passa por água e seca bem.", "🚿", Movimento.DESCER, duracaoSegundos = 8)
        )
    ),
    // O id "pulseira" é novo; os ids "maos" e "penso" mantêm-se para não perder estrelas.
    GuiaCrianca(
        "pulseira", "Pulseira e soro", "🏥", Azul, AzulSuave,
        listOf(
            PassoCrianca("A pulseira diz quem tu és. Não a tires.", "🏷️", Movimento.PULSAR),
            PassoCrianca("O soro entra por um tubo pequenino e ajuda o teu corpo.", "💧", Movimento.DESCER),
            PassoCrianca("Não puxes o tubo nem mexas nele.", "✋", Movimento.ABANAR),
            PassoCrianca("Dói, molhou ou a pulseira caiu? Chama um adulto.", "🙋", Movimento.PULSAR)
        )
    ),
    GuiaCrianca(
        "penso", "O meu penso", "🩹", Rust, RustSoft,
        listOf(
            PassoCrianca("O penso protege a ferida.", "🩹", Movimento.PULSAR),
            PassoCrianca("Não mexas nem tires o penso.", "✋", Movimento.ABANAR),
            PassoCrianca("Mantém o penso seco e limpo.", "✨", Movimento.PULSAR),
            PassoCrianca("Dói, dá comichão ou está a cair? Diz a um adulto.", "🗣️", Movimento.PULSAR)
        )
    )
)