package com.example.healthmanage.entity;

public class HealthData {
    private int stepCount;
    private int heartRate;
    private double weight;
    private int height;

    public int getStepCount() {
        return stepCount;
    }

    public void setStepCount(int stepCount) {
        this.stepCount = stepCount;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(int heartRate) {
        this.heartRate = heartRate;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    private String date;


    public HealthData( double weight,int height, int heartRate,int stepCount,String date) {
        this.stepCount = stepCount;
        this.heartRate = heartRate;
        this.weight = weight;
        this.height=height;
        this.date=date;
    }
}
