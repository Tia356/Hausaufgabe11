package h2;

public class H2_main {
	
	private static long[] cache = new long[1000];

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n = 40; 
        benchmark(n);
    }

    
    public static void benchmark(int n) {
    	
        long start = System.nanoTime();
        long result1 = fibonacci(n);
        long end = System.nanoTime();
        System.out.println("Fibonacci rekursiv Ergebnis: " + result1);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (end - start));

        System.out.println();
        
        for (int i = 0; i < cache.length; i++) {
            cache[i] = 0;
        }

        start = System.nanoTime();
        long result2 = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("Fibonacci rekursiv mit Cache Ergebnis: " + result2);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (end - start));

        System.out.println();

        start = System.nanoTime();
        long result3 = fibonacciIterative(n);
        end = System.nanoTime();
        System.out.println("Fibonacci iterativ Ergebnis: " + result3);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (end - start));
    }

    
    public static long fibonacci(int n) {
        if (n <= 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static long fibonacciCached(int n) {
        if (n <= 2) {
            return 1;
        }

        if (cache[n] != 0) {
            return cache[n];
        }

        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        return cache[n];
    }

    public static long fibonacciIterative(int n) {
        if (n <= 2) {
            return 1;
        }

        long prev1 = 1;
        long prev2 = 1;
        long current = 0;

        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2;
            prev1 = prev2;
            prev2 = current;
        }

        return current;

		
   
	}

}
