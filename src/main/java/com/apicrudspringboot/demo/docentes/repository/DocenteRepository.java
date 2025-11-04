package com.apicrudspringboot.demo.docentes.repository;

import java.util.List;
import java.util.Optional;

import com.apicrudspringboot.demo.docentes.model.Docente;

/**
 * Legacy repository kept for compatibility; the active JPA repository is
 * `com.apicrudspringboot.demo.docentes.infrastructure.repository.JpaDocenteRepository`.
 */
@Deprecated
public interface DocenteRepository {
	List<Docente> findAll();
	Optional<Docente> findById(Long id);
	Docente save(Docente docente);
	void deleteById(Long id);
	boolean existsById(Long id);
}
