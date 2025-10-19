import com.challenge.back.model.Account;
import com.challenge.back.model.CorporateCustomer;
import com.challenge.back.model.IndividualCustomer;
import com.challenge.back.service.AccountService;

import java.math.BigDecimal;

public class Main {
	public static void main(String[] args) {
		AccountService<IndividualCustomer> individualService = new AccountService<>();
		IndividualCustomer alice = new IndividualCustomer("Alice", "123.456.789-00");
		Account<IndividualCustomer> accAlice = individualService.createAccount("0001-01", alice);
		
		AccountService<CorporateCustomer> corporateService = new AccountService<>();
		CorporateCustomer acme = new CorporateCustomer("Acme Corp", "12.345.678/0001-99");
		Account<CorporateCustomer> accAcme = corporateService.createAccount("1000-01", acme);
		
		individualService.deposit(accAlice.getId(), new BigDecimal("500.00"));
		System.out.println("Alice balance: " + individualService.findById(accAlice.getId()).get().getBalance());
		
		corporateService.deposit(accAcme.getId(), new BigDecimal("10000.00"));
		System.out.println("Acme saldo: " + corporateService.findById(accAcme.getId()).get().getBalance());
		
		IndividualCustomer bob = new IndividualCustomer("Bob", "987.654.321-00");
		Account<IndividualCustomer> accBob = individualService.createAccount("0001-02", bob);
		individualService.deposit(accBob.getId(), new BigDecimal("200.00"));
		
		individualService.transfer(accAlice.getId(), accBob.getId(), new BigDecimal("150.00"));
		
		System.out.println("Alice balance after transfer: " + individualService.findById(accAlice.getId()).get().getBalance());
		System.out.println("Bob balance after transfer: " + individualService.findById(accBob.getId()).get().getBalance());
		
		Account<IndividualCustomer> a = individualService.findById(accAlice.getId()).get();
		System.out.println("Extract Alice:");
		a.getTransactions().forEach(System.out::println);
	}
}