package tns;

public class AccessModifier {
	
	public int publicVar = 10;
    private int privateVar = 20;
    protected int protectedVar = 30;
    int defaultVar = 40;  // default

    public void showPrivate() {
        System.out.println("Private Variable: " + privateVar);
    }

}
