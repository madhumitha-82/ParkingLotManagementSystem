package com.parking.util;

public class ActiveTicketException extends Exception{
public String toString() {
	return "Attempting to remove a slot that still has active parking tickets.";
}
}
