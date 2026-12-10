public class pattern19a {
    public static void main(String[] args) {

        int n = 5;

        // First row
        for (int j = 1; j <= 2*n-1; j++) {
            System.out.print("* ");
        }
        System.out.println();

        // Upper part
        for (int i = 1; i < n; i++) {

            // Left stars
            for (int j = 1; j <= n-i; j++) {
                System.out.print("* ");
            }

            // Spaces
            for (int j = 1; j <= 2*i-1; j++) {
                System.out.print("  ");
            }

            // Right stars
            for (int j = 1; j <= n-i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Lower part
        for (int i = 1; i < n; i++) {

            // Left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            // Spaces
            for (int j = 1; j <= 2*(n-i)-1; j++) {
                System.out.print("  ");
            }

            // Right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }

        // Last row
        for (int j = 1; j <= 2*n-1; j++) {
            System.out.print("* ");
        }
    }
}
    
}
