package com.saidavaas.forohub.services;

import org.springframework.data.domain.Page;
import com.saidavaas.forohub.models.Topico;
import com.saidavaas.forohub.models.dto.TopicoRequest;
import com.saidavaas.forohub.utils.OrdenTipo;

// Interfaz del servicio de tópicos
// Definir una interfaz es buena práctica: facilita pruebas y cambios de implementación
public interface ITopicoService {

    // Campo por el que se ordenan los resultados
    String CAMPO_ORDEN = "fechaCreacion";

    // Retorna una página de tópicos (paginación)
    // page = número de página (empieza en 0)
    // size = cuántos resultados por página
    // orden = ASC, DESC o NONE
    Page<Topico> listarTodos(Integer pagina, Integer tamano, OrdenTipo orden);

    // Busca un tópico por su ID, lanza excepción si no existe
    Topico buscarPorId(Long id);

    // Crea y guarda un nuevo tópico
    Topico crear(TopicoRequest request);

    // Actualiza los datos de un tópico existente
    Topico actualizar(Long id, TopicoRequest request);

    // Elimina un tópico por ID
    void eliminar(Long id);
}
