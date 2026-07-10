package com.parking.bean;

import java.sql.Timestamp;

public class Ticket {
private int TicketId;
private String SlotId;
private String VehicleNumber;
private Timestamp EntryTime;
private Timestamp ExitTime;
private double Charges;
private String Status;
public Ticket(int TicketId,String SlotId,String VehicleNumber,Timestamp EntryTime,Timestamp ExitTime,double Charges,String Status) {
	this.TicketId = TicketId;
	this.SlotId = SlotId;
	this.VehicleNumber = VehicleNumber;
	this.EntryTime = EntryTime;
	this.ExitTime = ExitTime;
	this.Charges = Charges;
	this.Status = Status;
}
public int getTicketId() {
	return TicketId;
}
public void setTicketId(int TicketId) {
	this.TicketId = TicketId;
}
public String getSlotId() {
	return SlotId;
}
public void setSlotId(String SlotId) {
	this.SlotId = SlotId;
}
public String getVehicleNumber() {
	return VehicleNumber;
}
public void setVehicleNumber(String VehicleNumber) {
	this.VehicleNumber = VehicleNumber;
}
public Timestamp getEntryTiem() {
	return EntryTime;
}
public void setentryTime(Timestamp EntryTime) {
	this.EntryTime = EntryTime;
}
public Timestamp getExitTime() {
	return ExitTime;
}
public void setExitTime(Timestamp ExitTime) {
	this.ExitTime = ExitTime;
}
public double getCharges() {
	return Charges;
}
public void setCharges(double Charges) {
	this.Charges = Charges;
}
public String getStatus() {
	return Status;
}
public void setStatus(String Status) {
	this.Status = Status;
}
}
