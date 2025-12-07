package com.personel.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Personel Kayıt Sistemi için ana (Base) sınıf.
 * Bu sınıf, tüm personel türlerinin temel özelliklerini tanımlar.
 * ZORUNLU KURAL: Kalıtım (Inheritance) için temel teşkil eder.
 */
public abstract class Personel {
    private String id;
    private String ad;
    private String soyad;
    private LocalDate iseGirisTarihi;
    private double saatlikUcret;

    // Tarih formatlayıcı
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    // Yapıcı Metot (Constructor)
    public Personel(String id, String ad, String soyad, String tarih, double saatlikUcret) {
        this.id = id;
        this.ad = ad;
        this.soyad = soyad;
        this.iseGirisTarihi = LocalDate.parse(tarih, DATE_FORMATTER);
        this.saatlikUcret = saatlikUcret;
    }

    // ZORUNLU KURAL: Polimorfizm için soyut metot
    public abstract double maasHesapla(int calismaSaati);

    // ZORUNLU KURAL: Polimorfizm için geçersiz kılınacak metot
    @Override
    public String toString() {
        return "ID: " + id + ", Adı: " + ad + " " + soyad + ", Giriş: " + iseGirisTarihi.format(DATE_FORMATTER);
    }

    // Getter Metotları
    public String getId() {
        return id;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public LocalDate getIseGirisTarihi() {
        return iseGirisTarihi;
    }

    public double getSaatlikUcret() {
        return saatlikUcret;
    }
}