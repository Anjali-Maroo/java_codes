import java.util.*;

// Transaction class
class Transaction {
    String type;
    double amount;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
    }

    public String toString() {
        return type + " : " + amount;
    }
}

// Bank Account class
class BankAccount {
    int accountNumber;
    String name;
    double balance;

    List<Transaction> history = new ArrayList<>();
    Stack<Transaction> undoStack = new Stack<>();

    public BankAccount(int accountNumber, String name) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = 0.0;
    }

    // Deposit
    public void deposit(double amount) {
        balance += amount;
        Transaction t = new Transaction("Deposit", amount);
        history.add(t);
        undoStack.push(t);
        System.out.println("Deposited: " + amount);
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        Transaction t = new Transaction("Withdraw", amount);
        history.add(t);
        undoStack.push(t);
        System.out.println("Withdrawn: " + amount);
    }

    // Undo last transaction
    public void undoLastTransaction() {
        if (undoStack.isEmpty()) {
            System.out.println("No transaction to undo!");
            return;
        }

        Transaction last = undoStack.pop();

        if (last.type.equals("Deposit")) {
            balance -= last.amount;
            System.out.println("Undo Deposit: " + last.amount);
        } else if (last.type.equals("Withdraw")) {
            balance += last.amount;
            System.out.println("Undo Withdraw: " + last.amount);
        }

        history.remove(history.size() - 1);
    }

    // Show transaction history
    public void showHistory() {
        System.out.println("Transaction History:");
        for (Transaction t : history) {
            System.out.println(t);
        }
    }

    public void showBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

// Loan Request class
class LoanRequest {
    int accountNumber;
    double amount;

    public LoanRequest(int accountNumber, double amount) {
        this.accountNumber = accountNumber;
        this.amount = amount;
    }

    public String toString() {
        return "Account: " + accountNumber + ", Loan: " + amount;
    }
}

// Main Bank System
public class BankSystem {
    static Map<Integer, BankAccount> accounts = new HashMap<>();
    static Queue<LoanRequest> loanQueue = new LinkedList<>();
    static int accountCounter = 1001;

    // Create account
    public static void createAccount(String name) {
        BankAccount acc = new BankAccount(accountCounter, name);
        accounts.put(accountCounter, acc);
        System.out.println("Account created! Account No: " + accountCounter);
        accountCounter++;
    }

    // Process loan
    public static void processLoan() {
        if (loanQueue.isEmpty()) {
            System.out.println("No loan requests.");
            return;
        }

        LoanRequest loan = loanQueue.poll();
        System.out.println("Processing Loan -> " + loan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Bank System Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show History");
            System.out.println("5. Undo Last Transaction");
            System.out.println("6. Request Loan");
            System.out.println("7. Process Loan");
            System.out.println("8. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();
                    createAccount(name);
                    break;

                case 2:
                    System.out.print("Enter Account No: ");
                    int accNo1 = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double dep = sc.nextDouble();

                    if (accounts.containsKey(accNo1)) {
                        accounts.get(accNo1).deposit(dep);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Account No: ");
                    int accNo2 = sc.nextInt();
                    System.out.print("Enter Amount: ");
                    double wit = sc.nextDouble();

                    if (accounts.containsKey(accNo2)) {
                        accounts.get(accNo2).withdraw(wit);
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    int accNo3 = sc.nextInt();

                    if (accounts.containsKey(accNo3)) {
                        accounts.get(accNo3).showHistory();
                        accounts.get(accNo3).showBalance();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    int accNo4 = sc.nextInt();

                    if (accounts.containsKey(accNo4)) {
                        accounts.get(accNo4).undoLastTransaction();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Account No: ");
                    int accNo5 = sc.nextInt();
                    System.out.print("Enter Loan Amount: ");
                    double loanAmt = sc.nextDouble();

                    loanQueue.add(new LoanRequest(accNo5, loanAmt));
                    System.out.println("Loan request added to queue.");
                    break;

                case 7:
                    processLoan();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
