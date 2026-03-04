/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package az.perfect.main.config;

import az.perfect.main.dao.impl.CarDaoImpl;
import az.perfect.main.dao.inter.CarDaoInter;

/**
 *
 * @author Perfect
 */
public class Context {
    public static CarDaoInter carDaoInstance(){
        return new CarDaoImpl();
    }
    
  
}
