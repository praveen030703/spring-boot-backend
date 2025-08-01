package com.example.Branch.Management.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Branch.Management.entity.BranchEntity;
import com.example.Branch.Management.exceptions.ResourceNotFoundException;
import com.example.Branch.Management.repository.BranchRepository;


@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/branch")
public class BranchController {
	
	
	@Autowired
	private BranchRepository branchRepository;
	
//	@GetMapping
//	public String getBranch() {
//		return "Hello API";
//	}
	
	
	@GetMapping
	public List <BranchEntity> getBranch() {
//		
		
		return branchRepository.findAll();
	}
	
	@PostMapping
	public BranchEntity createBranch(@RequestBody BranchEntity branch) {
		return branchRepository.save(branch);
		
	}
	
	@GetMapping("/{id}")
	public BranchEntity getBranchById(@PathVariable Long id) {
		
		return branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found with this id: "+id));
		
	}
	
	@PutMapping("/{id}")
	public BranchEntity updateBranch(@PathVariable Long id, @RequestBody BranchEntity branch) {
		
		BranchEntity branchData = branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found with this id: "+id));
		
		branchData.setBranchName(branch.getBranchName());
		branchData.setBranchCode(branch.getBranchCode());
		branchData.setBranchShortName(branch.getBranchShortName());
		branchData.setDoorno(branch.getDoorno());
		branchData.setStreet(branch.getStreet());
		branchData.setPincode(branch.getPincode());
		branchData.setLocality(branch.getLocality());
		branchData.setCity(branch.getCity());
		branchData.setState(branch.getState());
		branchData.setPanNo(branch.getPanNo());
		branchData.setGstin(branch.getGstin());
		branchData.setBranchType(branch.getBranchType());
		branchData.setVehicleType(branch.getVehicleType());
		branchData.setBranchContact(branch.getBranchContact());
		branchData.setBranchAlternateContact(branch.getBranchAlternateContact());
		branchData.setBranchWhatsapp(branch.getBranchWhatsapp());
		branchData.setBranchEmail(branch.getBranchEmail());
		branchData.setInchargeName(branch.getInchargeName());
		branchData.setInchargeContact(branch.getInchargeContact());
		branchData.setInchargeAlternateContact(branch.getInchargeAlternateContact());
		branchData.setInchargeWhatsapp(branch.getInchargeWhatsapp());
		branchData.setInchargeEmail(branch.getInchargeEmail());
		branchData.setContactPersonName(branch.getContactPersonName());
		branchData.setContactPersonphone(branch.getContactPersonphone());
		branchData.setContactPersonAlternatePhone(branch.getContactPersonAlternatePhone());
		branchData.setContactPersonWhatsapp(branch.getContactPersonWhatsapp());
		branchData.setContactPersonEmail(branch.getContactPersonEmail());
		branchData.setOpeningBalance(branch.getOpeningBalance());
		branchData.setOpeningDate(branch.getOpeningDate());
		branchData.setMinAmount(branch.getMinAmount());
		branchData.setMaxAmount(branch.getMaxAmount());
		branchData.setMonthlyMaxAmount(branch.getMonthlyMaxAmount());
		branchData.setMaxUnallocatedAmount(branch.getMaxUnallocatedAmount());
		branchData.setAdvanceEffectiveDate(branch.getAdvanceEffectiveDate());
		branchData.setAccountNo(branch.getAccountNo());
		branchData.setAccountHolderName(branch.getAccountHolderName());
		branchData.setIfscCode(branch.getIfscCode());
		branchData.setBankName(branch.getBankName());
		branchData.setBankBranchName(branch.getBankBranchName());
		branchData.setStatus(branch.getStatus());
		
		return branchRepository.save(branchData);
		
	}
	
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteBranch(@PathVariable Long id) {
		
		BranchEntity branchData =  branchRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Not Found with this id: "+id));
		branchRepository.delete(branchData);
		return ResponseEntity.ok().build();
		
	}
	
	
	
}
