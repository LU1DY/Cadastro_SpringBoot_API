package vamo.gremio.parcelamentos.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vamo.gremio.parcelamentos.domain.model.Cliente;

import java.util.Arrays;
import java.util.List;

@RestController
public class ClienteController {

    @GetMapping ("/clientes")
    public List<Cliente> listar() {
        var c1 = new Cliente();
        var c2 = new Cliente();
        c1.setId(1L);
        c1.setNome("Luiz Suárez");
        c1.setEmail("LuizAlberto@gmail.com");
        c1.setTelefone("37373737337");

        c2.setId(2L);
        c2.setNome("Kaneman");
        c2.setEmail("kaneman@gmail.com");
        c2.setTelefone("47474747447");


        return Arrays.asList(c1, c2);
    }
}
