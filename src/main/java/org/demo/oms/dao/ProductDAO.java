package org.demo.oms.dao;

import org.demo.oms.model.Product;
import org.demo.oms.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public static void saveProductData(Product p)throws Exception{

        Connection c= DBUtil.getConnection();
        PreparedStatement ps=c.prepareStatement(
                "insert into product(name,price,stock_quantity)values(?,?,?)");
        ps.setString(1,p.getName());
        ps.setDouble(2,p.getPrice());
        ps.setLong(3,p.getStockQuantity());
        ps.executeUpdate();
        c.close();
    }

    public static List<Product> getAll() throws Exception {
        List<Product> list = new ArrayList<>();
        Connection connection = DBUtil.getConnection();
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select id,name,price from product");

        while(resultSet.next()){
            Product product = new Product();
            product.setId(resultSet.getLong(1));
            product.setName(resultSet.getString(2));
            product.setPrice(resultSet.getDouble(3));
            list.add(product);
        }
        connection.close();
        return list;
    }

    public static double getPrice(int id) throws Exception {
        Connection connection = DBUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement("select price from product where id=?");
        preparedStatement.setInt(1,id);
        ResultSet resultSet = preparedStatement.executeQuery();
        resultSet.next();
        return resultSet.getDouble(1);
    }
}
