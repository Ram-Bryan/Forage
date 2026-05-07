package com.school.forage.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.school.forage.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
