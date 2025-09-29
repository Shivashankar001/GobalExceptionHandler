package com.SPM.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SPM.Entity.ProdudtDetailsEntity;

public interface ProductRepository extends JpaRepository<ProdudtDetailsEntity,Integer>{

}
