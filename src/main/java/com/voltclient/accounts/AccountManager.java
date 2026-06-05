package com.voltclient.accounts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AccountManager {
    private static final List<Account> accounts = new ArrayList<>();
    private static Account activeAccount;

    public static void initialize() {
        accounts.clear();
        accounts.add(new Account("Offline Player", "offline@voltclient.local", false));
        activeAccount = accounts.get(0);
    }

    public static List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    public static Account getActiveAccount() {
        return activeAccount;
    }

    public static void setActiveAccount(Account account) {
        if (accounts.contains(account)) {
            activeAccount = account;
        }
    }

    public static void addAccount(Account account) {
        accounts.add(account);
    }

    public static final class Account {
        private final String displayName;
        private final String identifier;
        private final boolean online;

        public Account(String displayName, String identifier, boolean online) {
            this.displayName = displayName;
            this.identifier = identifier;
            this.online = online;
        }

        public String getDisplayName() {
            return displayName;
        }

        public String getIdentifier() {
            return identifier;
        }

        public boolean isOnline() {
            return online;
        }
    }
}
