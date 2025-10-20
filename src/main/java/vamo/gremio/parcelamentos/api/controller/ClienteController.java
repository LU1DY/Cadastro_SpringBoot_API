package vamo.gremio.parcelamentos.api.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vamo.gremio.parcelamentos.domain.model.Cliente;
import vamo.gremio.parcelamentos.domain.repository.ClienteRepository;

import java.util.List;

@AllArgsConstructor
@RestController
public class ClienteController {

    private final ClienteRepository clienteRepository;



    @GetMapping ("/clientes")
    public List<Cliente> listar(){

        return clienteRepository.findByNome("Keanu Reves");
    }


}

