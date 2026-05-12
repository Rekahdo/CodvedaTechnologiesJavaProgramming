package com.rekahdo.banking_application;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class Database {

    private static final File db = new File("src/main/java/com/rekahdo/banking_application/files/database.txt");
    private static ArrayList<BankAccount> accounts;
    private static BankAccount account;

    private static final String FN = "firstName";
    private static final String LN = "lastName";
    private static final String US = "username";
    private static final String PA = "password";
    private static final String BA = "balance";
    private static final String AN = "accountNum";
    private static final String TP = "transactionPin";

    public static void insertAll(ArrayList<BankAccount> bankAccounts){
        if(bankAccounts != null){
            db.delete();

            accounts.forEach(account -> {
                try(BufferedWriter writer = new BufferedWriter(new FileWriter(db, true))){
                    String accountFormat = """
                    {
                        %s: %s,
                        %s: %s,
                        %s: %s,
                        %s: %s,
                        %s: %s,
                        %s: %s,
                        %s: %s
                    },
                    """.formatted(FN, account.getFirstName(), LN, account.getLastName(), US, account.getUsername(),
                            PA, account.getPassword(), BA, account.getBalance(), AN, account.getAcctNumber(),
                            TP, account.getTransactionPin());

                    writer.write(accountFormat);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }

    }

    public static StatusCode insert(BankAccount acct){
        Optional<BankAccount> optional = findByUsername(acct.getUsername());
        if(optional.isPresent()) return StatusCode.USERNAME_EXIST;

        String accountFormat = """
        {
            %s: %s,
            %s: %s,
            %s: %s,
            %s: %s,
            %s: %s,
            %s: %s,
            %s: %s
        },
        """.formatted(FN, acct.getFirstName(), LN, acct.getLastName(), US, acct.getUsername(),
                PA, acct.getPassword(), BA, 0.0, AN, Utility.generateAcctNumber(),
                TP, acct.getTransactionPin());

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(db, true))){
            writer.write(accountFormat);
        } catch (IOException e) {
            return StatusCode.INTERNAL_ERROR;
        }

        return StatusCode.SUCCESS;
    }

    public static ArrayList<BankAccount> findAll() {
        try(BufferedReader reader = new BufferedReader(new FileReader(db))){
            ArrayList<String> lines = reader.lines()
                    .filter(line -> !line.isBlank())
                    .map(String::trim)
                    .collect(Collectors.toCollection(ArrayList::new));

            accounts = new ArrayList<>();
            lines.forEach(line -> {
                String[] data = line.trim().replaceAll("[,:]", "").split(" ");

                if(line.contains("{"))
                    account = new BankAccount();
                else if(line.contains("}"))
                    accounts.add(account);
                else if(line.contains(FN))
                    account.setFirstName(data[1]);
                else if(line.contains(LN))
                    account.setLastName(data[1]);
                else if(line.contains(US))
                    account.setUsername(data[1]);
                else if(line.contains(PA))
                    account.setPassword(data[1]);
                else if(line.contains(BA))
                    account.setBalance(data[1]);
                else if(line.contains(AN))
                    account.setAcctNumber(data[1]);
                else if(line.contains(TP))
                    account.setTransactionPin(data[1]);
            });
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return accounts;
    }

    private static Optional<BankAccount> find(String field, String value) {
        return switch (field) {
            case US -> findAll().stream()
                    .filter(account -> Objects.equals(value, account.getUsername())).findFirst();
            case AN -> findAll().stream()
                    .filter(account -> Objects.equals(value, account.getAcctNumber())).findFirst();
            default -> Optional.empty();
        };
    }

    public static Optional<BankAccount> findByUsername(String username) {
        return find(US, username.toLowerCase());
    }

    public static Optional<BankAccount> findByAccount(String acctNo) {
        return find(AN, acctNo);
    }

    public static String verifyAccount(String acctNumber) {
        return findByAccount(acctNumber).map(acct -> "%s %s"
                .formatted(acct.getFirstName(), acct.getLastName())).orElse(null);
    }

    public static BankAccount transfer(BankAccount acct, String acctNumber, double amount){
        accounts.forEach(bank -> {
            if(Objects.equals(bank.getAcctNumber(), acct.getAcctNumber())) {
                bank.subtractBalance(amount);
            }

            if(Objects.equals(bank.getAcctNumber(), acctNumber)){
                bank.addBalance(amount);
            }
        });

        insertAll(accounts);
        return findByAccount(acct.getAcctNumber()).orElse(null);
    }

    public static BankAccount deposit(BankAccount acct, String acctNumber, double amount){
        accounts.forEach(bank -> {
            if(Objects.equals(bank.getAcctNumber(), acctNumber)){
                bank.addBalance(amount);
            }
        });

        insertAll(accounts);
        return findByAccount(acct.getAcctNumber()).orElse(null);
    }

    public static BankAccount withdraw(BankAccount acct, double amount) {
        accounts.forEach(bank -> {
            if(Objects.equals(bank.getAcctNumber(), acct.getAcctNumber())) {
                bank.subtractBalance(amount);
            }
        });

        insertAll(accounts);
        return findByAccount(acct.getAcctNumber()).orElse(null);
    }

}
