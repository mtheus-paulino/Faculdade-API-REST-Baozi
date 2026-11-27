package com.matheus.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.matheus.baozistore.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

}
