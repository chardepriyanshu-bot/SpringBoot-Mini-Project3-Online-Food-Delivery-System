package com.pc.FoodDao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pc.model.FoodOrder;

@Repository("foodDAO")
public class FoodDAOImpl implements IFoodDAO{
	private static final String INSERT_QUERY="""
			INSERT INTO FOODORDER (ORDERID,CUSTOMERNAME,ITEMNAME,QUANTITY,PRICE,TOTALAMOUNT)
			VALUES (f.NEXTVAL,?,?,?,?,?)
			""";
	private static final String GET_ALL_ORDER="""
			SELECT ORDERID,CUSTOMERNAME,ITEMNAME,QUANTITY,PRICE,TOTALAMOUNT 
			FROM FOODORDER
			""";
	private static final String DELETE_QUERY="""
			 DELETE FROM FOODORDER
			 WHERE ORDERID=?
			""";
	private static final String UPDATE_QUERY="""
			UPDATE FOODORDER SET CUSTOMERNAME=?, ITEMNAME=?,QUANTITY=?, PRICE=?, TOTALAMOUNT=?
			WHERE ORDERID=?
			""";
	@Autowired
	private DataSource ds;

	@Override
	public int placeOrder(FoodOrder o) throws Exception {
		int result=0;
		try(Connection con=ds.getConnection();
				PreparedStatement pstmt=con.prepareStatement(INSERT_QUERY);
				){
			pstmt.setString(1, o.getCustomerName());
			pstmt.setString(2, o.getItemName());
			pstmt.setInt(3,o.getQuantity());
			pstmt.setDouble(4,o.getPrice());
			pstmt.setDouble(5, o.getTotalAmount());
			result=pstmt.executeUpdate();
		}
		return result;
	}

	@Override
	public List<FoodOrder> getAllOrders() throws Exception {
		List<FoodOrder> list=new ArrayList<FoodOrder>();
		try(Connection con=ds.getConnection();
				PreparedStatement pstmt=con.prepareStatement(GET_ALL_ORDER);
				){
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				FoodOrder f=new FoodOrder();
				f.setOrderId(rs.getInt(1));
				f.setCustomerName(rs.getString(2));
				f.setItemName(rs.getString(3));
				f.setQuantity(rs.getInt(4));
				f.setPrice(rs.getDouble(5));
				f.setTotalAmount(rs.getDouble(6));
				list.add(f);
			}
		}
		return list;
	}

	@Override
	public int deleteOrder(int orderId) throws Exception {
		int result=0;
		try(Connection con=ds.getConnection();
				PreparedStatement pstmt=con.prepareStatement(DELETE_QUERY);
				){
			pstmt.setInt(1,orderId);
			result=pstmt.executeUpdate();
		}
		return result;
	}

	@Override
	public int updateOrder(FoodOrder o) throws Exception {
		int result=0;
		try(Connection con=ds.getConnection();
				PreparedStatement pstmt=con.prepareStatement(UPDATE_QUERY);
				){
			pstmt.setString(1, o.getCustomerName());
			pstmt.setString(2, o.getItemName());
			pstmt.setInt(3,o.getQuantity());
			pstmt.setDouble(4,o.getPrice());
			pstmt.setDouble(5, o.getTotalAmount());
			pstmt.setInt(6, o.getOrderId());
			result=pstmt.executeUpdate();
		}
		return result;
	}

}
