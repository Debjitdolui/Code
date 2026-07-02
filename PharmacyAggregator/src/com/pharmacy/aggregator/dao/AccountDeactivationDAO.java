package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.AccountDeactivation;

public interface AccountDeactivationDAO {
    void addAccountDeactivation(AccountDeactivation deactivation);
    AccountDeactivation getAccountDeactivationById(int deactivationId);
    List<AccountDeactivation> getDeactivationsByUserId(int userId);
    void updateAccountDeactivation(AccountDeactivation deactivation);
    void deleteAccountDeactivation(int deactivationId);
}
