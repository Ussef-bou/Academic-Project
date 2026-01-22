package com.example.Projet_Spring.dto;

public class SprintProgressDTO {

    private Long sprintId;

    private int totalUserStories;
    private int doneUserStories;

    private int totalTasks;
    private int doneTasks;

    private double completionRate; // %

    public int getDoneTasks() {
        return doneTasks;
    }
    public void setDoneTasks(int doneTasks) {
        this.doneTasks = doneTasks;
    }
    public int getDoneUserStories() {
        return doneUserStories;
    }
    public void setDoneUserStories(int doneUserStories) {
        this.doneUserStories = doneUserStories;
    }
    public int getTotalUserStories() {
        return totalUserStories;
    }
    public void setTotalUserStories(int totalUserStories) {
        this.totalUserStories = totalUserStories;
    }
    public int getTotalTasks() {
        return totalTasks;

    }
    public void setTotalTasks(int totalTasks) {
        this.totalTasks = totalTasks;
    }
    public double getCompletionRate() {
        return completionRate;
    }
    public void setCompletionRate(double completionRate) {
        this.completionRate = completionRate;
    }
    public Long getSprintId() {
        return sprintId;
    }
    public void setSprintId(Long sprintId) {
        this.sprintId = sprintId;
    }


}

