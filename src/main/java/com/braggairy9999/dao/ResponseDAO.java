package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Response;





public interface ResponseDAO extends GenericDAO<Response, Integer> {
  
	List<Response> findAll();
	






}


