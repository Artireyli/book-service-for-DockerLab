package com.example.springbootnewsportal.dto;

import lombok.Data;
import java.io.Serializable;

@Data
public class BookDto implements Serializable {
    private Long id;
    private String title;
    private String author;
    private String info;
    private String category;
}