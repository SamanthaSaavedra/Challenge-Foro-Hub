package com.saidavaas.forohub.utils;

// Enum para controlar cómo se ordenan los resultados en la lista de tópicos
// Se pasa como parámetro en: GET /topicos?orden=ASC
public enum OrdenTipo {
    ASC,   // Más antiguos primero (fecha_creacion ascendente)
    DESC,  // Más recientes primero (fecha_creacion descendente)
    NONE   // Sin ordenamiento específico
}
