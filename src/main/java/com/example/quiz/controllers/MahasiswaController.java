package com.example.quiz.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.quiz.models.Mahasiswa;
import com.example.quiz.services.MahasiswaService;


@RestController
@RequestMapping("mahasiswa")
public class MahasiswaController {
  private final MahasiswaService mahasiswaService;

  public MahasiswaController(MahasiswaService mahasiswaService) {
    this.mahasiswaService = mahasiswaService;
  }
  // 1. tampilkan semua data mahasiswa
   @GetMapping
  public ResponseEntity<List<Mahasiswa>> getAll() {
    return ResponseEntity.ok(mahasiswaService.getAll());
  }

  // 2. tampilkan data mahasiswa berdasarkan nim
  @GetMapping("/{nim}")
  public ResponseEntity<Mahasiswa> getByNim(@PathVariable String nim) {
    return ResponseEntity.ok(mahasiswaService.getByNim(nim));
  }

  // 3. tambahkan data mahasiswa
  @PostMapping
  public ResponseEntity<Mahasiswa> add(@RequestBody Mahasiswa mahasiswa) {
    return ResponseEntity.ok(mahasiswaService.add(mahasiswa));
  }

  // 4. update data mahasiswa
   @PutMapping("/{nim}")
  public ResponseEntity<Mahasiswa> update(
      @PathVariable String nim,
      @RequestBody Mahasiswa mahasiswa) {
    return ResponseEntity.ok(mahasiswaService.update(nim, mahasiswa));
  }

  // 5. hapus data mahasiswa
   @DeleteMapping("/{nim}")
  public ResponseEntity<String> delete(@PathVariable String nim) {
    mahasiswaService.delete(nim);
    return ResponseEntity.ok("Data berhasil dihapus");
  }
}

