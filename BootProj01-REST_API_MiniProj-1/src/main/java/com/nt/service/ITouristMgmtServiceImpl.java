package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.Entity.Tourist;
import com.nt.Repo.ITouristRepo;

@Service
public class ITouristMgmtServiceImpl implements ITouristMgmtService {

	@Autowired
	public ITouristRepo touristRepo;

	@Override
	public String registerTourist(Tourist tourist) {
		// TODO Auto-generated method stub
		int idVal = touristRepo.save(tourist).getTid();
		return "Tourist Details:: " +idVal;
	}

}
