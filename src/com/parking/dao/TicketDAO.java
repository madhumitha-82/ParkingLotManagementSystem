package com.parking.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

import com.parking.bean.Ticket;
import com.parking.util.DBUtil;

public class TicketDAO {
	public int generateTicketID() throws Exception {
	    Connection con = DBUtil.getDBConnection();
	    String sql = "SELECT COALESCE(MAX(TicketId),1000)+1 FROM TicketTable";
	    PreparedStatement ps = con.prepareStatement(sql);
	    ResultSet rs = ps.executeQuery();
	    if(rs.next()) {
	        return rs.getInt(1);
	    }
	    return -1;
	}
public boolean recordTicket(Ticket ticket)throws Exception {
	Connection con = DBUtil.getDBConnection();
	String sql = "INSERT INTO TicketTable(TicketId, VehicleNumber, SlotId, Status)VALUES (?, ?, ?, ?)";
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1,ticket.getTicketId());
		ps.setString(2,ticket.getVehicleNumber());
		ps.setString(3, ticket.getSlotId());
		ps.setString(4, ticket.getStatus());
		int row = ps.executeUpdate();
		if(row>=1) {
			return true;
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return false;
}
public boolean closeTicket(int TicketId,double Charges, Timestamp ExitTime)throws Exception {
	Connection con = DBUtil.getDBConnection();
	String sql = "UPDATE TicketTable SET ExitTime = ?, Charges = ?, Status = 'CLOSED' WHERE TicketId = ?";
	try {
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setTimestamp(1,ExitTime);
		ps.setDouble(2,Charges);
		ps.setInt(3,TicketId);
		int row = ps.executeUpdate();
		if(row>=1) {
			return true;
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	return false;
}
public boolean hasActiveTickets(String slotId) throws Exception {
    Connection con = DBUtil.getDBConnection();
    String sql ="SELECT COUNT(*) FROM TicketTable WHERE SlotId = ? AND Status = 'ACTIVE'";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setString(1, slotId);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        return rs.getInt(1) > 0;
    }
    return false;
}
public Ticket findTicket(int ticketId) throws Exception {
    Connection con = DBUtil.getDBConnection();
    String sql ="SELECT * FROM TicketTable WHERE TicketId = ?";
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, ticketId);
    ResultSet rs = ps.executeQuery();
    if (rs.next()) {
        Ticket ticket = new Ticket(
                rs.getInt("TicketId"),
                rs.getString("SlotId"),
                rs.getString("VehicleNumber"),
                rs.getTimestamp("EntryTime"),
                rs.getTimestamp("ExitTime"),
                rs.getDouble("Charges"),
                rs.getString("Status")
        );
        return ticket;
    }
    return null;
}
}
