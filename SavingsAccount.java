public class SavingsAccount {
public String name;
public double balance;
public double interestRate = 0.02; // default 2%

public void displayCustomer(){
    System.out.println("Customer : " + name);
    System.out.println("Balance : " + balance);
    System.out.println("Rate " + interestRate); 
}

public void deposit (int x) {
    if (x <= 0) {
        System.out.println("Peringatan!: jumlah setoran harus positif");
        return;
    }
    balance += x;
    System.out.println("Menyetor : "+x+" | "+" Saldo Sekarang : " +balance);
}

public void withdraw(double y) {

    if (y < 0){
        System.out.println("Peringatan!: jumlah penarikan tidak boleh negatif");
        return;
    }
    balance -= y;
    System.out.println("Tarik : "+y+" | "+" Sisa Saldo : " +balance);
}
//BUNGA BULANAN (Bunga dibayar pertahun = dibagi 12 bulan)
public double calcInterest(){
    double interest = balance*interestRate / 12;
    balance += interest;

    System.out.println("Bunga : " + interest + " Saldo Akhir " + balance);
    return interest;
}
}



    

    


    

