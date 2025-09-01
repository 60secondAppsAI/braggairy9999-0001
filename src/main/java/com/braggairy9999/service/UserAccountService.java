package com.braggairy9999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy9999.domain.UserAccount;
import com.braggairy9999.dto.UserAccountDTO;
import com.braggairy9999.dto.UserAccountSearchDTO;
import com.braggairy9999.dto.UserAccountPageDTO;
import com.braggairy9999.dto.UserAccountConvertCriteriaDTO;
import com.braggairy9999.service.GenericService;
import com.braggairy9999.dto.common.RequestDTO;
import com.braggairy9999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserAccountService extends GenericService<UserAccount, Integer> {

	List<UserAccount> findAll();

	ResultDTO addUserAccount(UserAccountDTO userAccountDTO, RequestDTO requestDTO);

	ResultDTO updateUserAccount(UserAccountDTO userAccountDTO, RequestDTO requestDTO);

    Page<UserAccount> getAllUserAccounts(Pageable pageable);

    Page<UserAccount> getAllUserAccounts(Specification<UserAccount> spec, Pageable pageable);

	ResponseEntity<UserAccountPageDTO> getUserAccounts(UserAccountSearchDTO userAccountSearchDTO);
	
	List<UserAccountDTO> convertUserAccountsToUserAccountDTOs(List<UserAccount> userAccounts, UserAccountConvertCriteriaDTO convertCriteria);

	UserAccountDTO getUserAccountDTOById(Integer userAccountId);







}





