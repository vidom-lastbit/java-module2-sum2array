import java.util.Scanner;

public class SumColumnMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số hàng: ");
        int rows = scanner.nextInt();
        System.out.print("Nhập số cột: ");
        int cols = scanner.nextInt();
        double[][] matrix = new double[rows][cols];
        System.out.println("Nhập các phần tử của ma trận:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("matrix[" + i + "][" + j + "] = ");
                matrix[i][j] = scanner.nextDouble();
            }
        }
        System.out.println("\nMa trận vừa nhập:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.print("\nNhập chỉ số cột muốn tính tổng (0 - " + (cols - 1) + "): ");
        int colIndex = scanner.nextInt();
        if (colIndex < 0 || colIndex >= cols) {
            System.out.println("Cột không hợp lệ!");
        } else {
            double sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += matrix[i][colIndex];
            }
            System.out.println("Tổng các phần tử ở cột " + colIndex + " = " + sum);
        }
    }
}
