package Encapsulation;

class baju {
    private String tipe;
    private String warna;
    private int harga;
    private String size;
    
    public baju(){
    }
    public String getTipe(){
        return tipe;
    }
    public String getWarna(){
        return warna;
    }
    public int getHarga(){
        return this.harga;
    }
    public String getSize(){
        return this.size;
    }
    public void setTipe(String tipe){
        this.tipe=tipe;
    }
    public void setWarna(String warna){
        this.warna=warna;
    }
    public void setHarga(int harga){
        this.harga=harga;
    }
    public void setSize(String size){
        this.size=size;
    }
    public void modelkerah(){
        System.out.println("Model Kerah Yang di Pilih: ");
    }
}
class polo extends baju{
    private String kerah;

    public String getPolo(){
        return this.kerah;
    }
    public void setPolo(String kerah){
        this.kerah=kerah;
    }

    @Override
    public void modelkerah(){
        System.out.println("\nDengan model kerah Polo");
    }
}

class oneck extends baju{
    private String oneck;

    public String getOneck(){
        return this.oneck;
    }
    public void setOneck(String oneck){
        this.oneck=oneck;
    }
    @Override
    public void modelkerah(){
        System.out.println("\nDengan model kerah O Neck");
    }
}
class menu{
    void mnTipe(){
        System.out.println("\n===Tipe Baju===");
        System.out.println("1. Baju Lengan Pendek - Rp20.000");
        System.out.println("2. Baju Lengan Panjang - Rp25.000");
    }
    void mnWarna(){
        System.out.println("\n===Menu Warna===");
        System.out.println("1. Hitam");
        System.out.println("2. Putih");
        System.out.println("3. Abu-Abu");
    }    
    void mnPembayaran(){
        System.out.println("\n===Bayar Pembayaran===");
        System.out.println("1. COD");
        System.out.println("2. Transfer Bank");
        System.out.println("3. E-Wallet");
        System.out.println("4. Cash");
    }
    void mnSize(){
        System.out.println("\n===Ukuran Kaos===");
        System.out.println("1. S (43 cm x 63 cm)");
        System.out.println("2. M (52 cm x 70 cm)");
        System.out.println("3. L (55 cm x 73 cm)");
        System.out.println("4. XL (57 cm x 75 cm)");
    }
    void mnKerah(){
        System.out.println("\n===Model Kerah===");
        System.out.println("1. Polo");
        System.out.println("2. O-Neck");
    }
}