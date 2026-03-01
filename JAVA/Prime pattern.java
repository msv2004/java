import java.util.*;

public class PatternPrime {

    public static void main(String[] args) {
        int n;
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        n = s.nextInt();

        int totalNumbers = n * n;
        List<Integer> primes = generatePrimes(totalNumbers);

        int primeIndex = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (primeIndex < primes.size()) {
                    System.out.print(primes.get(primeIndex) + " ");
                    primeIndex++;
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println("");
        }

        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                if (primeIndex < primes.size()) {
                    System.out.print(primes.get(primeIndex) + " ");
                    primeIndex++;
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println("");
        }

        s.close();
    }

    public static List<Integer> generatePrimes(int limit) {
        List<Integer> primes = new ArrayList<>();
        int num = 2; 
        while (primes.size() < limit) {
            if (isPrime(num)) {
                primes.add(num);
            }
            num++;
        }
        return primes;
    }

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}