package tns;

public class ForEachLoop {
	
	public static void main(String[] args) {
		
		System.out.println("For-Each Loop:");
        int arr[] = {10, 20, 30, 40, 50};

        for (int num : arr) {
            System.out.println(num);
        }
        
        //Find maximum in array using for-each
        int arr1[] = {10, 25, 7, 89, 45};
        int max = arr1[0];

        for (int value : arr1) {
            if (value > max) {
                max = value;
            }
        }
        System.out.println("Maximum value: " + max);
	}
}
