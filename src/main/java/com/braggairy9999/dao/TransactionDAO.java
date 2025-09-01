package com.braggairy9999.dao;

import java.util.List;

import com.braggairy9999.dao.GenericDAO;
import com.braggairy9999.domain.Transaction;





public interface TransactionDAO extends GenericDAO<Transaction, Integer> {
  
	List<Transaction> findAll();
	






}


