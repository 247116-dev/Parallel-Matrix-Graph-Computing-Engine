import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
public class MatrixOperations {
    public static Matrix multiplySequential(Matrix A, Matrix B) {
        Matrix result = new Matrix(A.rows, B.cols);
        for (int i = 0; i < A.rows; i++) {
            for (int j = 0; j < B.cols; j++) {
                for (int k = 0; k < A.cols; k++) {
                    result.data[i][j] += A.data[i][k] * B.data[k][j];
                }
            }
        }
        return result;
    }
    public static Matrix multiplyParallel(Matrix A, Matrix B, int numThreads) throws Exception {
        Matrix result = new Matrix(A.rows, B.cols);
        ExecutorService pool = Executors.newFixedThreadPool(numThreads);

        for (int i = 0; i < A.rows; i++) {
            final int row = i;
            pool.submit(() -> {
                for (int j = 0; j < B.cols; j++) {
                    for (int k = 0; k < A.cols; k++) {
                        result.data[row][j] += A.data[row][k] * B.data[k][j];
                    }
                }
            });
        }

        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.MINUTES);
        return result;
    }
}