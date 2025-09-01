package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Guest;





public interface GuestDAO extends GenericDAO<Guest, Integer> {
  
	List<Guest> findAll();
	






}


