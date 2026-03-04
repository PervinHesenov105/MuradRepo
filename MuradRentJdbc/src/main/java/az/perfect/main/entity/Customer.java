/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package az.perfect.main.entity;

/**
 *
 * @author Perfect
 */
public class Customer {

    private int customerNumber;
    private String customerName;
    private String customerPhone;

    public Customer() {
    }

    public Customer(int customerNumber) {
        this.customerNumber = customerNumber;
    }
    
    

    public Customer(int customerNumber, String customerName, String customerPhone) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
    }

    public int getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    @Override
    public String toString() {
        return "Customer{" + "customerNumber=" + customerNumber + ", customerName=" + customerName + ", customerPhone=" + customerPhone + '}';
    }
    
    
    

}
