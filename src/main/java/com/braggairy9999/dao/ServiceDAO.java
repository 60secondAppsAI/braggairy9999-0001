package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Service;





public interface ServiceDAO extends GenericDAO<Service, Integer> {
  
	List<Service> findAll();
	






}


