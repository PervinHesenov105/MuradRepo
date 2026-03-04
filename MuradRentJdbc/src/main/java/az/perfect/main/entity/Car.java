/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package az.perfect.main.entity;

/**
 *
 * @author Perfect
 */
public class Car {
    private int carId;
    private String brand;
    private String model;
    private int year;
    private int price;
    private Customer customer;

    public Car() {
    }

    public Car(int carId, String brand, String model, int year, int price, Customer customer) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "Car{" + "carId=" + carId + ", brand=" + brand + ", model=" + model + ", year=" + year + ", price=" + price + ", customer=" + customer + "\n";
    }

    
    
    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    
    
    
}
