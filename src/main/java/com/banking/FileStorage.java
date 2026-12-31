package com.banking;

import com.banking.account.entity.Account;
import com.banking.transaction.Transactions;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileStorage {

    public void saveAccounts(List<Account> accounts, String path) throws IOException{
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(path, StandardCharsets.UTF_8))) {
            for (Account account : accounts) {
                //write account information
                writer.write(
                        account.getAccountNumber() + ","
                        + account.getHolderName() + ","
                        + account.getBalance()
                );
                writer.newLine();

                //write transaction history
//                for (Transactions transaction : account.getTransactions()) {
//                    writer.write(
//                            "TXN,"
//                                    + account.getAccountNumber() + ","
//                                    + transaction.getType() + ","
//                                    + transaction.getAmount() + ","
//                                    + transaction.getTimestamp()
//                    );
//                    writer.newLine();
//                }
            }
        }
    }

    public List<Account> loadAccounts(String path) throws IOException {
        List<Account> accounts = new ArrayList<>();
        Map<String, Account> accountMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(path, StandardCharsets.UTF_8))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                try {
                    if (line.startsWith("TXN,")) {
                        String[] parts = line.split(",", 5);

                        if (parts.length != 5) {
                            throw new IOException("Invalid transaction record.");
                        }

                        String accountNumber = parts[1];
                        Account account = accountMap.get(accountNumber);

                        if (account == null) {
                            throw new IOException("Transaction references an unknown account.");
                        }

                        TransactionType type = TransactionType.valueOf(parts[2]);
                        double amount = Double.parseDouble(parts[3]);
                        LocalDateTime timestamp = LocalDateTime.parse(parts[4]);

                        if (!Double.isFinite(amount) || amount <= 0) {
                            throw new IOException("Invalid transaction amount.");
                        }

                        Transactions transaction = new Transactions(
                                type,
                                amount,
                                timestamp
                        );
                        //account.restoreTransaction(transaction);

                    }
                    else {
                        // Account record
                        String[] parts = line.split(",", 3);
                        if (parts.length != 3) {
                            throw new IOException("Invalid account record.");
                        }

                        String accountNumber = parts[0];
                        String holderName = parts[1];
                        double balance = Double.parseDouble(parts[2]);

                        if (accountMap.containsKey(accountNumber)) {
                            throw new IOException("Duplicate account number.");
                        }

                        Account account = new Account(
                                accountNumber,
                                holderName,
                                balance
                        );
                        accounts.add(account);
                        accountMap.put(accountNumber, account);

                    }
                }
                catch (RuntimeException ex){
                    throw new IOException("Invalid data at line " + lineNumber, ex);
                }
            }
        }

        return accounts;
    }
}
