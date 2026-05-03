package com.example.smartdoclibrary.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class SummaryService {

    @Async("taskExecutor")
    public void generateSummaryAsync(String documentId) {

        try {

            System.out.println("Async processing started for: " + documentId);

            Thread.sleep(5000);

            System.out.println("Summary generated for: " + documentId);

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}