package com.braindata.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.braindata.bms.model.Account;

@Repository
public interface SbiRepository extends JpaRepository<Account, Integer> {

	 public List<Account> findByName(String name);
	 public List<Account> findByGender(String gender);
}
