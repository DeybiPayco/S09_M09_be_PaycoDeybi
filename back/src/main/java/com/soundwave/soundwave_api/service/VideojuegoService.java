package com.soundwave.soundwave_api.service;

import com.soundwave.soundwave_api.model.Videojuego;
import com.soundwave.soundwave_api.repository.VideojuegoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VideojuegoService {

    @Autowired
    private VideojuegoRepository repo;

    public List<Videojuego> listar() {
        return repo.findAll();
    }

    public Videojuego guardar(Videojuego v) {
        return repo.save(v);
    }

    public Optional<Videojuego> buscarPorId(Integer id) {
        return repo.findById(id);
    }

    public Videojuego actualizar(Integer id, Videojuego datos) {
        datos.setId(id);
        return repo.save(datos);
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}
