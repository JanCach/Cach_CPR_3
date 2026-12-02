import com.google.inject.Inject;
import com.google.inject.Singleton;
import accounts.BankAccount;
import accounts.InterestPoint;
import accounts.StudentAccount;
import accounts.serialization.BankAccountSerialization;
import accounts.serialization.BankAccountXmlJacksonSerializationService;
import accounts.services.AccountService;
import creditCards.CreditCardFactory;
import currencies.CurrencyConverter;
import people.Owner;
import people.services.OwnerService;
import transfers.AccountTransferService;
import transfers.TransferService;

import java.util.ArrayList;
import java.util.List;

import static accounts.CreateAccount.LogAccountStart;
import static accounts.CreateAccount.LogAccountStop;
import static accounts.CreateAccount.TimeDate;

@Singleton
public class App {

    @Inject
    private OwnerService ownerService;

    @Inject
    private AccountService accountService;

    @Inject
    private TransferService transferService;

    @Inject
    private CreditCardFactory creditCardFactory;

    @Inject
    private CurrencyConverter currencyConverter;



    public void run() {

        Owner owner = this.ownerService.createOwner("Tomas", "Pesek");



        // Vytváření účtů pomocí TOVÁRNY (Factory Pattern)
        LogAccountStart();
        TimeDate();
        LogAccountStart();

        BankAccount bankAccount = this.accountService.createCurrentAccount(owner, 1000, "CZK");

        TimeDate();
        LogAccountStop();
        LogAccountStop();

        LogAccountStart();
        TimeDate();
        LogAccountStart();

        BankAccount studentAccount = this.accountService.createStudentAccount(owner, 100,"CZK", "DELTA SŠIE");

        TimeDate();
        LogAccountStop();
        LogAccountStop();

        LogAccountStart();
        TimeDate();
        LogAccountStart();

        BankAccount businessAccount = this.accountService.createBusinessAccount(owner, 100000, "CZK");

        TimeDate();
        LogAccountStop();
        LogAccountStop();


        // Výpočet úroků pro účty implementující InterestPoint
        for (BankAccount account : this.accountService.getAccounts()) {
            if (account instanceof InterestPoint interestPoint) {
                interestPoint.calculateInterest();
            }
        }

        // Výpis škol pro studenty
        for (BankAccount account : this.accountService.getAccounts()) {
            if (account instanceof StudentAccount overrideAccount) {
                System.out.println("School: " + overrideAccount.getSchool());
            }
        }

        // Operace převodů
        transferService.withdraw(bankAccount, 500);
        transferService.addToBalance(bankAccount, 300);
        System.out.println("Current Account Balance: " + bankAccount.getBalance() + " " + bankAccount.getCurrency());
        System.out.println("To je " + this.currencyConverter.convert(bankAccount.getBalance(), bankAccount.getCurrency(), "EUR") + " EUR");
        System.out.println("To je " + this.currencyConverter.convert(bankAccount.getBalance(), bankAccount.getCurrency(), "USD") + " USD");

        AccountTransferService accountTransferService = new AccountTransferService();
        accountTransferService.transfer(businessAccount, studentAccount, 10000);

        System.out.println("New Business Balance: " + businessAccount.getBalance() + " " + businessAccount.getCurrency());
        System.out.println("To je " + this.currencyConverter.convert(businessAccount.getBalance(), businessAccount.getCurrency(), "EUR") + " EUR");
        System.out.println("To je " + this.currencyConverter.convert(businessAccount.getBalance(), businessAccount.getCurrency(), "USD") + " USD");

        System.out.println("New Student Balance: " + studentAccount.getBalance() + " " + studentAccount.getCurrency());
        System.out.println("To je " + this.currencyConverter.convert(studentAccount.getBalance(), studentAccount.getCurrency(), "EUR") + " EUR");
        System.out.println("To je " + this.currencyConverter.convert(studentAccount.getBalance(), studentAccount.getCurrency(), "USD") + " USD");


        // --- SERIALIZACE POMOCÍ JACKSON XML ---
        System.out.println("\n--- SERIALIZACE (Jackson XML) ---");
        BankAccountSerialization jacksonSerializationService = new BankAccountXmlJacksonSerializationService();

        // Serializace jednoho účtu
        String singleAccountXml = jacksonSerializationService.serialize(bankAccount);
        System.out.println("Single Account XML:\n" + singleAccountXml);

        // Serializace všech účtů v seznamu
        String allAccountsXml = jacksonSerializationService.serializeAll(this.accountService.getAccounts());
        System.out.println("All Accounts XML:\n" + allAccountsXml);
        System.out.println("--- KONEC SERIALIZACE ---");
    }
}
