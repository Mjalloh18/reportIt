package com.reportit.reportitbackend.model;

import jakarta.persistence.*;


@Entity
@Table(name="reports")
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private long id;
    private String name;

    public Report(){}

    public Report(String name){
        this.name = name;

    }

    public long getId() {
        return id;
    }
    public String getName(){
        return name;
    }

    public void setName(){
        this.name = name;
    }
}
