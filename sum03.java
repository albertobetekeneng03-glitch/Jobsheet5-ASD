public class sum03 {

    int elemen;
    double[] keuntungan;

    sum03(int elemen) {
        this.elemen = elemen;
        keuntungan = new double[elemen];
    }

    double TotalBF(double arr[]) {
        double total = 0;

        for (int i = 0; i < arr.length; i++) {
            total = total + arr[i];
        }

        return total;
    }

    double TotalDC(double arr[], int l, int r) {

        if (l == r) {
            return arr[l];
        } else {
            int mid = (l + r) / 2;

            double lsum = TotalDC(arr, l, mid);
            double rsum = TotalDC(arr, mid + 1, r);

            return lsum + rsum;
        }
    }
}