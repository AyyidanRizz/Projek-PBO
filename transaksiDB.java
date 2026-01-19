package Encapsulation;

import java.sql.*;

public class transaksiDB {

    public static int simpanTransaksi(
            String nama,
            int jumlah,
            int total,
            int nominal,
            int kembalian,
            String metode
    ) {
        int idTransaksi = 0;

        try {
            Connection conn = koneksiDB.getConnection();

            String sql = "INSERT INTO transaksi " +
                         "(nama_pembeli, jumlah_pesanan, total, nominal, kembalian, metode_bayar) " +
                         "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, nama);
            ps.setInt(2, jumlah);
            ps.setInt(3, total);
            ps.setInt(4, nominal);
            ps.setInt(5, kembalian);
            ps.setString(6, metode);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                idTransaksi = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return idTransaksi;
    }
}
