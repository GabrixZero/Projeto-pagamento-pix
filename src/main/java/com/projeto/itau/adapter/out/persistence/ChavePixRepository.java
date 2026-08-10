package com.projeto.itau.adapter.out.persistence;

import com.projeto.itau.domain.entity.ChavePix;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChavePixRepository extends JpaRepository<ChavePix, String> {
}
