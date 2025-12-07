package com.personel.data;

import java.util.List;

// ZORUNLU KURAL: Interface (Arayuz) ve Generic (Jenerik) Yapı <T>
public interface IDepo<T> {
    // Kayıt ekleme metodu
    void kaydet(T veri);

    // Tüm kayıtları listeleme metodu
    List<T> listele();

    // Kayıt silme metodu
    void sil(T veri);
}