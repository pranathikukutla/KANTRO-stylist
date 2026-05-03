package com.example.smartdoclibrary.model;

import lombok.*;
import org.springframework.data.annotation.Id;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Document {

    @Id
    private String id;

    private String title;
    private String content;
    private String fileName;

}