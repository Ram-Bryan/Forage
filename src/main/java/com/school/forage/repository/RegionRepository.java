package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.Region;

public interface RegionRepository extends JpaRepository<Region, Long> {

}
