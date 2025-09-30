package com.dailycodework.sbrdemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.NaturalId;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;

    @NaturalId(mutable = true)
    private String email;

    private String department;
    private String gender;
    private String educationLevel;
    private int courseYear;

    private double averageGrade;
    private String scholarshipStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private double adjustedGrade;

    public void calculateScholarship() {
        if (this.averageGrade < 0 || this.averageGrade > 100) {
            throw new IllegalArgumentException("Average grade must be between 0 and 100");
        }

        this.adjustedGrade = Math.round(this.averageGrade * 0.9);

        if (adjustedGrade < 60) {
            this.scholarshipStatus = "Debts (without scholarship)";
        } else if (adjustedGrade < 77) {
            this.scholarshipStatus = "Without scholarship";
        } else if (adjustedGrade < 85) {
            this.scholarshipStatus = "Simple scholarship";
        } else {
            this.scholarshipStatus = "Increased scholarship";
        }
    }
}

