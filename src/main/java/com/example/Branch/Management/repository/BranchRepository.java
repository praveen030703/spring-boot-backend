package com.example.Branch.Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Branch.Management.entity.BranchEntity;

public interface BranchRepository extends JpaRepository<BranchEntity,Long>{
	
}
