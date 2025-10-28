// src/main/java/com/rahmat/uts/model/Pinjaman.java

package com.rahmat.uts.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data; 
import lombok.NoArgsConstructor; 

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity 
public class Pinjaman {

    // --- INI DIA 7 FIELD ANDA ---
    
    @Id
    private String kodeTransaksi;   // <-- Field 1
    private String nasabah;           // <-- Field 2
    private BigDecimal jumlahPinjaman;  // <-- Field 3
    private int lamaPinjaman;         // <-- Field 4

    // Hasil Perhitungan
    private BigDecimal bunga;           // <-- Field 5
    private BigDecimal angsuranPerBulan; // <-- Field 6
    private BigDecimal totalPinjaman;   // <-- Field 7
}