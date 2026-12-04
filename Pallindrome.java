public class Pallindrome {
    public static void main(String[] args) {
        int count = 0;
        int num = 1;

        while (count < 5) {
            if (isPalindrome(num)) {
                System.out.println(num);
                count++;
            }
            num++;
        }
    }

    public static boolean isPalindrome(int n) {
        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        return original == reversed;
    }
}
