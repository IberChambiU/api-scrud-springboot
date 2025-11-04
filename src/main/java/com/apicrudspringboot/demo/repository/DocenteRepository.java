package com.apicrudspringboot.demo.repository;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.model.Docente;

/**
 * Legacy repository interface kept as a plain interface (no Spring Data)
 * so it won't be auto-registered by Spring Data JPA. The active repository
 * is `com.apicrudspringboot.demo.docentes.repository.DocenteRepository`.
 */
@Deprecated
public interface DocenteRepository {
	List<Docente> findAll();
	Optional<Docente> findById(Long id);
	Docente save(Docente docente);
	void deleteById(Long id);
	boolean existsById(Long id);
}
