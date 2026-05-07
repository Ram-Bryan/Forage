package com.school.forage.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.school.forage.entity.Client;
import com.school.forage.service.ClientService;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clients", clientService.getAll());
        return "client/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("client", new Client());
        model.addAttribute("isEdit", false);
        model.addAttribute("actionUrl", "/clients");
        return "client/form";
    }

    @PostMapping
    public String create(
            @RequestParam String nom,
            @RequestParam(required = false) String adresse,
            @RequestParam(required = false) String telephone) {
        Client client = new Client();
        client.setNom(nom);
        client.setAdresse(adresse);
        client.setTelephone(telephone);
        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientService.getById(id));
        model.addAttribute("isEdit", true);
        model.addAttribute("actionUrl", "/clients/" + id + "/edit");
        return "client/form";
    }

    @PostMapping("/{id}/edit")
    public String update(
            @PathVariable Long id,
            @RequestParam String nom,
            @RequestParam(required = false) String adresse,
            @RequestParam(required = false) String telephone) {
        Client existing = clientService.getById(id);
        existing.setNom(nom);
        existing.setAdresse(adresse);
        existing.setTelephone(telephone);
        clientService.save(existing);
        return "redirect:/clients";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        clientService.deleteById(id);
        return "redirect:/clients";
    }
}
