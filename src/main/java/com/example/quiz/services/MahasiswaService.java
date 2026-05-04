package com.example.quiz.services;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.quiz.models.Mahasiswa;

@Service
public class MahasiswaService {

  private final Map<String, Mahasiswa> mahasiswaMap = new HashMap<>();

  public MahasiswaService() {
    Mahasiswa m1 = new Mahasiswa("23110377", "Angga Pratama");
    Mahasiswa m2 = new Mahasiswa("23110008", "Fillah Abdul");

    mahasiswaMap.put(m1.getNim(), m1);
    mahasiswaMap.put(m2.getNim(), m2);
  }

  // GET ALL
  public List<Mahasiswa> getAll() {
    return new ArrayList<>(mahasiswaMap.values());
  }

  // GET BY NIM
  public Mahasiswa getByNim(String nim) {
    Mahasiswa mhs = mahasiswaMap.get(nim);
    if (mhs == null) {
      throw new RuntimeException("Mahasiswa dengan NIM " + nim + " tidak ditemukan");
    }
    return mhs;
  }

  // ADD
  public Mahasiswa add(Mahasiswa mahasiswa) {
    if (mahasiswa.getNim() == null || mahasiswa.getNim().isEmpty()) {
      throw new RuntimeException("NIM tidak boleh kosong");
    }

    if (mahasiswaMap.containsKey(mahasiswa.getNim())) {
      throw new RuntimeException("NIM sudah terdaftar");
    }

    mahasiswaMap.put(mahasiswa.getNim(), mahasiswa);
    return mahasiswa;
  }

  // UPDATE
  public Mahasiswa update(String nim, Mahasiswa mahasiswa) {
    if (!mahasiswaMap.containsKey(nim)) {
      throw new RuntimeException("Data tidak ditemukan");
    }

    mahasiswa.setNim(nim); // sinkronkan URL dengan body
    mahasiswaMap.put(nim, mahasiswa);
    return mahasiswa;
  }

  // DELETE
  public void delete(String nim) {
    if (!mahasiswaMap.containsKey(nim)) {
      throw new RuntimeException("Data tidak ditemukan");
    }
    mahasiswaMap.remove(nim);
  }
}