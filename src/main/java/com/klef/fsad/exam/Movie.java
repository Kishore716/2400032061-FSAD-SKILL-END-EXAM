package com.klef.fsad.exam;
import java.util.Date;
import jakarta.persistence.*;


@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private Date releaseDate;

    private String status;


    // Constructors
    public Movie() {}

    public Movie(String name, Date releaseDate, String status) {
        this.name = name;
        this.releaseDate = releaseDate;
        this.status = status;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Date getReleaseDate() { return releaseDate; }
    public void setReleaseDate(Date releaseDate) { this.releaseDate = releaseDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
   
   
       
    }
   
