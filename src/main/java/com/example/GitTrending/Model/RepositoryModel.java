package com.example.GitTrending.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

public class RepositoryModel {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    int id;
    String description;
    int stars;
    String Author;
    boolean open;
    int views;
}
