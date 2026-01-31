package ru.netology.daohibernate.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "PERSONS")
public class Person {

    @EmbeddedId
    private PersonId id;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;

    protected Person() {
    }

    public PersonId getId() {
        return id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getCityOfLiving() {
        return cityOfLiving;
    }

}