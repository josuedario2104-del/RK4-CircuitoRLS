public class RK4CircuitoRLC {

    static double R = 0.4;
    static double L = 1.0;
    static double C = 1.0;

    static double f1(double t, double q, double i) {
        return i;
    }

    static double f2(double t, double q, double i) {
        return -(R / L) * i - (1.0 / (L * C)) * q;
    }

    static double solucionExacta(double t) {
        double w = Math.sqrt(1.0 / (L * C) - Math.pow(R / (2.0 * L), 2));
        return Math.exp(-R * t / (2.0 * L)) *
                (Math.cos(w * t) + (R / (2.0 * L * w)) * Math.sin(w * t));
    }

    static double[] rk4(double t, double q, double i, double h) {
        double k1q = h * f1(t, q, i);
        double k1i = h * f2(t, q, i);

        double k2q = h * f1(t + h / 2, q + k1q / 2, i + k1i / 2);
        double k2i = h * f2(t + h / 2, q + k1q / 2, i + k1i / 2);

        double k3q = h * f1(t + h / 2, q + k2q / 2, i + k2i / 2);
        double k3i = h * f2(t + h / 2, q + k2q / 2, i + k2i / 2);

        double k4q = h * f1(t + h, q + k3q, i + k3i);
        double k4i = h * f2(t + h, q + k3q, i + k3i);

        double nuevaQ = q + (k1q + 2 * k2q + 2 * k3q + k4q) / 6;
        double nuevaI = i + (k1i + 2 * k2i + 2 * k3i + k4i) / 6;

        return new double[]{nuevaQ, nuevaI};
    }

    public static void main(String[] args) {
        double t = 0.0;
        double q = 1.0;
        double i = 0.0;
        double h = 0.2;
        double tf = 5.0;

        int n = (int) (tf / h);

        System.out.println("Iteracion\tTiempo\tCarga\tCorriente\tSolucion exacta\tError");

        for (int j = 0; j <= n; j++) {
            double exacta = solucionExacta(t);
            double error = Math.abs(q - exacta);

            System.out.printf("%d\t%.4f\t%.8f\t%.8f\t%.8f\t%.10f%n",
                    j, t, q, i, exacta, error);

            if (j < n) {
                double[] resultado = rk4(t, q, i, h);
                q = resultado[0];
                i = resultado[1];
                t += h;
            }
        }
    }
}
