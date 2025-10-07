package vamo.gremio.parcelamentos.api.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vamo.gremio.parcelamentos.domain.model.Cliente;

import java.util.Arrays;
import java.util.List;

@RestController
public class ClienteController {
    @PersistenceContext
    private EntityManager manager;
    @GetMapping ("/clientes")
    public List<Cliente> listar() {
    return manager.createQuery("from Cliente", Cliente.class).getResultList();
    }
}
