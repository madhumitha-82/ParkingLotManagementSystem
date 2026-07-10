package com.parking.bean;

public class Slot {
private String SlotId;
private String SlotType;
private int Capacity;
private int OccupiedCount;
private String Status;
public Slot(String SlotId,String SlotType,int Capacity,int OccupiedCount,String Status) {
	this.SlotId =SlotId;
	this.SlotType = SlotType;
	this.Capacity = Capacity;
	this.OccupiedCount = OccupiedCount;
	this.Status = Status;
}
public String getSlotId() {
	return SlotId;
}
public void setSlotId(String SlotId) {
	this.SlotId = SlotId;
}
public String getSlotType() {
	return SlotType;
}
public void setSlotType(String SlotType) {
	this.SlotType = SlotType;
}
public int getCapacity() {
	return Capacity;
}
public void setCapacity(int Capacity) {
	this.Capacity = Capacity;
}
public int getOccupiedCount() {
	return OccupiedCount;
}
public void setOccupiedCount(int OccupiedCount ) {
	this.OccupiedCount = OccupiedCount;
}
public String getStatus() {
	return Status;
}
public void setStatus(String Status) {
	this.Status = Status;
}
}
