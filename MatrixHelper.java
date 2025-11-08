public class MatrixHelper {

  public static void display(double[][] a) {
    for (double[] i : a) {
      for (int j = 0; j < i.length; j++) {
        System.out.print(i[j]);
        System.out.print("\t");
      }
      System.out.println();
    }
  }
  public static void display(double[] a) {
    for (double i : a) {
      System.out.print(i);
      System.out.print("\t");
    }
    System.out.println();
  }
  public static double[] row(int i, double[][] a) { return a[i]; }
  public static double[] col(int i, double[][] a) {
    double[] out = new double[a[0].length];
    for (int b = 0; b < a[0].length; b++) {
      out[b] = a[b][i];
    }
    return out;
  }
  public static double dotProduct(double[] a, double[] b) {
    if (a.length != b.length) {
      throw new IllegalArgumentException("Invalid input provided.");
    }
    double out = 0;
    for (int i = 0; i < a.length; i++) {
      out += a[i] * b[i];
      //   System.out.print(a[i]);
      //   System.out.print(b[i]);
      //   System.out.println(a[i] * b[i]);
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
    double[][] out = new double[a[0].length][b.length];
    for (int i = 0; i < out.length; i++) {
      for (int j = 0; j < out[0].length; j++) {
        out[i][j] = dotProduct(row(i, a), col(j, b));
      }
    }

    return out;
  }
  public static double[][] transpose(double[][] a) {
    double[][] out = new double[a[0].length][a.length];
    for (int i = 0; i < a.length; i++) {
      double[] r = row(i, a);
      for (int j = 0; j < out.length; j++) {
        out[j][i] = r[j];
      }
    }

    return out;
  }
  public static double[][] rowScale(double[][] a, int row, double scalar) {
    double[][] out = a.clone();
    for (int i = 0; i < a[row].length; i++) {
      out[row][i] = a[row][i] * scalar;
    }
    return out;
  }
  public static double[][] rowOperate(double[][] a, int same, int _new,
                                      double scalar) {
    // subtract scalar*same from new
    double[][] out = a.clone();

    for (int i = 1; i < a.length; i++) {
    }
    return out;
  }

  public static double[][] reduce(double[][] a) {
    double[][] out = a.clone();
    // for R2, R2 -> R2-nR1
    //
    for (int i = 1; i < out.length; i++) {
      double scale = out[i][0] / out[0][0];
      out[i][0] = 0;
      for (int j = 1; j < out[i].length; j++) {
        out[i][j] = out[i][j] * scale;
      }
    }
    return out;
  }
  public static double[] augment(double[][] a, double[] x) {
    return new double[1];
  }
}
