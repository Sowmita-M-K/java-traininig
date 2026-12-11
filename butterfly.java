public class butterfly {
    public static void main(String[] args) {
        //outer loop
        for (int i = 1; i <= 4; i++) {
            //left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            //Middle spaces
            for (int k = 1; k <= 2 * (4 - i); k++) {
                System.out.print(" ");
            }
            //right stars
            for (int l = 1; l <= i; l++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //lower half
        for (int i = 3; i >= 1; i--) {
            //left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            //middle space
            for (int k = 1; k <= 2 * (4 - i); k++) {
                System.out.print(" ");
            }
            //right stars
            for (int l = 1; l <= i; l++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}