package com.example.smartdoclibrary.controller;

import com.example.smartdoclibrary.model.Document;
import com.example.smartdoclibrary.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin("*")

public class DocumentController {

    @Autowired
    private DocumentService service;

    @GetMapping
    public List<Document> getAll(){
        return service.getAllDocuments();
    }

    @PostMapping
    public Document create(@RequestBody Document doc){
        return service.save(doc);
    }

}