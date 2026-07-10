package com.parking.util;

public class ParkingFullException extends Exception{
public String toString() {
	return "Slot or lot has no available capacity.";
}
}
