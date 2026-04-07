package tns;

public class PrimitiveDatatypes {
	
	public static void main(String[] args)
	{
		// byte takes 1 byte
		
		byte byteMax= 127;
		byte byteMin= -128;	
		System.out.println("Min range of byte is "+ byteMin 
				+ " Max Range of byte is "+byteMax );
		
		//short takes 2 byte 
		short shortMax= 32767;
		short shortMin= -32768	;
		System.out.println("Min range of short is "+ shortMin 
				+ " Max Range of short is "+shortMax );
		
		//int takes 4 byte
		int minInt= -2147483648;
		int maxInt=	2147483647;	
		System.out.println("Min range of int is "+ minInt 
				+ " Max Range of int is "+maxInt );
		
		//long takes 8 byte 
		long maxLong=9223372036854775807L;
		long minLong=-9223372036854775808L;	
		System.out.println("Min range of long is "+ maxLong 
				+ " Max Range of long is "+minLong );
		
	}

}
