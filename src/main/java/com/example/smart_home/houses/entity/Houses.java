package com.example.smart_home.houses.entity;

import java.util.ArrayList;
import java.util.List;

import com.example.smart_home.plant.entity.Plants;
import com.example.smart_home.user.entity.Users;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "houses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Houses {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String address;

    @ManyToMany
    @JoinTable(name = "house_members", joinColumns = @JoinColumn(name = "house_id"), inverseJoinColumns = @JoinColumn(name = "member_id"))
    private List<Users> members = new ArrayList<>();

    @OneToMany(mappedBy = "house", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Plants> plants = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "created_by", nullable = false)
    private Users createdBy;
}
