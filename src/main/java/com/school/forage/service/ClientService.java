package com.school.forage.service;

import org.springframework.stereotype.Service;

import java.util.List;

import com.school.forage.entity.Client;
import com.school.forage.repository.ClientRepository;

@Service
public class ClientService {

    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    public Client save(Client client) {
        return repository.save(client);
    }

    public List<Client> getAll() {
        return repository.findAll();
    }

    public Client getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
