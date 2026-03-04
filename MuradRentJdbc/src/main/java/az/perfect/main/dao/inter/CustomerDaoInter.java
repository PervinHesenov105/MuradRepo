/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package az.perfect.main.dao.inter;

import az.perfect.main.entity.Car;
import az.perfect.main.entity.Customer;
import java.util.List;

/**
 *
 * @author Perfect
 */
public interface CustomerDaoInter {
     void insert(Customer c);
    void update(Customer c);
    void delete(int id);
    Car getCarById(int id);
    List<Customer> getAllCars();
}
