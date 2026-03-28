package com.rohan.metro.controller;

import com.rohan.metro.service.MetroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/metro")
@CrossOrigin(origins = "*")
public class MetroController {

    private final MetroService metroService;

    public MetroController(MetroService metroService) {
        this.metroService = metroService;
    }

    @GetMapping("/route")
    public Map<String, Object> getRoute(
            @RequestParam String from,
            @RequestParam String to) {
        return metroService.findShortestPath(from, to);
    }

    @GetMapping("/stations")
    public List<String> getStations() {
        return metroService.getAllStations();
    }
}