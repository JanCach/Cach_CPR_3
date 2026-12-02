package accounts.services;

import accounts.BankAccount;
import accounts.factories.BankAccountFactory;
import people.Owner;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class AccountService implements IAccountService {

    List<BankAccount> accounts = new ArrayList<>();

    @Inject
    BankAccountFactory accountFactory;

    public BankAccount createCurrentAccount(Owner owner, double balance, String currency) {
        BankAccount bankAccount = accountFactory.createCurrentAccount(owner, balance, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createStudentAccount(Owner owner, double balance, String currency, String school) {
        BankAccount bankAccount = accountFactory.createStudentAccount(owner, balance, currency, school);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createSavingAccount(Owner owner, double balance, String currency) {
        BankAccount bankAccount = accountFactory.createSavingAccount(owner, balance, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public BankAccount createBusinessAccount(Owner owner, double balance, String currency) {
        BankAccount bankAccount = accountFactory.createBusinessAccount(owner, balance, currency);
        accounts.add(bankAccount);

        return bankAccount;
    }

    public List<BankAccount> getAccounts() {
        return accounts;
    }
}