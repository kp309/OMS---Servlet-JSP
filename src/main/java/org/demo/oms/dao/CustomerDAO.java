package org.demo.oms.dao;

import org.demo.oms.model.Customer;
import org.demo.oms.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {
    public static boolean emailExists(String email)throws Exception{
        Connection connection= DBUtil.getConnection();
        PreparedStatement ps=connection.prepareStatement("select id from customer where email=?");
        ps.setString(1,email);
        boolean next = ps.executeQuery().next();
        connection.close();
        return next;
    }

    public static void save(Customer customer)throws Exception{
        Connection connection=DBUtil.getConnection();
        PreparedStatement ps=connection.prepareStatement(
                "insert into customer(name,email,phoneNo,password,role)values(?,?,?,?,?)");
        ps.setString(1,customer.getName());
        ps.setString(2,customer.getEmail());
        ps.setString(3,customer.getPhoneNo());
        ps.setString(4,customer.getPassword());
        ps.setString(5,customer.getRole());
        ps.executeUpdate();
        connection.close();
    }

    public static List<Customer> getAll() throws Exception {
        List<Customer> list = new ArrayList<>();
        Connection connection = DBUtil.getConnection();
        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery("select id,name from customer");

        while(rs.next()){
            Customer customer = new Customer();
            customer.setId(rs.getLong(1));
            customer.setName(rs.getString(2));
            list.add(customer);
        }
        connection.close();
        return list;
    }

    public static Customer login(String email, String password) throws Exception {
        Connection con = DBUtil.getConnection();

        String sql = "SELECT * FROM customer WHERE email=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){
            Customer customer = new Customer();
            customer.setId(rs.getLong("id"));
            customer.setName(rs.getString("name"));
            customer.setEmail(rs.getString("email"));
            customer.setRole(rs.getString("role"));

            return customer;
        }
        con.close();
        return null;
    }
}
