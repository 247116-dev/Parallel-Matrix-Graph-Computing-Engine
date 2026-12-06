import java.util.Random;
import java.io.Serializable;
public class Matrix implements Serializable {
    public int rows;
    public int cols;
    public double[][] data;

    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    public void fillRandom() {
        Random rand = new Random();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = rand.nextInt(10) + 1;
            }
        }
    }
}