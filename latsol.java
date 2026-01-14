import java.util.Scanner;

public class latsol {

    String [] namamahasiswa = new String[3];
    int [] nilaimahasiswa = new int[3];
    boolean dataada = false;
    Scanner go = new Scanner(System.in);

    public void memilihMenu() {
        System.out.println("MENU UTAMA");
        System.out.println("Pilih Proses Yang ingin Dijalankan (1/2/3/4)");
        System.out.println("1. Input Nilai Mahasiswa");
        System.out.println("2. Tampilkan Nilai Mahasiswa");
        System.out.println("3. Hitung Kelulusan Mahasiswa");
        System.out.println("4. Keluar");
    }
    

    public void inputNilai() {
        System.out.print("Masukan nilai mahasiswa 1 = ");
        nilaimahasiswa[0] = go.nextInt();   
        System.out.print("Masukan nilai mahasiswa 2 = ");
        nilaimahasiswa[1] = go.nextInt();
        System.out.print("Masukan nilai mahasiswa 3 = ");
        nilaimahasiswa[2] = go.nextInt();
    }

    public void tampilkanNilai() {
        System.out.println("Nilai akhir mahasiswa 1 = " + nilaimahasiswa[0]);
        System.out.println("Nilai akhir mahasiswa 2 = " + nilaimahasiswa[1]);
        System.out.println("Nilai akhir mahasiswa 3 = " + nilaimahasiswa[2]);
    }

    public void hitungKelulusan() {
        for (int i = 0; i < nilaimahasiswa.length; i++) {
            if (nilaimahasiswa[i] >= 60) {
                System.out.println("Mahasiswa " + (i + 1) + " lulus.");
            } else {
                System.out.println("Mahasiswa " + (i + 1) + " tidak lulus.");
            }
        }
    }
    public static void main(String[] args) {
        latsol obj = new latsol();
        String ulangiprogram;
        Scanner go = new Scanner(System.in);
        do {
            obj.memilihMenu();
            System.out.println("Masukkan pilihan Anda: ");
            int pilihan = go.nextInt();
            switch (pilihan) {
                case 1:
                    obj.inputNilai();
                    obj.dataada = true;
                    break;
                case 2:
                    if (obj.dataada) {
                        obj.tampilkanNilai();
                    } else {
                        System.out.println("Data nilai mahasiswa belum diinput.");
                    }
                    break;
                case 3:
                    if (obj.dataada) {
                        obj.hitungKelulusan();
                    } else {
                        System.out.println("Data nilai mahasiswa belum diinput.");
                    }
                    break;
                case 4:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan Tidak Valid");
                    break;
            }
            System.out.print("Apakah Anda ingin mengulang program? (ya/tidak): ");
            ulangiprogram = go.next();
        } while (ulangiprogram.equalsIgnoreCase("ya"));
    }   
}