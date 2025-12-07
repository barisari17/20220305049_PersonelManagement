package com.personel.model;

// Yonetici sinifi, Personel sinifindan kalitim alir.
public class Yonetici extends Personel {
    private double primOrani; // Ornegin 0.10 (%10)

    public Yonetici(String id, String ad, String soyad, String tarih, double saatlikUcret, double primOrani) {
        super(id, ad, soyad, tarih, saatlikUcret);
        this.primOrani = primOrani;
    }

    // Polimorfizm: Maas hesaplama metodunu gecersiz kilma
    @Override
    public double maasHesapla(int calismaSaati) {
        double temelMaas = getSaatlikUcret() * calismaSaati;
        double prim = temelMaas * primOrani;
        return temelMaas + prim;
    }

    @Override
    public String toString() {
        return super.toString() + ", Pozisyon: Yonetici, Prim: %" + (primOrani * 100);
    }
}