package com.mycompany.ejercicio2;

public class Temperatura {

    private double celsius;

    public Temperatura(double celsius) {
        this.celsius = celsius;
    }

    public boolean esValida() {
        return celsius >= -273.15;
    }

    public double getCelsius() {
        return celsius;
    }

    public double convertirFahrenheit() {
        return (celsius * 9 / 5) + 32;
    }

    public double convertirKelvin() {
        return celsius + 273.15;
    }
}