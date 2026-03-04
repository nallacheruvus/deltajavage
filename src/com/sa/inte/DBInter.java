package com.sa.inte;

public interface DBInter {
	public String className="com.mysql.cj.jdbc.Driver";//JNDI
	public String uname="root";
	public String password="admin";
	public String url="jdbc:mysql://localhost:3306/deltajavamarch";
	public String queryFirst="select * from logins";
}
