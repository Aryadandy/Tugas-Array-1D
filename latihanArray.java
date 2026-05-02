import java.util.Scanner;

public class tugasArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] kategori = new String[100];
        int[] harga = new int[100];
        int [] beli = new int[100];
        int [] total = new int[100];
        int totalharga = 0, jumlahData = 0, menu = 0;

        do {
            System.out.println("-- Menu Pemesanan Tiket Surabaya Zoo--");
            System.out.println("1. Input Kategori dan Harga");
            System.out.println("2. Input Jumlah Beli");
            System.out.println("3. Hitung Total");
            System.out.println("4. Keluar Program");
            System.out.print("Pilih Menu = ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("");
                    System.out.println("--- Menu Input Kategori dan Harga ---");
                    System.out.print("Berapa Jumlah Data = ");
                    jumlahData = sc.nextInt();
                    
                    for (int i = 0; i < jumlahData; i++) {
                        System.out.println("");
                        sc.nextLine();
                        System.out.print("Input Kategori = ");
                        kategori[i] = sc.nextLine();
                        System.out.print("Input Harga = ");
                        harga[i] = sc.nextInt();
                    }

                    System.out.println("");
                    break;

                case 2:
                    if (jumlahData == 0) {
                        System.out.println("");
                        System.out.println("Masukkan kategori dulu di menu 1!");
                        System.out.println("");
                    }
                    System.out.println("");
                    System.out.println("--- Menu Input Jumlah Beli ---");
                    for (int i = 0; i < jumlahData; i++) {
                        System.out.println("Kategori ke-"+(i+1)+" = "+kategori[i] +" | Harga = "+harga[i]);
                        System.out.print("Jumlah Tiket = ");
                        beli [i] = sc.nextInt();
                        System.out.println("");
                    }
                    break;

                case 3:
                    if (jumlahData == 0) {
                        System.out.println("Masukkan Data Terlebih Dahulu !!!");
                    }
                    for (int i = 0; i < jumlahData; i++) {
                        total [i] = harga[i] * beli[i];
                        totalharga = totalharga + total[i];
                    }
                    System.out.println("");
                    System.out.println("--- Rincian Tiket Surabaya Zoo ---");
                    for (int i = 0; i < jumlahData; i++) {
                        System.out.println(kategori[i] + " x " + beli[i] + " = " + total[i]);
                    }
                    System.out.println("------------------------");
                    System.out.println("");
                    System.out.println("Total Bayar = "+totalharga);
                    System.out.println("");
                    break;
                
                case 4:
                    System.out.println("Terima Kasih");
                    System.exit( 0);
                    break;
            }
        } while(true);
    }
}
