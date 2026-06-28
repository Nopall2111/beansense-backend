package com.beansense.sensorberat.repository;

import com.beansense.sensorberat.entity.SensorBeratData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SensorBeratDataRepository extends JpaRepository<SensorBeratData, Long> {

    SensorBeratData findTopByOrderByIdDesc();

    List<SensorBeratData> findTop20ByOrderByTimestampDesc();

    // Ambil berat terbaru per wadah
    Optional<SensorBeratData> findTopByWadahOrderByIdDesc(String wadah);

    // Hitung entri per wadah (MATANG / MENTAH)
    long countByWadah(String wadah);

    @Query("SELECT AVG(s.berat) FROM SensorBeratData s")
    Double avgBerat();

    @Query("SELECT MAX(s.berat) FROM SensorBeratData s")
    Double maxBerat();

    // FIX: JPQL tidak mendukung LIMIT — gunakan Spring Data method name query
    // yang menghasilkan satu row teratas berdasarkan wadah, urut id DESC
    Optional<SensorBeratData> findFirstByWadahOrderByIdDesc(String wadah);
}
