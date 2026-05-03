package com.example.smartdoclibrary.service;

import com.example.smartdoclibrary.model.Document;
import com.example.smartdoclibrary.repository.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository repository;

    public List<Document> getAllDocuments(){
        return repository.findAll();
    }

    public Document save(Document doc){
        return repository.save(doc);
    }

}