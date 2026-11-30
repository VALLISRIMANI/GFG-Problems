import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        int num = 0;
        
        for (int i = 0; i < n; i++) {
            num += 2;
            if (i != n - 1) System.out.print(num + " ");
            else System.out.print(num);
        }

        sc.close();
    }
}