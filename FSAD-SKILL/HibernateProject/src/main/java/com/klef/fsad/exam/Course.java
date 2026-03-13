package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Course Entity Class - Persistent Object mapped to 'course' table
 * Package: com.klef.fsad.exam
 */
@Entity
@Table(name = "course")
public class Course {

    // ─── Primary Key (Auto Generated) ────────────────────────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private int id;

    // ─── Core Attributes ─────────────────────────────────────────────────────
    @Column(name = "course_name", nullable = false, length = 150)
    private String name;

    @Column(name = "course_description", length = 500)
    private String description;

    @Column(name = "course_date")
    private LocalDate date;

    @Column(name = "course_status", length = 50)
    private String status;

    @Column(name = "course_duration")
    private int durationWeeks;

    @Column(name = "instructor_name", length = 100)
    private String instructorName;

    @Column(name = "max_students")
    private int maxStudents;

    @Column(name = "course_fee")
    private double fee;

    // ─── Constructors ─────────────────────────────────────────────────────────
    public Course() {
    }

    public Course(String name, String description, LocalDate date,
                  String status, int durationWeeks, String instructorName,
                  int maxStudents, double fee) {
        this.name           = name;
        this.description    = description;
        this.date           = date;
        this.status         = status;
        this.durationWeeks  = durationWeeks;
        this.instructorName = instructorName;
        this.maxStudents    = maxStudents;
        this.fee            = fee;
    }

    // ─── Getters & Setters ────────────────────────────────────────────────────
    public int getId()                   { return id; }
    public void setId(int id)            { this.id = id; }

    public String getName()              { return name; }
    public void setName(String name)     { this.name = name; }

    public String getDescription()                   { return description; }
    public void setDescription(String description)   { this.description = description; }

    public LocalDate getDate()           { return date; }
    public void setDate(LocalDate date)  { this.date = date; }

    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }

    public int getDurationWeeks()                        { return durationWeeks; }
    public void setDurationWeeks(int durationWeeks)      { this.durationWeeks = durationWeeks; }

    public String getInstructorName()                        { return instructorName; }
    public void setInstructorName(String instructorName)     { this.instructorName = instructorName; }

    public int getMaxStudents()                      { return maxStudents; }
    public void setMaxStudents(int maxStudents)       { this.maxStudents = maxStudents; }

    public double getFee()               { return fee; }
    public void setFee(double fee)       { this.fee = fee; }

    // ─── toString ─────────────────────────────────────────────────────────────
    @Override
    public String toString() {
        return "\n╔══════════════════════════════════════════╗"
             + "\n║           COURSE RECORD DETAILS          ║"
             + "\n╠══════════════════════════════════════════╣"
             + "\n║  ID          : " + id
             + "\n║  Name        : " + name
             + "\n║  Description : " + description
             + "\n║  Date        : " + date
             + "\n║  Status      : " + status
             + "\n║  Duration    : " + durationWeeks + " weeks"
             + "\n║  Instructor  : " + instructorName
             + "\n║  Max Students: " + maxStudents
             + "\n║  Fee         : ₹" + fee
             + "\n╚══════════════════════════════════════════╝";
    }
}
