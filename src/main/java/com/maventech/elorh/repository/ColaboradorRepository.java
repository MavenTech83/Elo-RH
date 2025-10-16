package com.maventech.elorh.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maventech.elorh.model.Colaborador;

public interface ColaboradorRepository extends JpaRepository<Colaborador, Long>{
	
	public List <Colaborador> findAllByNomeContainingIgnoreCase(String nome);

}
