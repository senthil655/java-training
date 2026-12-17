
public class RotateMatrix {
    public static void main(String[] args) {

 int[][] arr = {{1, 2, 3},
               {4, 5, 6},
               {7, 8, 9} };

int n = arr.length;

System.out.println("Original Matrix:");
for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Rotate matrix 90 degrees clockwise
        System.out.println("Rotated Matrix:");

        for (int j = 0; j < n; j++) {
            for (int i = n - 1; i >= 0; i--) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
