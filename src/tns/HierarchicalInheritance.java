package tns;

public class HierarchicalInheritance {
	
	public static void main(String[] args) {
		
		SavingAccount s = new SavingAccount();
        s.accountType();
        s.interest();

        CurrentAccount c = new CurrentAccount();
        c.accountType();
        c.overdraft();
	}

}
