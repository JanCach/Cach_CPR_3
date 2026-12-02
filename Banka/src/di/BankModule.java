package di;

import com.google.inject.AbstractModule;
import accounts.services.AccountService;
import accounts.services.IAccountService;
import notifiers.EmailNotifier;
import notifiers.Notifier;

public class BankModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(Notifier.class).to(EmailNotifier.class);
        bind(IAccountService.class).to(AccountService.class);
    }
}
