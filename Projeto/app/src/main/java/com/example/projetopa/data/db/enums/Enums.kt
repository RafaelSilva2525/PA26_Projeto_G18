package com.example.projetopa.data.db.enums

enum class TipoPerfil {
    UTENTE,
    CUIDADOR,
    CRIANCA
}

enum class EstadoGuia {
    NAO_INICIADO,
    EM_CURSO,
    CONCLUIDO
}

enum class TipoTarefa {
    CUIDADO,
    MEDICAMENTO
}

enum class EstadoLembrete {
    AGENDADO,
    A_TOCAR,
    ADIADO,
    FEITO,
    FALHADO,
    CANCELADO
}
