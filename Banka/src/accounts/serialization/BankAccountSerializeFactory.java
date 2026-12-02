package accounts.serialization;

import accounts.BankAccount;

import com.google.inject.Singleton;

@Singleton
public class BankAccountSerializeFactory {

    public BankAccountSerialize createBankAccountSerialize(BankAccount bankAccount) {
        BankAccountSerialize dto = new BankAccountSerialize();
        dto.bankAccountNumber = bankAccount.getAccountNumber();
        return dto;
    }
}