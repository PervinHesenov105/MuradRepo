/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package az.perfect.main.dao.impl;

import az.perfect.main.config.AbstractDao;
import az.perfect.main.dao.inter.CarDaoInter;
import az.perfect.main.entity.Car;
import az.perfect.main.entity.Customer;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Perfect
 */
public class CarDaoImpl extends AbstractDao implements CarDaoInter {

    @Override
    public void insert(Car c) {

        try (Connection conn = connect()) {

            PreparedStatement st = conn.prepareStatement("insert into car(car_id,brand,model,year,price,customer_number)"
                    + "values (?,?,?,?,?,?)");
            st.setInt(1, c.getCarId());
            st.setString(2, c.getBrand());
            st.setString(3, c.getModel());
            st.setInt(4, c.getYear());
            st.setInt(5, c.getPrice());
            st.setInt(6, c.getCustomer().getCustomerNumber());
            st.execute();

        } catch (SQLException ex) {
            System.getLogger(CarDaoImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    @Override
    public void update(Car c) {
        try (Connection conn = connect()) {

            PreparedStatement st = conn.prepareStatement("update car set brand=?,model=?,year=?,price=?,customer_number=? where car_id=?)");

            st.setString(1, c.getBrand());
            st.setString(2, c.getModel());
            st.setInt(3, c.getYear());
            st.setInt(4, c.getPrice());
            st.setInt(5, c.getCustomer().getCustomerNumber());
            st.setInt(6, c.getCarId());
            st.execute();

        } catch (SQLException ex) {
            System.getLogger(CarDaoImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    @Override
    public void delete(int id) {
        try (Connection conn = connect()) {

            PreparedStatement st = conn.prepareStatement("delete from car where car_id=?");

            st.setInt(1, id);
            st.execute();

        } catch (SQLException ex) {
            System.getLogger(CarDaoImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }

    @Override
    public Car getCarById(int id) {
        Car c = null;
        try (Connection conn = connect()) {

            PreparedStatement st = conn.prepareStatement("select * from carcus where car_id=?");
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Customer customer = new Customer(rs.getInt("customer_number"), rs.getString("customer_name"), rs.getString("customer_phone"));
                 c = new Car(rs.getInt("car_id"), rs.getString("brand"), rs.getString("model"), rs.getInt("year"), rs.getInt("price"), customer);
            }

        } catch (SQLException ex) {
            System.getLogger(CarDaoImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        return c;
    }

    @Override
    public List<Car> getAllCars() {
     List<Car> list = new ArrayList<>();
        try (Connection conn = connect()) {

            Statement st = conn.createStatement();
        
            ResultSet rs = st.executeQuery("select * from carcus");
            while(rs.next()){
                Customer customer = new Customer(rs.getInt("customer_number"), rs.getString("customer_name"), rs.getString("customer_phone"));
                Car c = new Car(rs.getInt("car_id"), rs.getString("brand"), rs.getString("model"), rs.getInt("year"), rs.getInt("price"), customer);
                list.add(c);
            }

        } catch (SQLException ex) {
            System.getLogger(CarDaoImpl.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        return list;
    
    
    }

}
