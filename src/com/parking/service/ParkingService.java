package com.parking.service;

import java.sql.Connection;
import java.sql.Timestamp;
import java.util.List;

import com.parking.bean.Slot;
import com.parking.bean.Ticket;
import com.parking.dao.SlotDAO;
import com.parking.dao.TicketDAO;
import com.parking.util.ActiveTicketException;
import com.parking.util.DBUtil;
import com.parking.util.ParkingFullException;
import com.parking.util.ValidationException;

public class ParkingService {
	public Slot viewSlotDetails(String slotId) throws Exception {
	    if (slotId == null || slotId.trim().isEmpty()) {
	        return null;
	    }
	    SlotDAO dao = new SlotDAO();
	    return dao.findSlot(slotId);
	}
	 public List<Slot>viewAllSlots()throws Exception{
	    	SlotDAO SDAO = new SlotDAO();
	    	return  SDAO.viewAllSlots();
	    }
	 public boolean addNewSlot(Slot slot)throws Exception {

			SlotDAO sdao = new SlotDAO();
			if(!slot.getSlotId().isEmpty() && slot.getCapacity()>0 && sdao.findSlot(slot.getSlotId())==null) {
			   return sdao.insertSlot(slot);
			}
			return false;
		}
	 public boolean removeSLot(String SlotId)throws ActiveTicketException,Exception {
		  if (SlotId == null || SlotId.trim().isEmpty()) {
		        return false;
		    }
		    TicketDAO tdao = new TicketDAO();
		    if (tdao.hasActiveTickets(SlotId)) {
		        throw new ActiveTicketException();
		    }
		    SlotDAO sdao = new SlotDAO();
		    return sdao.deleteSlot(SlotId);
	}
public boolean parkVehicle(String SlotId,String VehicleNumber,Timestamp EntryTime)
throws ValidationException, ParkingFullException, Exception {
   if (SlotId == null || SlotId.trim().isEmpty() || VehicleNumber == null || VehicleNumber.trim().isEmpty()|| EntryTime == null) {
      throw new ValidationException();
          }
       SlotDAO sdao = new SlotDAO();
       Slot slot = sdao.findSlot(SlotId);
   if (slot == null) {
          return false;
          }
   if (slot.getOccupiedCount() >= slot.getCapacity()|| slot.getStatus().equalsIgnoreCase("UNAVAILABLE")) {
         throw new ParkingFullException();
          }
Connection con = DBUtil.getDBConnection();
  try {
      con.setAutoCommit(false);
      int newOccupied = slot.getOccupiedCount() + 1;
     boolean slotUpdated =
      sdao.updateOccupiedCount(SlotId, newOccupied);
     TicketDAO tdao = new TicketDAO();
     int ticketId = tdao.generateTicketID();
     Ticket ticket = new Ticket(ticketId,SlotId,VehicleNumber,EntryTime,null,0.0,"ACTIVE");
     boolean ticketRecorded =
     tdao.recordTicket(ticket);
    if (slotUpdated && ticketRecorded) {
    con.commit();
    return true;
     } 
   else {
    con.rollback();
    return false;
        }
    } 
   catch (Exception e) {
   con.rollback();
   return false;
  } 
  finally {
   con.setAutoCommit(true);
   con.close();
            }
        }	
public boolean exitVehicle(int ticketID, Timestamp exitTime)
        throws ValidationException, Exception {
    if (ticketID <= 0 || exitTime == null) {
        throw new ValidationException();
    }
    TicketDAO tdao = new TicketDAO();
    Ticket ticket = tdao.findTicket(ticketID);
    if (ticket == null ||ticket.getStatus().equalsIgnoreCase("CLOSED")) {
        return false;
    }
    Connection con = DBUtil.getDBConnection();
    try {
        con.setAutoCommit(false);
        long duration =exitTime.getTime() - ticket.getEntryTiem().getTime();
        long hours =(duration / (1000 * 60 * 60)) + 1;
        double charges = hours * 20.0;
        boolean ticketClosed =tdao.closeTicket(ticketID, charges, exitTime);
        SlotDAO sdao = new SlotDAO();
        Slot slot = sdao.findSlot(ticket.getSlotId());
        int newOccupied =Math.max(0, slot.getOccupiedCount() - 1);
        boolean slotUpdated = sdao.updateOccupiedCount(ticket.getSlotId(),newOccupied);
        if (ticketClosed && slotUpdated) {
            con.commit();
            return true;
        } else {
            con.rollback();
            return false;
        }
    } catch (Exception e) {
        con.rollback();
        return false;
    } finally {
        con.setAutoCommit(true);
        con.close();
    }
}
   }
