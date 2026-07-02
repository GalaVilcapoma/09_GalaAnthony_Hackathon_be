package com.edufuturo.matricula.repository;

import com.edufuturo.matricula.entity.Promoter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromoterRepository extends JpaRepository<Promoter, String> {
}
