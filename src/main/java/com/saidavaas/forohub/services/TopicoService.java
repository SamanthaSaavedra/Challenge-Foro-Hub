package com.saidavaas.forohub.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.saidavaas.forohub.models.Topico;
import com.saidavaas.forohub.models.dto.TopicoRequest;
import com.saidavaas.forohub.repositories.TopicoRepository;
import com.saidavaas.forohub.utils.OrdenTipo;
import com.saidavaas.forohub.utils.exceptions.TopicoNoEncontradoException;

@Service
@RequiredArgsConstructor
public class TopicoService implements ITopicoService {

    private final TopicoRepository topicoRepository;

    // @Transactional garantiza que si algo falla a mitad, se hace rollback completo
    @Override
    @Transactional
    public Page<Topico> listarTodos(Integer pagina, Integer tamano, OrdenTipo orden) {
        PageRequest pageRequest;

        // Configuramos la paginación según el orden solicitado
        switch (orden) {
            case ASC  -> pageRequest = PageRequest.of(pagina, tamano, Sort.by(CAMPO_ORDEN).ascending());
            case DESC -> pageRequest = PageRequest.of(pagina, tamano, Sort.by(CAMPO_ORDEN).descending());
            default   -> pageRequest = PageRequest.of(pagina, tamano);
        }

        return topicoRepository.findAll(pageRequest);
    }

    @Override
    public Topico buscarPorId(Long id) {
        // orElseThrow: si no encuentra el tópico, lanza nuestra excepción personalizada
        return topicoRepository.findById(id)
                .orElseThrow(() -> new TopicoNoEncontradoException("No existe el tópico con id: " + id));
    }

    @Override
    @Transactional
    public Topico crear(TopicoRequest request) {
        // Creamos la entidad a partir del DTO recibido
        Topico nuevoTopico = new Topico(
                null,            // id = null porque MySQL lo genera automáticamente
                request.titulo(),
                request.mensaje(),
                null,            // fechaCreacion = null porque @PrePersist la asigna
                "ABIERTO",       // status por defecto
                request.autor(),
                request.curso()
        );

        return topicoRepository.save(nuevoTopico);
    }

    @Override
    @Transactional
    public Topico actualizar(Long id, TopicoRequest request) {
        // Buscamos el tópico (lanza excepción si no existe)
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new TopicoNoEncontradoException("No existe el tópico con id: " + id));

        // Actualizamos solo los campos que vienen en el request
        topico.setTitulo(request.titulo());
        topico.setMensaje(request.mensaje());
        topico.setAutor(request.autor());
        topico.setCurso(request.curso());

        // save() con id existente hace UPDATE, no INSERT
        return topicoRepository.save(topico);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        // Verificamos que exista antes de eliminar
        if (!topicoRepository.existsById(id)) {
            throw new TopicoNoEncontradoException("No existe el tópico con id: " + id);
        }
        topicoRepository.deleteById(id);
    }
}
