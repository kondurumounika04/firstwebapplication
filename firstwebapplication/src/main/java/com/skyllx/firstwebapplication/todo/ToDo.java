package com.skyllx.firstwebapplication.todo;

import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class ToDo {
    private int id;
    private String username;
    @Size(min=10,message="please add at least min 10 characters")
    private String description;
    private LocalDate targetDate;
    private boolean done;

    public ToDo(int id,  String description, String username, LocalDate targetDate, boolean done) {
        this.id = id;
        this.description = description;
        this.username = username;
        this.targetDate = targetDate;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public LocalDate getTargetDate() {
        return targetDate;
    }

    public void setTargetDate(LocalDate targetDate) {
        this.targetDate = targetDate;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }




    @Override
    public String toString() {
        return "ToDo{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", description='" + description + '\'' +
                ", targetDate=" + targetDate +
                ", done=" + done +
                '}';
    }
}
