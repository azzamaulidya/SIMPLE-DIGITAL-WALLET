import java.util.Scanner;

class DompetSederhana {

    private String pemilik;
    private int saldo;

    public DompetSederhana(String nama, int saldoAwal){

        pemilik = nama;

        if(saldoAwal < 0){
            saldo = 0;
        }
        else{
            saldo = saldoAwal;
        }
    }

    public String getPemilik(){
        return pemilik;
    }

    public int getSaldo(){
        return saldo;
    }

    public void lihatInfo(){
        System.out.println("Pemilik : " + pemilik);
        System.out.println("Saldo   : IDR " + saldo);
    }

    public boolean tambahSaldo(int jumlah){

        if(jumlah > 0){
            saldo += jumlah;
            return true;
        }

        return false;
    }

    public boolean tarikSaldo(int jumlah){

        if(jumlah > 0 && jumlah <= saldo){
            saldo -= jumlah;
            return true;
        }

        return false;
    }

    public boolean transfer(DompetSederhana tujuan, int jumlah){

        if(tujuan == null){
            return false;
        }

        if(jumlah <= 0){
            return false;
        }

        if(jumlah > saldo){
            return false;
        }

        saldo -= jumlah;
        tujuan.saldo += jumlah;

        return true;
    }

}

public class eWalletTest {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        DompetSederhana dompetA = new DompetSederhana("Azza",50000);
        DompetSederhana dompetB = new DompetSederhana("Hendra",30000);

        int pilihan;

        do{

            System.out.println("\n=== SELAMAT DATANG DI E-WALLET ===");
            System.out.println("1. Lihat saldo");
            System.out.println("2. Tambah saldo");
            System.out.println("3. Tarik saldo");
            System.out.println("4. Transfer");
            System.out.println("5. Keluar");

            System.out.print("\nPilih menu : ");
            pilihan = input.nextInt();

            if(pilihan == 1){

                dompetA.lihatInfo();

            }

            else if(pilihan == 2){

                System.out.print("Masukkan jumlah deposit : ");
                int jumlah = input.nextInt();

                if(dompetA.tambahSaldo(jumlah)){
                    System.out.println("Deposit berhasil");
                    System.out.println("Total Saldo Sekarang : " + dompetA.getSaldo());
                    
                }
                else{
                    System.out.println("Deposit gagal");
                }

            }

            else if(pilihan == 3){

                System.out.print("Masukkan jumlah penarikan : ");
                int jumlah = input.nextInt();

                if(dompetA.tarikSaldo(jumlah)){
                    System.out.println("Penarikan berhasil");
                    System.out.println("Total Saldo Sekarang : " + dompetA.getSaldo());
                    
                }
                else{
                    System.out.println("Saldo tidak cukup");
                }

            }

            else if(pilihan == 4){

                System.out.print("\nMasukkan jumlah transfer : ");
                int jumlah = input.nextInt();

                if(dompetA.transfer(dompetB,jumlah)){
                    System.out.println("Transfer berhasil");                    
                    System.out.println("Total Saldo Terbaru : " + dompetA.getSaldo());                    

                }
                else{
                    System.out.println("Transfer gagal");
                }

            }

        }while(pilihan != 5);

        System.out.println("\nTerima Kasih");

    }

}