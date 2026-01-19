package Encapsulation;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class pesananDB {

    public static void simpanPesanan(
            int idTransaksi,
            String tipe,
            String warna,
            String ukuran,
            String kerah,
            int harga
    ) {
        try {
            Connection conn = koneksiDB.getConnection();

            String sql = "INSERT INTO pesanan " +
                         "(id_transaksi, tipe, warna, ukuran, kerah, harga) " +
                         "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTransaksi);
            ps.setString(2, tipe);
            ps.setString(3, warna);
            ps.setString(4, ukuran);
            ps.setString(5, kerah);
            ps.setInt(6, harga);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
