package com.personel.data;

import java.util.ArrayList;
import java.util.List;

// ZORUNLU KURAL: Generic Class (Jenerik Sinif) ve Generic Collections (List kullanımı)
public class VeriDeposu<T> implements IDepo<T> {

    // Verileri hafizada tutmak icin Jenerik List kullaniyoruz
    private List<T> veriListesi = new ArrayList<>();

    @Override
    public void kaydet(T veri) {
        veriListesi.add(veri);
        System.out.println("Kayıt Eklendi: " + veri.toString());
    }

    @Override
    public List<T> listele() {
        return new ArrayList<>(veriListesi);
    }

    @Override
    public void sil(T veri) {
        if (veriListesi.contains(veri)) {
            veriListesi.remove(veri);
            System.out.println("Kayıt Silindi.");
        } else {
            System.out.println("Silinecek kayıt bulunamadı.");
        }
    }
}