package org.demo.oms.dao;

import org.demo.oms.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderDAO {

    public static int createOrder(int customerId) throws Exception {
        Connection connection = DBUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(
                "insert into orders(customer_id) values(?)",
                Statement.RETURN_GENERATED_KEYS);

        preparedStatement.setInt(1,customerId);
        preparedStatement.executeUpdate();

        ResultSet resultSet = preparedStatement.getGeneratedKeys();
        resultSet.next();
        return resultSet.getInt(1);
    }

    public static void addItem(int orderId, int productId, int qty, double price) throws Exception {

        Connection connection = DBUtil.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(
                "insert into order_items(order_id,product_id,quantity,price) values(?,?,?,?)");

        preparedStatement.setInt(1,orderId);
        preparedStatement.setInt(2,productId);
        preparedStatement.setInt(3,qty);
        preparedStatement.setDouble(4,price);
        preparedStatement.executeUpdate();
        connection.close();
    }

}
