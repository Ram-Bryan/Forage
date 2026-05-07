package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.Commune;

public interface CommuneRepository extends JpaRepository<Commune, Long> {

}
