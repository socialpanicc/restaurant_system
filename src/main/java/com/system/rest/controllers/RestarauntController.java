package com.system.rest.controllers;

import com.system.rest.services.RestarauntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/restaraunts")
public class RestarauntController {
    @Autowired
    private RestarauntService restarauntService;
    @GetMapping("/all")
    public ResponseEntity all(){
        return ResponseEntity.ok(restarauntService.getAll());
    }
}
