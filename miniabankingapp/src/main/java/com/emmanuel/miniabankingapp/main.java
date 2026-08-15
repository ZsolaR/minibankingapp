package com.emmanuel.miniabankingapp;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
@EnableTransactionManagement
public class main {
    private static CustomerRepository repo;
    private static TransactionRepository txRepo;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(main.class, args);
        repo = ctx.getBean(CustomerRepository.class);
        txRepo = ctx.getBean(TransactionRepository.class);
        menu();
    }

    private static void menu() {
        while(true) {
            System.out.println("\n=== MINI BANK ===");
            System.out.println("1. Create Account");
            System.out.println("2. Login & Transfer");
            System.out.println("3. View Balance");
            System.out.println("4. View Transaction History.");
            System.out.println("5. Exit.");
            System.out.println("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> transfer();
                case 3 -> viewBalance();
                case 4 -> viewTransactions();
                case 5 -> System.exit(0);
            }
        }
    }

    public static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter 4-digit pin: ");
        Integer pin = sc.nextInt();
        Customer savedCustomer=repo.save(new Customer(name, pin));
        System.out.println("Account created! Welcome to minibank, We've credited you with a starting balance of 1000");
        System.out.println("Your account number is: " + savedCustomer.getAccountNumber());
    }
    public static void viewBalance() {
        System.out.print("Enter Account Number: ");
        Long accountNumber;
        accountNumber = sc.nextLong();
        repo.findByAccountNumber(accountNumber).ifPresentOrElse(
                c -> System.out.println(c.getCustomerName()  +  "Balance: " + c.getBalance()),
                () -> System.out.println("Account not found!")
        );
    }
    private static void viewTransactions() {
        System.out.println("Enter Account Number: ");
        Long accountNumber = sc.nextLong();

        List<Transaction> sent = txRepo.findByFromAccountOrderByTimestampDesc(accountNumber);
        List<Transaction> received =txRepo.findByToAccountOrderByTimestampDesc(accountNumber);

        System.out.println("--- SENT  ---");
        sent.forEach(transaction -> System.out.println(transaction.getTimestamp()
                + " | TO: " + transaction.getToAccount() + "|" + transaction.getAmount()));

        System.out.println("--- RECEIVED ---");
        received.forEach(transaction -> System.out.println(transaction.getTimestamp()
                + " | FROM: " + transaction.getFromAccount() + "|" + transaction.getAmount()));
    }

    @Transactional
    public static void transfer () {
        System.out.print("Input your account number: ");
        Long fromId = sc.nextLong();
        System.out.print("Input recipient account number: ");
        Long toId = sc.nextLong();
        System.out.print("Amount: ");
        Integer amount = sc.nextInt();
        System.out.print("Input Your Pin: ");
        Integer pin = sc.nextInt();

        Customer from = repo.findByCustomerNameAndPassCode(repo.findById(fromId).get().getCustomerName(), pin)
            .orElseThrow(() -> new RuntimeException("Invalid Login Details"));
        Customer to = repo.findById(toId).orElseThrow(() -> new RuntimeException("Receiver not found!"));

        if (from.getBalance() < amount) throw new RuntimeException("Insufficient Funds.");
        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        repo.save(from);
        repo.save(to);

        Transaction tx = new Transaction(fromId, toId, amount, "TRANSFER");
        txRepo.save(tx);
        System.out.println("Transfer Successful!");
    }
}
