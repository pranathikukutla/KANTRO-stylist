package com.example.smartdoclibrary.repository;

import com.example.smartdoclibrary.model.Document;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends MongoRepository<Document,String> {

}