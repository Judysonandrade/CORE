package com.ejcore.demo.repository;

import com.ejcore.demo.model.Comercial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComercialRepository extends JpaRepository<Comercial, Long> {
}