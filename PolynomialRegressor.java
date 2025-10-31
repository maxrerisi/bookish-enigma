public class PolynomialRegressor {
  public static void main(String[] args) {
    double[][] a = {{-1, 3, 4}, {-4, 2, 8}, {0, 0, 1}};
    double[] b = {-2, 2, 0};
    for (double i : dotProduct(a, b)) {
      System.out.println(i);
    }
  }

  private int degree;
  public static double dotProduct(double[] a, double[] b) {
    if (a.length != b.length) {
      throw new IllegalArgumentException("Invalid input provided.");
    }
    double out = 0;
    for (int i = 0; i < a.length; i++) {
      out += a[i] * b[i];
    }
    return out;
  }
  public static double[] dotProduct(double[][] a, double[] b) {
    if (a[0].length != b.length) {
      throw new IllegalArgumentException("Invalid input provided.");
    }

    double[] out = new double[a.length];
    for (int i = 0; i < b.length; i++) {
      out[i] = dotProduct(a[i], b);
    }
    return out;
  }
  public static double[][] dotProduct(double[][] a, double[][] b) {
    if (a[0].length != b.length) {
      throw new IllegalArgumentException("Invalid input provided.");
    }
    double[][] = new double[][]

        return out;
  }
  public static double[][] transpose(double[][] a) { return; }

  public PolynomialRegressor(int degree) { this.degree = degree; }

  public void fit(double[] x, double[] y) {
    return;
  } // This will be only for a dataset (1,2), (3,4), (5,6) then the input
  would be(1, 3, 5) and(2, 4, 6)
}