/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package az.perfect.main.dao.inter;

import az.perfect.main.entity.Car;
import java.util.List;

/**
 *
 * @author Perfect
 */
public interface CarDaoInter {
    void insert(Car c);
    void update(Car c);
    void delete(int id);
    Car getCarById(int id);
    List<Car> getAllCars();
}
