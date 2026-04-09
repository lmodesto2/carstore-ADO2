package com.example.carstore.controller;

import com.example.carstore.model.Car;
import com.example.carstore.service.CarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final CarService carService;

    public HomeController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("car", new Car());
        return "index";
    }

    @PostMapping("/cars")
    public String save(Car car) {
        carService.save(car);
        return "redirect:/cars";
    }

    @GetMapping("/cars")
    public String list(Model model) {
        model.addAttribute("cars", carService.findAll());
        return "dashboard";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        carService.deleteById(id);
        return "redirect:/cars";
    }
}