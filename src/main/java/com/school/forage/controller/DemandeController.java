package com.school.forage.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.school.forage.entity.Client;
import com.school.forage.entity.Commune;
import com.school.forage.entity.Demande;
import com.school.forage.service.ClientService;
import com.school.forage.service.CommuneService;
import com.school.forage.service.DemandeService;

@Controller
@RequestMapping("/demandes")
public class DemandeController {

    private final DemandeService demandeService;
    private final ClientService clientService;
    private final CommuneService communeService;

    public DemandeController(DemandeService demandeService, ClientService clientService, CommuneService communeService) {
        this.demandeService = demandeService;
        this.clientService = clientService;
        this.communeService = communeService;
    }

    @GetMapping("/new")
    public String goToFormCreate(Model model) {
        model.addAttribute("demande", new Demande());
        model.addAttribute("clients", clientService.getAll());
        model.addAttribute("communes", communeService.getAll());
        model.addAttribute("isEdit", false);
        model.addAttribute("actionUrl", "/demandes");
        model.addAttribute("dateValue", formatDate(LocalDateTime.now()));
        return "demande/form";
    }

    @PostMapping
    public String save(
            @RequestParam Long clientId,
            @RequestParam Long communeId,
            @RequestParam String lieu,
            @RequestParam(required = false) String dateDemande) {

        Client client = clientService.getById(clientId);
        Commune commune = communeService.getById(communeId);

        Demande demande = new Demande();
        demande.setClient(client);
        demande.setCommune(commune);
        demande.setLieu(lieu);
        demande.setDateDemande(parseDate(dateDemande));

        demandeService.create(demande);
        return "redirect:/demandes";
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("demandes", demandeService.getAll());
        return "demande/list";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Demande demande = demandeService.getById(id);
        model.addAttribute("demande", demande);
        model.addAttribute("clients", clientService.getAll());
        model.addAttribute("communes", communeService.getAll());
        model.addAttribute("isEdit", true);
        model.addAttribute("actionUrl", "/demandes/" + id + "/edit");
        model.addAttribute("dateValue", formatDate(demande.getDateDemande()));
        return "demande/form";
    }

    @PostMapping("/{id}/edit")
    public String update(
            @PathVariable Long id,
            @RequestParam Long clientId,
            @RequestParam Long communeId,
            @RequestParam String lieu,
            @RequestParam(required = false) String dateDemande) {

        Client client = clientService.getById(clientId);
        Commune commune = communeService.getById(communeId);

        Demande existing = demandeService.getById(id);
        existing.setClient(client);
        existing.setCommune(commune);
        existing.setLieu(lieu);
        existing.setDateDemande(parseDate(dateDemande));

        demandeService.update(existing);
        return "redirect:/demandes";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        demandeService.deleteById(id);
        return "redirect:/demandes";
    }

    private LocalDateTime parseDate(String dateDemande) {
        if (dateDemande == null || dateDemande.isBlank()) {
            return LocalDateTime.now();
        }
        return LocalDateTime.parse(dateDemande, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
    }

    private String formatDate(LocalDateTime date) {
        LocalDateTime value = (date != null) ? date : LocalDateTime.now();
        return value.format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
    }
}
