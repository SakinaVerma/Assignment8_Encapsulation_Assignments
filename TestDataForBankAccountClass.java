package encapsulationAssignment;

public class TestDataForBankAccountClass {

    public static void main(String[] args) {

        BankAccount bk  = new BankAccount();
        

        bk.setAccountNumber("123456789");
        bk.setOwner("Sakina Verma");
        bk.setBalance(1000.0);

     
        bk.deposit(800.0);
        bk.withdraw(2000);

      
        bk.printStatement();
    }
        
    }

