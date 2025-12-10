package com.wipro.ndms.service;
import java.util.ArrayList;
import com.wipro.ndms.entity.Donor;
import com.wipro.ndms.util.DonorNotFoundException;
import com.wipro.ndms.util.DuplicateDonorException;
import com.wipro.ndms.util.InvalidDonationException;
import com.wipro.ndms.entity.Donation;
public class DonationService {
	public ArrayList<Donor>donors;
	public ArrayList<Donation>donations;
	public DonationService(ArrayList<Donor>donors, ArrayList<Donation> donations) 
	{
		this.donors=donors;
		this.donations=donations;
	}
	public void addDonor(Donor donor) throws DuplicateDonorException 
	{
		for(Donor d:donors)
		{
			if(d.getDonorId().equals(donor.getDonorId()))
			{
				throw new DuplicateDonorException("Donor ID is already Exists:" + donor.getDonorId());
			}
		}
		donors.add(donor);	
	}
	public Donor findDonor(String donorId) throws DonorNotFoundException 
	{
		for(Donor d:donors)
		{
			if(d.getDonorId().equals(donorId))
				return d;
		}
		throw new DonorNotFoundException("Donor not find with donor id is :"+donorId);
	}
	public void updateDonorDetails(String donorId, String newEmail, String newPhone) throws DonorNotFoundException
	{
		for(Donor d:donors)
		{
			if(d.getDonorId().equals(donorId))
			{
				d.setEmail(newEmail);
				d.setPhone(newPhone);
				return;
			}
		}
		throw new DonorNotFoundException("Donor not found with Id"+donorId);
	}
	public void recordDonation(Donation donation) 
	        throws DonorNotFoundException, InvalidDonationException {
	    for (Donor d : donors) {
	        if (d.getDonorId().equals(donation.getDonorId())) {
	            if (donation.getAmount() <= 0) {
	                throw new InvalidDonationException("Amount must be positive");
	            }
	            if (donation.getPurpose() == null || donation.getPurpose().isBlank()) {
	                throw new InvalidDonationException("Purpose cannot be empty");
	            }
	            donations.add(donation);
	            return;  
	        }
	    }
	    throw new DonorNotFoundException("Donor not found with id is: " + donation.getDonorId());
	}
	public ArrayList<Donation> getDonationHistory (String donorId) throws DonorNotFoundException {
	    Donor donor = findDonor(donorId);
	    ArrayList<Donation> history = new ArrayList<>();
	    for (Donation d : donations) 
	    {
	        if (d.getDonorId().equals(donorId)) 
	        {
	            history.add(d);
	        }
	    }
	    return history;
	}
	public double calculateTotalDonations (String donorId) throws DonorNotFoundException 
	{
		double totalAmount=0;
		for(Donation d:donations)
		{
			if(d.getDonorId().equals(donorId))
			{
				totalAmount+=d.getAmount();
			}
		}
		if(totalAmount==0)
		{
		throw new DonorNotFoundException("The donor is not found with ID is:"+donorId);
		}
		return totalAmount;
	}
	public String generateDonorSummary(String donorId) {
	    try {
	        Donor donor = findDonor(donorId);
	        ArrayList<Donation> history = getDonationHistory(donorId);
	        double total = calculateTotalDonations(donorId);
	        int count = history.size();
	        String lastPurpose = "No donations yet";
	        if (count > 0) {
	            Donation last = history.get(history.size() - 1);
	            lastPurpose = last.getPurpose();
	        }
	        return "Donor Summary:\n" +
	               "Name: " + donor.getName() + "\n" +
	               "Email: " + donor.getEmail() + "\n" +
	               "Total Donations: " + total + "\n" +
	               "Donation Count: " + count + "\n" +
	               "Last Donation Purpose: " + lastPurpose;

	    } catch (Exception e) {
	        return "Donor summary cannot be generated: " + e.getMessage();
	    }
	}
    }
