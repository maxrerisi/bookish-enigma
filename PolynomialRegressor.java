public class PolynomialRegressor {
  private int degree;
  private double[] x_vector;
  public static void main(String[] args) {
    // Test dot product for 2 matrices
    // double[][] matrix1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    // double[][] matrix2 = {{9, 8, 7}, {6, 5, 4}, {3, 2, 1}};

    // double[][] result = MatrixHelper.dotProduct(matrix1, matrix2);
    // // MatrixHelper.display(result);
    // double[] a = {1, 2, 3};
    // double[] b = {-1, 2, -1};
    // // System.out.print(MatrixHelper.dotProduct(a, b));

    // double[][] matrix3 = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};

    // MatrixHelper.display(matrix3);
    // System.out.println("------------------------------------------");
    // MatrixHelper.display(MatrixHelper.transpose(matrix3));

    double[][] matrix4 = {
        {1, 2, 3, 4, 5}, {6, 7, 8, 9, 10}, {11, 12, 13, 14, 15}};
    MatrixHelper.display(matrix4);
    System.out.println("------------------------------------------");
    MatrixHelper.display(MatrixHelper.reduce(matrix4));
  }

  public PolynomialRegressor(int degree) { this.degree = degree; }

  public void fit(double[] x, double[] y) {
    double[][] A = new double[degree + 1][x.length];
    for (int i = 0; i < x.length; i++) {
      for (int j = 0; j <= degree; j++) {
        A[i][j] = Math.pow(x[i], degree);
      }
    }
    double[][] AT_A = MatrixHelper.dotProduct(MatrixHelper.transpose(A), A);
    // [ ] perhaps cache AT
    double[] AT_y = MatrixHelper.dotProduct(MatrixHelper.transpose(A), y);
    // XXX we need to reduce/augment now, back to mat help
  } // This will be only for a dataset (1,2), (3,4), (5,6) then the input would
    // be(1, 3, 5) and(2, 4, 6)
}