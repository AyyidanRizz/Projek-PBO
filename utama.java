package Encapsulation;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.*;

public class utama {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        baju a=new baju();
        menu m=new menu();
        polo p=new polo();
        oneck o=new oneck();

        m.mnTipe();
        System.out.print("\nMasukkan jumlah pemesanan: ");
        int jum=input.nextInt();
        int toHar=0;
        ArrayList<String> pesanan=new ArrayList<>();

        for(int i=1;i<=jum;i++){

            System.out.println("\nPesanan Kaos ke-"+i);
            int tipe;

            while(true){
                System.out.print("Pilihan tipe kaos: ");
                tipe=input.nextInt();
                if(tipe==1) {
                    a.setTipe("Kaos Lengan Pendek");
                    a.setHarga(20000);
                    break;
                }else if(tipe==2) {
                    a.setTipe("Kaos Lengan Panjang");
                    a.setHarga(25000);
                    break;
                } else{
                    System.out.println("\nPilihan tidak ada, silakan coba lagi!");
                }
            }

            m.mnWarna();
            int warna;
            while(true){
                System.out.print("Pilihan warna: ");
                warna=input.nextInt();

                if(warna==1){
                    a.setWarna("Hitam");
                    break;
                }else if(warna==2){
                    a.setWarna("Putih");
                    break;
                }else if (warna==3){
                    a.setWarna("Abu-Abu");
                    break;
                }else{
                    System.out.println("\nPilihan tidak ada, silahkan coba lagi!");
                }
            }

            m.mnSize();
            int cm;
            while(true){
                System.out.print("Pilihan Ukuran: ");
                cm=input.nextInt();

                if(cm==1){
                    a.setSize("S");
                    break;
                }else if(cm==2){
                    a.setSize("M");
                    break;
                }else if(cm==3){
                    a.setSize("L");
                    break;
                }else if(cm==4){
                    a.setSize("XL");
                    break;
                }else{
                    System.out.println("\nPilihan tidak ada, silahkan coba lagi!");
                }
            }

            m.mnKerah();
            int kerah;
            String tipeKerah="";
            while(true){
            System.out.print("Model Kerah Yang Anda Inginkan: ");
            kerah=input.nextInt();
            if(kerah==1){
                tipeKerah="Polo";
                p.modelkerah();
                break;
            }else if(kerah==2){
                tipeKerah="O-Neck";
                o.modelkerah();
                break;
            }else{
                System.out.println("\nPilihan tidak ada, silahkan coba lagi!");
            }
        }
            toHar+=a.getHarga();
            pesanan.add(
                i+". "+a.getTipe()+" ("+a.getWarna()+")("+a.getSize()+")("+tipeKerah+") - Rp"+a.getHarga()
            );
        }

        m.mnPembayaran();
        System.out.print("\nMasukkan Metode Pembayaran: ");
        int bayar=input.nextInt();
        int nom=0;
        int kembalian=0;
        String metode="";

        switch (bayar) {
            case 1:
                metode="COD";
                break;
            case 2:
                metode="Transfer Bank";
                break;
            case 3:
                metode="E-Wallet";
                break;
            case 4:
                metode="Cash";
                break;
            default:
                System.out.println("\nPilihan Tidak Ada, silahkan coba lagi!");
                break;
        }
        if (bayar==1){
            System.out.println("Pembayaran Secara COD");
        }else if (bayar==2){
            while (true) {
                try {
                    System.out.println("Harga barang : Rp"+toHar);
                    System.out.print("\nMasukkan PIN Anda : ");
                    int pinATM=input.nextInt();
                    nom=toHar;
                    kembalian=0;
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Input Salah! Harus Angka");
                    input.nextLine();
                }
            }
        }else if (bayar==3){
            while (true) {
                try {
                    System.out.println("Harga barang : Rp"+toHar);
                    System.out.print("\nMasukkan PIN Anda : ");
                    int pinE=input.nextInt();
                    nom=toHar;
                    kembalian=0;
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Input Salah! Harus Angka");
                    input.nextLine();
                }
            }
        }else if (bayar==4){
            System.out.println("Harga barang : Rp"+toHar);
            System.out.print("\nMasukkan nominal : ");
            nom=input.nextInt();
            kembalian=nom-toHar;
        }
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Pesanan             : ");
        for(String hasil:pesanan){
            System.out.println(hasil);
        }
        System.out.println("Jumlah              : "+pesanan.size());
        System.out.println("Metode Pembayaran   : "+metode);
        System.out.println("Total Bayar         : Rp"+toHar);
        System.out.println("Nominal Pembayaran  : Rp"+nom);
        System.out.println("Kembalian           : Rp"+kembalian);
        System.out.println("============================");
        input.close();
    }
}