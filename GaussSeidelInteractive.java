import java.util.InputMismatchException;
import java.util.Scanner;

public class GaussSeidelInteractive {

    /**
     * Fungsi utama buat nyelesaiin Sistem Persamaan Linear (SPL) pake Gauss-Seidel.
     * @param A Matriks koefisien.
     * @param b Vektor konstanta.
     * @param maxIterations Batas maksimal iterasi.
     * @param epsilon Toleransi error untuk kondisi berhenti.
     * @return Array double yang isinya solusi.
     */
    public double[] solve(double[][] A, double[] b, int maxIterations, double epsilon) {
        int n = A.length;
        double[] x = new double[n]; // Solusi awal, semua 0
        double[] p = new double[n]; // Solusi dari iterasi sebelumnya

        if (!isDiagonallyDominant(A)) {
            System.out.println("\nPERINGATAN: Matriks tidak dominan secara diagonal. Hasilnya mungkin tidak akurat atau tidak konvergen.");
        }

        System.out.println("\nMemulai iterasi Gauss-Seidel...");
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("%-10s", "Iterasi");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s", "x" + (i + 1));
        }
        System.out.println("\n----------------------------------------------------------------------");

        int iteration = 0;
        boolean converged = false;
        while (iteration < maxIterations) {
            System.arraycopy(x, 0, p, 0, n);

            for (int i = 0; i < n; i++) {
                double sum = 0.0;
                for (int j = 0; j < n; j++) {
                    if (i != j) {
                        sum += A[i][j] * x[j];
                    }
                }
                x[i] = (b[i] - sum) / A[i][i];
            }

            iteration++;
            
            System.out.printf("%-10d", iteration);
            for (int i = 0; i < n; i++) {
                System.out.printf("%-15.7f", x[i]);
            }
            System.out.println();

            if (hasConverged(x, p, epsilon)) {
                converged = true;
                break;
            }
        }
        
        if (converged) {
            System.out.println("\nIterasi berhenti karena perubahan nilai sudah lebih kecil dari toleransi (" + epsilon + ").");
        } else {
             System.out.println("\nIterasi berhenti karena sudah mencapai batas maksimal (" + maxIterations + " iterasi).");
        }

        return x;
    }

    private boolean isDiagonallyDominant(double[][] A) {
        for (int i = 0; i < A.length; i++) {
            double diagonal = Math.abs(A[i][i]);
            double sumOfOthers = 0.0;
            for (int j = 0; j < A[i].length; j++) {
                if (i != j) {
                    sumOfOthers += Math.abs(A[i][j]);
                }
            }
            if (diagonal <= sumOfOthers) return false;
        }
        return true;
    }

    private boolean hasConverged(double[] x, double[] p, double epsilon) {
        for (int i = 0; i < x.length; i++) {
            if (Math.abs(x[i] - p[i]) > epsilon) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Kalkulator Gauss-Seidel Interaktif ===");
            
            System.out.print("Masukkan jumlah variabel (misal: 3): ");
            int n = scanner.nextInt();

            double[][] A = new double[n][n];
            double[] b = new double[n];

            System.out.println("\nMasukkan koefisien matriks A (angka di depan variabel):");
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.printf("Masukkan A[%d][%d]: ", i + 1, j + 1);
                    A[i][j] = scanner.nextDouble();
                }
            }

            System.out.println("\nMasukkan konstanta vektor b (angka di kanan '='):");
            for (int i = 0; i < n; i++) {
                System.out.printf("Masukkan b[%d]: ", i + 1);
                b[i] = scanner.nextDouble();
            }

            System.out.println("\nPilih kondisi berhenti:");
            System.out.println("1. Berdasarkan jumlah iterasi maksimum.");
            System.out.println("2. Berdasarkan toleransi perubahan nilai.");
            System.out.print("Pilihan kamu (1/2): ");
            int choice = scanner.nextInt();

            int maxIterations = 100;
            double epsilon = 1e-9; 

            if (choice == 1) {
                System.out.print("Masukkan jumlah iterasi maksimum: ");
                maxIterations = scanner.nextInt();
                epsilon = 0; 
            } else if (choice == 2) {
                System.out.print("Masukkan nilai toleransi (misal: 0.0001): ");
                epsilon = scanner.nextDouble();
                maxIterations = 1000;
            } else {
                System.out.println("Pilihan tidak valid. Menggunakan pengaturan default.");
            }

            GaussSeidelInteractive solver = new GaussSeidelInteractive();
            double[] solution = solver.solve(A, b, maxIterations, epsilon);

            System.out.println("\n----------------- HASIL AKHIR -----------------");
            System.out.println("Solusi yang ditemukan:");
            for (int i = 0; i < n; i++) {
                System.out.printf("x%d = %.5f\n", i + 1, solution[i]);
            }
            System.out.println("---------------------------------------------");

        } catch (InputMismatchException e) {
            System.err.println("Input tidak valid! Harap masukkan angka.");
        } finally {
            scanner.close();
        }
    }
}