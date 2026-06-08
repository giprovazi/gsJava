package br.com.fiap2espa.gsJava.repository;

import br.com.fiap2espa.gsJava.model.Satelite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SateliteRepository extends JpaRepository<Satelite, Long> {
}
