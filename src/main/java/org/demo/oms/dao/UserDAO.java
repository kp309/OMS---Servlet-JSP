package org.demo.oms.dao;

import org.demo.oms.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    public static boolean login(String name, String password) throws Exception {
        Connection con = DBUtil.getConnection();
        String sql = "SELECT * FROM users WHERE name=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
}
