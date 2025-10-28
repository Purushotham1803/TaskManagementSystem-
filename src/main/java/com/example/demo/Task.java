    package com.example.demo;
    import jakarta.persistence.*;
    import lombok.*;

    import java.time.LocalDate;
    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor

    public class Task {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private  String title;
        private String description;
        private boolean completed;
        private LocalDate dueDate;

        public void SetID(Task task) {
            this.id = id;
        }
    }
