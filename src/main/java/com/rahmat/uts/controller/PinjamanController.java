package com.rahmat.uts.controller;

import com.rahmat.uts.dto.PinjamanRequest;
import com.rahmat.uts.model.Pinjaman;
import com.rahmat.uts.service.PinjamanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pinjaman") // Base URL untuk semua endpoint di kelas ini
@RequiredArgsConstructor
public class PinjamanController {

    private final PinjamanService pinjamanService;

    /**
     * Endpoint untuk MEMBUAT pinjaman baru.
     * URL: POST http://localhost:8080/api/pinjaman
     */
    @PostMapping
    public ResponseEntity<Pinjaman> create(@RequestBody PinjamanRequest request) {
        try {
            Pinjaman pinjamanBaru = pinjamanService.createPinjaman(request);
            return new ResponseEntity<>(pinjamanBaru, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // Menangani error jika input tidak valid (misal: lama pinjaman 0)
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Endpoint untuk MELIHAT SEMUA pinjaman.
     * URL: GET http://localhost:8080/api/pinjaman
     */
    @GetMapping
    public List<Pinjaman> getAll() {
        return pinjamanService.getAllPinjaman();
    }

    /**
     * Endpoint untuk MELIHAT SATU pinjaman berdasarkan ID.
     * URL: GET http://localhost:8080/api/pinjaman/TRX-001
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pinjaman> getById(@PathVariable("id") String kodeTransaksi) {
        return pinjamanService.getPinjamanById(kodeTransaksi)
                .map(ResponseEntity::ok) // Jika ketemu, kirim status 200 OK
                .orElse(ResponseEntity.notFound().build()); // Jika tidak, kirim 404 Not Found
    }
}