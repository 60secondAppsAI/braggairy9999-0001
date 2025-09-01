package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Complaint;





public interface ComplaintDAO extends GenericDAO<Complaint, Integer> {
  
	List<Complaint> findAll();
	






}


