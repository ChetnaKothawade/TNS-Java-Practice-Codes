package tns;

public class AccessModifierDriver {
	
	public static void main(String[] args) {
		AccessModifier obj = new AccessModifier();

        System.out.println("Public Variable: " + obj.publicVar);

        // System.out.println(obj.privateVar); //Not accessible
        obj.showPrivate(); 

        System.out.println("Protected Variable: " + obj.protectedVar);
        System.out.println("Default Variable: " + obj.defaultVar);
	}

}
