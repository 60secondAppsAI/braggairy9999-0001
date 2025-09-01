package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Owner;





public interface OwnerDAO extends GenericDAO<Owner, Integer> {
  
	List<Owner> findAll();
	






}


