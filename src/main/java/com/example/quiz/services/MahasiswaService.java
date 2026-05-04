package com.example.quiz.services;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.quiz.models.Mahasiswa;

@Service
public class MahasiswaService {

  private final Map<String, Mahasiswa> mahasiswaMap = new HashMap<>();

  public MahasiswaService() {
    // Contoh data awal
    Mahasiswa mahasiswa1 = new Mahasiswa("23110377", "Angga Pratama");
    Mahasiswa mahasiswa2 = new Mahasiswa("23110031", "Fillah abdul");

    mahasiswaMap.put(mahasiswa1.getNim(), mahasiswa1);
    mahasiswaMap.put(mahasiswa2.getNim(), mahasiswa2);
  }

  // 1. tampilkan semua
  public List<Mahasiswa> getAll() {
    return new ArrayList<>(mahasiswaMap.values());
  }

  // 2. tampilkan berdasarkan nim
  public Mahasiswa getByNim(String nim) {
    return mahasiswaMap.get(nim);
  }

  // 3. tambah data
  public Mahasiswa add(Mahasiswa mahasiswa) {
    mahasiswaMap.put(mahasiswa.getNim(), mahasiswa);
    return mahasiswa;
  }

  // 4. update data
  public Mahasiswa update(String nim, Mahasiswa mahasiswa) {
    if (mahasiswaMap.containsKey(nim)) {
      mahasiswaMap.put(nim, mahasiswa);
      return mahasiswa;
    }
    return null;
  }

  // 5. hapus data
  public void delete(String nim) {
    mahasiswaMap.remove(nim);
  }
}
