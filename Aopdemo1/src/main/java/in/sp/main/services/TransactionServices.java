package in.sp.main.services;

import org.springframework.stereotype.Service;

@Service
public class TransactionServices
{
	public void paybyupi()
	{
		System.out.println("----logic for upi------");
	}
	public void paybymobile()
	{
		System.out.println("=======logic for mobile------");
	}

	public void paybybank()
	{
		System.out.println("..........logic for bank...........");
	}
}
