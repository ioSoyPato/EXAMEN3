public class Matrix {
    private double[][] matrix;
    protected int rows;
    protected int cols;
    public final int MIN_ROWS = 1;

    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        this.matrix = new double[rows][cols];
    }

    public double get(int row,int col){
        return this.matrix[row][col];
    }

    public void set(int row, int col, double value){
        if (row > this.rows || col>this.cols){
            throw new RuntimeException("NO EXISTE");
        }
        this.matrix[row][col] = value;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                sb.append(this.matrix[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public double[][] getMatrix() {
        return matrix;
    }
}
