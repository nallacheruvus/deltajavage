package com.sa.dbut;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.sa.inte.DBInter;
import com.sat.mods.Logins;

public class DbUtilCls implements DBInter {
	
	static Connection conn = null;
	
	static {
		try {
			Class.forName(className);//class loader
			conn = DriverManager.getConnection(url, uname, password);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

	public List<Logins> retLogins() {
		List<Logins> li = new ArrayList<Logins>();
		try {
			Statement st = conn.createStatement();
			ResultSet rs = st.executeQuery(queryFirst);
			while (rs.next()) {
				li.add(new Logins(rs.getString(1), rs.getString(2)));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return li;
	}

}
