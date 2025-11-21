package com.chiranjivi.CRUDUsingJPA.model;

import jakarta.persistence.*;
import lombok.*;
@Data
@Entity(name ="role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;  // USER, ADMIN etc.
}
