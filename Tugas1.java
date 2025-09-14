import java.util.Scanner;

class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nilai Massa (kg) : ");
        int nilai_massa=input.nextInt();

        System.out.print("Masukkan Nilai Kecepatan (m/s) : ");
        int nilai_kecepatan=input.nextInt(); 

        System.out.print("Masukkan Nilai Ketinggian (m) : ");
        int nilai_tinggi=input.nextInt();

        int g=10;
        int energi_potensial=nilai_massa*g*nilai_tinggi;
        int energi_kinetik=(nilai_massa*nilai_kecepatan*nilai_kecepatan)/2;
        int energi_mekanik=energi_potensial+energi_kinetik;

        System.out.println("Energi Potensial = "+energi_potensial);
        System.out.println("Energi Kinetik = "+energi_kinetik);
        System.out.println("Energi Mekanik = "+energi_mekanik);
        input.close();

    }
}