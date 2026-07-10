package com.parking.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.parking.bean.Slot;
import com.parking.util.DBUtil; 

public class SlotDAO {
public Slot findSlot(String SlotId) throws SQLException{
	String sql  = "SELECT*FROM SlotTable WHERE SlotId = ?";
	try(Connection con = DBUtil. getDBConnection();
	PreparedStatement ps = con.prepareStatement(sql)){
	ps.setString(1, SlotId);
	try(ResultSet rs = ps.executeQuery()){
	if(rs.next()) {
		Slot slot = new Slot(
	   rs.getString("SlotId"),
	   rs.getString("SlotType"),
	   rs.getInt("Capacity"),
	   rs.getInt("OccupiedCount"),
	   rs.getString("Status")
	    );
	    return slot; 
	}
	}
	}
	return null;
}
public List<Slot>viewAllSlots()throws SQLException{
	List<Slot>slotList = new  ArrayList<>();
	String sql = "SELECT*FROM SlotTable";
	try(Connection con = DBUtil. getDBConnection();
			PreparedStatement ps = con.prepareStatement(sql);
			ResultSet rs = ps.executeQuery()){
	while(rs.next()) {
		Slot slot = new Slot(
				rs.getString("SlotId"),
				rs.getString("SlotType"),
				rs.getInt("Capacity"),
				rs.getInt("OccupiedCount"),
				rs.getString("Status"));
		slotList.add(slot);
	}
	}
	return  slotList;
} 
public boolean insertSlot(Slot  slot) throws SQLException{
	Connection con = DBUtil. getDBConnection();
	String sql = "INSERT INTO  SlotTable VALUES(?,?,?,?,?)";
	try {
		PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,slot.getSlotId());
			ps.setString(2,slot.getSlotType());
			ps.setInt(3, slot.getCapacity());
			ps.setInt(4, slot.getOccupiedCount());
			ps.setString(5, slot.getStatus());
			int row = ps.executeUpdate();
			if(row>=1) {
				return true;
			}
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return false;
}
public boolean updateOccupiedCount(String SlotId, int newCount)throws Exception {
	Connection con = DBUtil. getDBConnection();
	String sql = "UPDATE SlotTable SET OccupiedCount=? WHERE SlotId=?";
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, newCount);
		ps.setString(2,SlotId);
		int row = ps.executeUpdate();
		if(row>=1) {
			return true;
		}
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	return false;
}
public boolean deleteSlot(String slotId) throws Exception {
    Connection con = DBUtil.getDBConnection();
    String checkSql =
        "SELECT COUNT(*) FROM TicketTable WHERE SlotId=? AND Status='ACTIVE'";
    PreparedStatement checkPs = con.prepareStatement(checkSql);
    checkPs.setString(1, slotId);
    ResultSet rs = checkPs.executeQuery();
    if (rs.next() && rs.getInt(1) > 0) {
        return false;
    }
    String deleteSql =
        "DELETE FROM SlotTable WHERE SlotId=?";
    PreparedStatement deletePs = con.prepareStatement(deleteSql);
    deletePs.setString(1, slotId);
    return deletePs.executeUpdate() > 0;
}
}
