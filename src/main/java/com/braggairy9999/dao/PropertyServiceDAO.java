package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.PropertyService;





public interface PropertyServiceDAO extends GenericDAO<PropertyService, Integer> {
  
	List<PropertyService> findAll();
	






}


