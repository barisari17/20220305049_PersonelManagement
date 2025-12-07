package com.personel;

import com.personel.data.VeriDeposu;
import com.personel.model.Calisan;
import com.personel.model.Personel;
import com.personel.model.Yonetici;

import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PERSONEL YÖNETİM SİSTEMİ BAŞLATILIYOR ===\n");

        // 1. Veri Deposu Oluşturma (Generic Kullanımı)
        VeriDeposu<Personel> personelDeposu = new VeriDeposu<>();

        // 2. Örnek Veri Oluşturma (Polymorphism Kullanımı)
        Personel yonetici1 = new Yonetici("Y001", "Ahmet", "Yılmaz", "01.01.2020", 500, 0.20);
        Personel calisan1 = new Calisan("C001", "Mehmet", "Demir", "15.05.2021", 200, 10);
        Personel calisan2 = new Calisan("C002", "Ayşe", "Kara", "10.09.2022", 220, 5);

        // 3. Verileri Depoya Kaydetme (Interface Kullanımı)
        System.out.println("--- Kayıt İşlemleri ---");
        personelDeposu.kaydet(yonetici1);
        personelDeposu.kaydet(calisan1);
        personelDeposu.kaydet(calisan2);

        // 4. Tüm Listeyi Yazdırma
        System.out.println("\n--- Tüm Personel Listesi ---");
        List<Personel> tumPersonel = personelDeposu.listele();

        for (Personel p : tumPersonel) {
            System.out.println(p.toString());
            // Maaş Hesaplama (Polymorphism Testi)
            System.out.println(" -> Bu ayki maaş: " + p.maasHesapla(160) + " TL");
        }

        // 5. ZORUNLU KURAL: Lambda Fonksiyonları ile Filtreleme
        System.out.println("\n--- Lambda ile Filtreleme (Sadece Çalışanlar) ---");

        List<Personel> sadeceCalisanlar = tumPersonel.stream()
                .filter(p -> p instanceof Calisan)
                .collect(Collectors.toList());

        sadeceCalisanlar.forEach(p -> System.out.println(p.getAd() + " " + p.getSoyad()));

        // --- 6. YENİ EKLENEN KISIM (SET KULLANIMI) ---
        System.out.println("\n--- Sistem İstatistiği (Set Kullanımı) ---");

        Set<String> pozisyonlar = new HashSet<>();
        tumPersonel.forEach(p -> pozisyonlar.add(p.getClass().getSimpleName()));

        System.out.println("Mevcut Pozisyon Türleri: " + pozisyonlar);

        System.out.println("\n=== SİSTEM KAPATILIYOR ===");
    }
}