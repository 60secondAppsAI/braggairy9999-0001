package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Resolution;





public interface ResolutionDAO extends GenericDAO<Resolution, Integer> {
  
	List<Resolution> findAll();
	






}


