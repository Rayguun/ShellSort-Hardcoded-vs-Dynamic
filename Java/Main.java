

public class Main
{
	public static void main(String[] args) {
	    //Hard coded arrays
	    
	    int[] testingArray = {5,3,7,89,12,46,4,3,223,58,99};
	    int[] intervalsArray = {4,3,2,1};
	    
	    long timerStart = System.nanoTime();
        HardcodedShellSort(testingArray, intervalsArray);
	    
	    long timerEnd = System.nanoTime();
        long duration = timerEnd - timerStart;
        System.out.println("Sorting the array took the hardcoded shellsort: ");
        System.out.println(duration + " nanoseconds.");
        System.out.printf("%.6f seconds%n", duration /1_000_000_000.0);
        System.out.println();
	    
	    timerStart = System.nanoTime();
	    DynamicShellSort(testingArray);
	    timerEnd = System.nanoTime();
        duration = timerEnd - timerStart;
        System.out.println("Sorting the array took the dynamic shellsort: ");
        System.out.println(duration + " nanoseconds.");
        System.out.printf("%.6f seconds%n", duration /1_000_000_000.0);
        System.out.println();
	    
	    
	    //Random Array Maker for later tests
	    int sizeOfArray = (int)(Math.random() * 100001); 
	    int[] randomArray = new int[sizeOfArray];
	    int arrayNumber = (int)(Math.random() * 100001);
	    for (int i = 0; i < sizeOfArray; i++){
	        randomArray[i] = arrayNumber;
	        arrayNumber = (int)(Math.random() * 100001);
	    }
	    //To make it fair, I made the hardcoded interval slightly dynamic, but still inferior
        int start = sizeOfArray / 10; 
        int[] randomIntervals = new int[start];
        for (int i = start; i >= 0; i--) {
            randomArray[i] = i;
        }
        
        
        
	    timerStart = System.nanoTime();
        HardcodedShellSort(randomArray, randomIntervals);
	    
	    timerEnd = System.nanoTime();
        duration = timerEnd - timerStart;
        System.out.println("Sorting an array of " + sizeOfArray + " took hardcoded shellsort: ");
        System.out.println(duration + " nanoseconds.");
        System.out.printf("%.6f seconds%n", duration /1_000_000_000.0);
        System.out.println();
	    
	    timerStart = System.nanoTime();
	    DynamicShellSort(randomArray);
	    timerEnd = System.nanoTime();
        duration = timerEnd - timerStart;
        System.out.println("Sorting an array of " + sizeOfArray + " took dynamic shellsort: ");
        System.out.println(duration + " nanoseconds.");
        System.out.printf("%.6f seconds%n", duration /1_000_000_000.0);
        System.out.println();
	    
	    
	    
	    
	    /*
	    System.out.println("Random array:");
        for (int i = 0; i < sizeOfArray; i++) {
            System.out.print(myNum[i] + " ");
        }
		*/
}
	
	
	
	public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
    
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
    
            arr[j + 1] = key;
        }
    }

	
	
	public static int[] HardcodedShellSort(int[] arr, int[] intervals) {
        int[] result = arr.clone();  // Work on a copy
    
        for (int gap : intervals) {
            // Perform gapped insertion sort
            for (int i = gap; i < result.length; i++) {
                int temp = result[i];
                int j = i;
    
                while (j >= gap && result[j - gap] > temp) {
                    result[j] = result[j - gap];
                    j -= gap;
                }
    
                result[j] = temp;
            }
        }
    
        return result;
    }

	
	public static int[] DynamicShellSort(int[] arr){
	    //Makes the dynamic intervals
        int n = 0;
        while ((1 << (n + 1)) < arr.length) {
            n++;
        }
        int[] intervals = new int[n];
        for (int i = 0; i < n; i++) {
            intervals[i] = 1 << (n - i - 1);  
        }
        
	    int[] result = arr.clone();  
        for (int gap : intervals) {
            for (int i = gap; i < result.length; i++) {
                int temp = result[i];
                int j = i;
    
                while (j >= gap && result[j - gap] > temp) {
                    result[j] = result[j - gap];
                    j -= gap;
                }
    
                result[j] = temp;
            }
        }
    
        return result;
	}
	
	
	
}
