package br.desafio.backend.magalums.repository;

import br.desafio.backend.magalums.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StatusRepository extends JpaRepository<Status, Long> {
}
