import java.util.Scanner;

public class ReverseString {

    public static String reverse(String str) {
        char[] ch = str.toCharArray();
        int left = 0, right = ch.length - 1;

        while (left < right) {
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }

        return new String(ch);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Reversed String: " + reverse(str));
    }
}
