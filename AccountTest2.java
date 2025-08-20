public class AccountTest2 {
    public static void main(String[] args) {
        System.out.println("======= Banking Salamah =======");
        SavingsAccount sa01 = new SavingsAccount();
        sa01.name = "Azra";
        sa01.balance = 10000;
        sa01.interestRate = 0.02;

        SavingsAccount sa02 = new SavingsAccount();
        sa02.name = "Naya";
        sa02.balance = 10000;
        sa02.interestRate = 0.02;
        System.out.println();

        sa01.displayCustomer();
        System.out.println(" ");
        System.out.println("======= Banking Salamah =======");
        sa02.displayCustomer();

        System.out.println(" ");
        System.out.println("Transaksi Nasabah  "+sa01.name);
        System.out.println(" ");
        sa01.displayCustomer();
        sa01.deposit(50000);
        sa01.withdraw(10000);
        sa01.calcInterest();

        System.out.println(" ");
        System.out.println("Transaksi Nasabah "+sa02.name);
        System.out.println(" ");
        sa02.displayCustomer();
        sa02.deposit(30000);
        sa02.withdraw(20000);
        sa02.calcInterest();


    }
    
}
