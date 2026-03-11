public class pangkat03 {

    int nilai;
    int pangkat;

    pangkat03(int nilai, int pangkat) {
        this.nilai = nilai;
        this.pangkat = pangkat;
    }

    int pangkatBF(int nilai, int pangkat) {
        int hasil = 1;

        for (int i = 0; i < pangkat; i++) {
            hasil = hasil * nilai;
        }

        return hasil;
    }

    int pangkatDC(int nilai, int pangkat) {

        if (pangkat == 0) {
            return 1;
        } else {
            return nilai * pangkatDC(nilai, pangkat - 1);
        }
    }
}