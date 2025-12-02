package com.arpitgahlot;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class VoyageUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String school;

    public VoyageUser() {
    }

    public VoyageUser(Integer id, String name, String school) {
        this.id = id;
        this.name = name;
        this.school = school;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        VoyageUser voyageUser = (VoyageUser) o;
        return id == voyageUser.id && Objects.equals(name, voyageUser.name) && Objects.equals(school, voyageUser.school);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, school);
    }
}
