package com.vaccine.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vaccine.repository.VaccineRepository;
import com.vaccine.service.VaccineService;


@Controller
public class VaccineController {

    @Autowired
    private VaccineRepository vaccineRepo;

    @Autowired
    private VaccineService vaccineService;

    
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("records", vaccineService.getAllRecords());
        return "dashboard";
    }

    
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("vaccines", vaccineRepo.findAll());
        return "add-vaccine";
    }

    
    @PostMapping("/save")
    public String saveVaccination(
            @RequestParam("vaccineId") Long vaccineId,
            @RequestParam("dateTaken")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate dateTaken) {

        vaccineService.saveVaccine(vaccineId, dateTaken);
        return "redirect:/";
    }
}
