import java.util.Scanner;

class Main {
    public static void main(String[] args) {

 Scanner sc = new Scanner(System.in);

  int a[][] = new int[2][2];
    System.out.println("Enter 4 elements:");

  for (int i = 0; i < 2; i++) {
  for (int j = 0; j < 2; j++) {
   a[i][j] = sc.nextInt();
            }
        }

int det = a[0][0] * a[1][1] -
 a[0][1] * a[1][0];

 if (det == 0) {
   System.out.println("Inverse does not exist");
  }
 else {
   System.out.println("Inverse Matrix:");

   System.out.println((double) a[1][1] / det + " " +
                               (double) -a[0][1] / det);

   System.out.println((double) -a[1][0] / det + " " +
                               (double) a[0][0] / det);
  }

  sc.close();
 }
}