package com.rahmat.uts.service;

import com.rahmat.uts.dto.PinjamanRequest;
import com.rahmat.uts.model.Pinjaman;
import java.util.List;
import java.util.Optional;

public interface PinjamanService {
    
    /**
     * Membuat data pinjaman baru dan menghitung angsurannya.
     */
    Pinjaman createPinjaman(PinjamanRequest request);

    /**
     * Mengambil semua data pinjaman.
     */
    List<Pinjaman> getAllPinjaman();

    /**
     * Mengambil data pinjaman berdasarkan ID (Kode Transaksi).
     */
    Optional<Pinjaman> getPinjamanById(String kodeTransaksi);
}