package com.pluralsight;

import java.time.LocalDate;

public class Vehicle extends Asset {
    private String makeModel;
    private int year;
    private int odometer;

    public Vehicle(String description, String dateAcquired, double originalCost, String makeModel, int year, int odometer) {
        super(description, dateAcquired,originalCost);
        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    @Override
    public double getValue() {
        int currentYear = LocalDate.now().getYear();
        int old = currentYear - year;
        double value;

        if (old <= 3){
            value = getOriginalCost()-(getOriginalCost()*0.03 * old);
        } else if (old <=6) {
            value = getOriginalCost()-(getOriginalCost()*0.06* old);
            
        } else if (old <= 10) {
            value = getOriginalCost()-(getOriginalCost() * 0.08 * old);

        }else {
            value = 1000;
        }
        if (odometer > 100000 && !makeModel.contains("Honda") && !makeModel.contains("Toyota")){
            value *= 0.75;
        }
        return value;
    }
}


