package com.example.smart_home.user.entity;

import java.util.ArrayList;
import java.util.List;

import com.example.smart_home.houses.entity.Houses;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "keycloak_sub", unique = true, nullable = false, updatable = false)
    private String keycloakSub;

    private String email;
    private String name;
    private String phoneNumber;
    private String avatar;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToMany (mappedBy = "members")
    private List<Houses> houses = new ArrayList<>();

    @OneToMany (mappedBy = "createdBy")
    private List<Houses> houseCreated = new ArrayList<>();

    public static Users fromKeycloak(String keycloakSub, String email, String name) {
        Users user = new Users();
        user.keycloakSub = keycloakSub;
        user.email = email;
        user.name = name;
        user.active = true;
        return user;
    }
}
