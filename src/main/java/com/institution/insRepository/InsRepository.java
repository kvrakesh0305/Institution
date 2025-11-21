package com.institution.insRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.institution.insEntity.Institution;

public interface InsRepository extends JpaRepository<Institution,Integer>{

}
