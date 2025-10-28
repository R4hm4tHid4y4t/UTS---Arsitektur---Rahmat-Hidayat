// src/main/java/com/rahmat/uts/service/PinjamanServiceImpl.java

package com.rahmat.uts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.rahmat.uts.dto.PinjamanRequest;
import com.rahmat.uts.model.Pinjaman;
import com.rahmat.uts.repository.PinjamanRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PinjamanServiceImpl implements PinjamanService {

    private final PinjamanRepository pinjamanRepository;

    @Override
    public Pinjaman createPinjaman(PinjamanRequest request) {
        
        // 1. Buat objek Entity baru
        Pinjaman pinjaman = new Pinjaman();

        // 2. Salin SEMUA 7 field dari DTO (Input) ke Entity (Database)
        pinjaman.setKodeTransaksi(request.getKodeTransaksi());
        pinjaman.setNasabah(request.getNasabah());
        pinjaman.setJumlahPinjaman(request.getJumlahPinjaman());
        pinjaman.setLamaPinjaman(request.getLamaPinjaman());
        
        // Data ini diambil langsung dari input, BUKAN dihitung
        pinjaman.setBunga(request.getBunga()); 
        pinjaman.setAngsuranPerBulan(request.getAngsuranPerBulan()); 
        pinjaman.setTotalPinjaman(request.getTotalPinjaman()); 

        // 3. Simpan ke database
        return pinjamanRepository.save(pinjaman);
    }

    // ... sisa method (getAllPinjaman, getPinjamanById) tidak berubah ...
    
    @Override
    public List<Pinjaman> getAllPinjaman() {
        return pinjamanRepository.findAll();
    }

    @Override
    public Optional<Pinjaman> getPinjamanById(String kodeTransaksi) {
        return pinjamanRepository.findById(kodeTransaksi);
    }
}