package Encapsulation;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class appbajuGUI extends JFrame {

    JComboBox<String> cbTipe, cbWarna, cbSize, cbKerah, cbBayar;
    JTextArea areaPesanan;
    JLabel lblTotal;
    JButton btnTambah, btnBayar, btnReset;
    JPanel panelForm;
    JTextField Nama;

    int totalHarga = 0;
    ArrayList<Pesanan> pesanan = new ArrayList<>();

    public class Pesanan {
        String tipe;
        String warna;
        String ukuran;
        String kerah;
        int harga;
        
        public Pesanan(String tipe, String warna, String ukuran, String kerah, int harga){
            this.tipe=tipe;
            this.warna=warna;
            this.ukuran=ukuran;
            this.kerah=kerah;
            this.harga=harga;
        }
    }

    public appbajuGUI() {

        int jawab = JOptionPane.showConfirmDialog(
            null,
            "Selamat datang\nApakah Anda ingin berbelanja?",
            "Selamat Datang",
            JOptionPane.YES_NO_OPTION
         );

        if (jawab != JOptionPane.YES_OPTION) {
            System.exit(0);
        }

        setTitle("Aplikasi Pemesanan Kaos");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(0x2c365a));

        panelForm = new JPanel(new GridLayout(6, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Data Pesanan"));
        panelForm.setBackground(new Color(0xA6BED1));

        panelForm.add(new JLabel("Nama Pembeli"));
        Nama=new JTextField("");
        panelForm.add(Nama);

        cbTipe = new JComboBox<>(new String[]{"Lengan Pendek","Lengan Panjang"});
        cbWarna = new JComboBox<>(new String[]{"Hitam", "Putih", "Abu-Abu"});
        cbSize = new JComboBox<>(new String[]{"S", "M", "L", "XL"});
        cbKerah = new JComboBox<>(new String[]{"Polo", "O-Neck"});
        cbBayar = new JComboBox<>(new String[]{"COD", "Transfer Bank", "E-Wallet", "Cash"});

        panelForm.add(new JLabel("Tipe Kaos"));
        panelForm.add(cbTipe);
        panelForm.add(new JLabel("Warna"));
        panelForm.add(cbWarna);
        panelForm.add(new JLabel("Ukuran"));
        panelForm.add(cbSize);
        panelForm.add(new JLabel("Model Kerah"));
        panelForm.add(cbKerah);
        panelForm.add(new JLabel("Metode Bayar"));
        panelForm.add(cbBayar);

        areaPesanan = new JTextArea();
        areaPesanan.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaPesanan);
        scroll.setBorder(BorderFactory.createTitledBorder("Daftar Pesanan"));

        JPanel panelBawah = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        lblTotal = new JLabel("Total : Rp0");

        btnTambah = new JButton("Tambah Pesanan");
        btnBayar = new JButton("Bayar");
        btnReset = new JButton("Reset");

        panelBawah.add(lblTotal);
        panelBawah.add(btnTambah);
        panelBawah.add(btnBayar);
        panelBawah.add(btnReset);

        add(panelForm, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(panelBawah, BorderLayout.SOUTH);

        btnTambah.addActionListener(e -> tambahPesanan());
        btnTambah.setBackground(Color.GREEN);
        btnTambah.setForeground(Color.BLACK);

        btnBayar.addActionListener(e -> prosesBayar());
        btnBayar.setBackground(Color.BLUE);
        btnBayar.setForeground(Color.WHITE);

        btnReset.addActionListener(e -> reset());
        btnReset.setBackground(Color.RED);
        btnReset.setForeground(Color.WHITE);
    }

    void tambahPesanan() {
        String tipe = cbTipe.getSelectedItem().toString();
        String warna = cbWarna.getSelectedItem().toString();
        String ukuran = cbSize.getSelectedItem().toString();
        String kerah = cbKerah.getSelectedItem().toString();

        int harga = tipe.contains("Pendek") ? 20000 : 25000;
        totalHarga += harga;

        Pesanan p = new Pesanan(tipe, warna, ukuran, kerah, harga);
        pesanan.add(p);

        areaPesanan.append(
            pesanan.size()+". "+
            tipe+" ("+warna+") ("+ukuran+") ("+kerah+") - Rp"+harga+"\n"
        );
        lblTotal.setText("Total : Rp" + totalHarga);
    }

    void prosesBayar() {
        if (pesanan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Belum ada pesanan!");
            return;
        }
        String nama = Nama.getText();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama pembeli wajib diisi!");
            return;
        }
        String metode = cbBayar.getSelectedItem().toString();
        String inputNominal = JOptionPane.showInputDialog(this, "Masukkan Nominal Pembayaran");
        if(inputNominal==null)
            return;
        int nominal=0;
        try{
            nominal=Integer.parseInt(inputNominal);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Nominal Harus Berupa Angka!");
            return;
        }
        if (nominal < totalHarga) {
            JOptionPane.showMessageDialog(this, "Nominal kurang!");
            return;
        }
        int kembalian = nominal - totalHarga;

        LocalDateTime w=LocalDateTime.now();
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String catatwaktu=w.format(formatter);
        StringBuilder struk = new StringBuilder();

        struk.append("========= STRUK PEMBELIAN =========\n");
        struk.append("Tanggal : ").append(catatwaktu).append("\n");
        struk.append("Nama    : ").append(nama).append("\n");
        struk.append("===================================\n");

        int no = 1;
        for (Pesanan p : pesanan) {
            struk.append(no++).append(". ")
                .append(p.tipe).append(" | ")
                .append(p.kerah).append(" | ")
                .append(p.warna).append(" | ")
                .append(p.ukuran)
                .append("  Rp").append(p.harga)
                .append("\n");
        }

        struk.append("===================================\n");
        struk.append("TOTAL      : Rp ").append(totalHarga).append("\n");
        struk.append("BAYAR      : Rp ").append(nominal).append("\n");
        struk.append("KEMBALIAN  : Rp ").append(kembalian).append("\n");
        struk.append("METODE     : ").append(metode).append("\n");
        struk.append("==================================\n");
        struk.append("                         Terima kasih\n");

        int idTransaksi = transaksiDB.simpanTransaksi(
                nama,
                pesanan.size(),
                totalHarga,
                nominal,
                kembalian,
                metode
        );
        for (Pesanan p : pesanan) {
            pesananDB.simpanPesanan(
                    idTransaksi,
                    p.tipe,
                    p.warna,
                    p.ukuran,
                    p.kerah,
                    p.harga
            );
        }
        JOptionPane.showMessageDialog(
            this,
            struk.toString(),
            "Struk Pembayaran",
            JOptionPane.INFORMATION_MESSAGE
        );
        reset();
    }

    void reset() {
        pesanan.clear();
        totalHarga = 0;
        areaPesanan.setText("");
        lblTotal.setText("Total : Rp0");
    }

    public static void main(String[] args) {
        new appbajuGUI().setVisible(true);
    }
}
