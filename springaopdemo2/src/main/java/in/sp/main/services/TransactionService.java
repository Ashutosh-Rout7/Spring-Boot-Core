package in.sp.main.services;

import org.springframework.stereotype.Service;

//for transaction or service class
  // and also create aspect class
@Service
public class TransactionService
{
	public void upiTransaction()
	{
		System.out.println("-----business logic upi transaction-----");
	}
	public void internetBankingTransaction(int amount)
	{
		System.out.println("-----business logic internetBanking-----");
	}
	
	public void mobileBankingTransaction()
	{
		System.out.println("-----business logic mobileBanking-----");
	}
}
