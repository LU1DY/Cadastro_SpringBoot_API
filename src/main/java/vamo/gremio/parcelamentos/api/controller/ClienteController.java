package vamo.gremio.parcelamentos.api.controller;

import jakarta.validation.Valid;
import vamo.gremio.parcelamentos.domain.model.Cliente;
import vamo.gremio.parcelamentos.domain.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;

    @GetMapping
    public List<Cliente> listar(){

        return clienteRepository.findAll();

    }

    @GetMapping ("/{clienteId}")
    public ResponseEntity<Cliente> buscar(@PathVariable Long clienteId){

        Optional<Cliente> cliente = clienteRepository.findById(clienteId);

        if (cliente.isPresent()){
            return ResponseEntity.ok(cliente.get());
        }

        return ResponseEntity.notFound().build();

    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Cliente inserir (@Valid @RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }


    @PutMapping("/{clienteId}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long clienteId,@RequestBody Cliente cliente) {
        if (!clienteRepository.existsById(clienteId)) {
            return ResponseEntity.notFound().build();
        } else {
            cliente.setId(clienteId);
            cliente = clienteRepository.save(cliente);

            return ResponseEntity.ok(cliente);
        }
    }

    @DeleteMapping("/{clienteId}")
    public ResponseEntity<Cliente> excluir(@PathVariable Long clienteId, @RequestBody Cliente cliente) {
        if (!clienteRepository.existsById(clienteId)) {
            return ResponseEntity.notFound().build();
        } else {
           clienteRepository.deleteById(clienteId);
           return ResponseEntity.noContent().build();
        }
    }

}
