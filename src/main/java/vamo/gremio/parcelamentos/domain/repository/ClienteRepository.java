package vamo.gremio.parcelamentos.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vamo.gremio.parcelamentos.domain.model.Cliente;

import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByNome(String nome);
    List<Cliente> findByContaining (String nome);
}
