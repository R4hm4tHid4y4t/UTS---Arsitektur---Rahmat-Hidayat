// src/main/java/com/rahmat/uts/dto/PinjamanRequest.java

package com.rahmat.uts.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;

import lombok.Data;

@Data
public class PinjamanRequest {
    
    // === INPUT PENGGUNA ===
    private String kodeTransaksi;
    private String nasabah;
    private BigDecimal jumlahPinjaman;
    private int lamaPinjaman; 
    private BigDecimal bunga;  // Bisa di-input pengguna atau dihitung otomatis
    private BigDecimal angsuranPerBulan;  // Bisa di-input pengguna atau dihitung otomatis
    private BigDecimal totalPinjaman;  // Bisa di-input pengguna atau dihitung otomatis
    
    
    // --- Konstanta untuk Proses ---
    private static final BigDecimal RATE_BUNGA = new BigDecimal("0.10"); // 10%

    // --- GETTER DENGAN OPERASI HITUNG (BEST PRACTICE: LAZY CALCULATION) ---
    // Jika field belum di-set (null), hitung berdasarkan field inti lainnya.
    // Jika sudah di-set, gunakan nilai input pengguna.

    /**
     * Getter untuk Bunga: Jika null, hitung sebagai 10% dari Jumlah Pinjaman.
     */
    public BigDecimal getBunga() {
        if (this.bunga == null) {
            if (this.jumlahPinjaman == null) {
                return BigDecimal.ZERO;
            }
            return this.jumlahPinjaman.multiply(RATE_BUNGA);
        }
        return this.bunga;
    }

    /**
     * Getter untuk Angsuran per Bulan: Jika null, hitung sebagai Bunga + (Jumlah Pinjaman / Lama Pinjaman).
     */
    public BigDecimal getAngsuranPerBulan() {
        if (this.angsuranPerBulan == null) {
            if (this.jumlahPinjaman == null || this.lamaPinjaman <= 0) {
                return BigDecimal.ZERO;
            }
            BigDecimal lamaPinjamanBd = new BigDecimal(this.lamaPinjaman);
            BigDecimal bungaHitungan = getBunga();  // Menggunakan getter bunga (yang bisa hitung jika null)
            BigDecimal pokokPerBulan = this.jumlahPinjaman.divide(lamaPinjamanBd, 2, RoundingMode.HALF_UP);
            return bungaHitungan.add(pokokPerBulan);
        }
        return this.angsuranPerBulan;
    }

    /**
     * Getter untuk Total Pinjaman: Jika null, hitung sebagai Angsuran per Bulan * Lama Pinjaman.
     */
    public BigDecimal getTotalPinjaman() {
        if (this.totalPinjaman == null) {
            if (this.lamaPinjaman <= 0) {
                return BigDecimal.ZERO;
            }
            BigDecimal lamaPinjamanBd = new BigDecimal(this.lamaPinjaman);
            BigDecimal angsuranHitungan = getAngsuranPerBulan();  // Menggunakan getter angsuran (yang bisa hitung jika null)
            return angsuranHitungan.multiply(lamaPinjamanBd);
        }
        return this.totalPinjaman;
    }

    // --- SETTER STANDAR (TIDAK DIUBAH, TETAP BEST PRACTICE) ---
    // Setter untuk field inti dan field yang bisa dihitung.
    // Jika pengguna set nilai, gunakan itu; jika tidak, getter akan hitung otomatis.
}
