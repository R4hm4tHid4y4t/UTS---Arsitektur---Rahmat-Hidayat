package com.rahmat.uts.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rahmat.uts.model.Pinjaman;

@Repository
public interface PinjamanRepository extends JpaRepository<Pinjaman, String> {
    // <Tipe Entity, Tipe Primary Key>
    // Tidak perlu menulis kode apa pun di sini
}