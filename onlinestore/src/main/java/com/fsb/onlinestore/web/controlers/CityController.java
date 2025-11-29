package com.fsb.onlinestore.web.controlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.fsb.onlinestore.business.services.CityService;
import com.fsb.onlinestore.dao.entities.City;
import com.fsb.onlinestore.web.models.CityForm;


import jakarta.validation.Valid;

@Controller
@RequestMapping("/cities")
public class CityController {

    private final CityService cityService;
    
    @Autowired
    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    // Create
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("cityForm", new CityForm());
        return "cities/create";
    }

    @PostMapping("/create")
    public String createCity(@ModelAttribute("cityForm") @Valid CityForm cityForm,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "cities/create";
        }

        City city = new City();
        city.setName(cityForm.getName());
        city.setCapital(cityForm.isCapital());

        try {
            this.cityService.addCity(city);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("duplicatedName", "City with this name already exists");
            return "cities/create";
        }

        return "redirect:/cities";
    }

    // Read
    @GetMapping
    public String showCityList(Model model) {
        model.addAttribute("cities", this.cityService.getAllCities());
        return "cities/list";
    }

    // Update
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        City city = this.cityService.getCity(id);
        if (city == null) {
            return "redirect:/cities";
        }

        CityForm cityForm = new CityForm(city.getName(), city.isCapital());
        model.addAttribute("cityForm", cityForm);
        model.addAttribute("id", city.getId());
        return "cities/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateCity(@PathVariable("id") Long id,
            @ModelAttribute("cityForm") @Valid CityForm cityForm,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            return "cities/edit";
        }

        City city = this.cityService.getCity(id);
        if (city == null) {
            return "redirect:/cities";
        }

        city.setName(cityForm.getName());
        city.setCapital(cityForm.isCapital());

        try {
            this.cityService.updateCity(id, city);
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("duplicatedName", "City with this name already exists");
            return "cities/edit";
        }

        return "redirect:/cities";
    }

    // Delete
    @PostMapping("/{id}/delete")
    public String deleteCity(@PathVariable("id") Long id) {
        this.cityService.deleteCity(id);
        return "redirect:/cities";
    }
}