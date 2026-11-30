import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        if (n == 1) System.out.println("Stop");
        else if (n == 2) System.out.println("Standby");
        else if (n == 3) System.out.println("Go");
        else System.out.println("Unknown");
    }
}