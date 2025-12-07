package com.personel.model;

/**
 * Calisan sınıfı, Personel sınıfından kalıtım alır.
 * ZORUNLU KURAL: Kalıtım (Inheritance) kuralını uygular.
 */
public class Calisan extends Personel {
    private int ekMesaiSaati;

    public Calisan(String id, String ad, String soyad, String tarih, double saatlikUcret, int ekMesaiSaati) {
        // Ana sınıfın yapıcı metodunu çağırır
        super(id, ad, soyad, tarih, saatlikUcret);
        this.ekMesaiSaati = ekMesaiSaati;
    }

    // ZORUNLU KURAL: Polymorphism (Çok Biçimlilik) için maasHesapla metodu geçersiz kılınır.
    @Override
    public double maasHesapla(int calismaSaati) {
        // Çalışanın temel maaşı + ek mesai ücreti (ek mesai 1.5 katı ücretle hesaplanır)
        double temelMaas = getSaatlikUcret() * calismaSaati;
        double mesaiUcreti = ekMesaiSaati * (getSaatlikUcret() * 1.5);
        return temelMaas + mesaiUcreti;
    }

    // Ekstra Çalışan Bilgisini döndürür
    @Override
    public String toString() {
        return super.toString() + ", Pozisyon: Çalışan, Ek Mesai: " + ekMesaiSaati + " saat";
    }

    // Getter Metotları
    public int getEkMesaiSaati() {
        return ekMesaiSaati;
    }
}