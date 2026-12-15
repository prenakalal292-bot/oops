import transaction.Account;
import reports.Report;

public class MMain {
public static void main (String[]args) {
Account a = new Account(101, 5000);
a.deposit(2000);
a.withdraw(1000);

Report r = new Report();
r.generateaccount(a);
}
}
