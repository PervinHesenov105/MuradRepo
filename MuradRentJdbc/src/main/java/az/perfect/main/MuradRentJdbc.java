
package az.perfect.main;

import az.perfect.main.config.Context;
import az.perfect.main.dao.inter.CarDaoInter;


public class MuradRentJdbc {

    public static void main(String[] args) {
     CarDaoInter cDao =Context.carDaoInstance();
    
    
        System.out.println(cDao.getAllCars());
     
    }
}
