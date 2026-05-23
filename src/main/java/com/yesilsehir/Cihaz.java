package com.yesilsehir;

// Cihaz.java
// Yeşil Şehir Projesi - Atlas Üniversitesi
// Her bir akıllı cihazın bilgilerini tutan basit bir sınıf
public class Cihaz {

    // -- Cihazın temel özellikleri --
    private String cihazAdi;
    private int maliyet;              // TL cinsinden maliyet
    private int yillikEnerjiTasarrufu; // kWh cinsinden yıllık enerji tasarrufu
    private int surdurulebilirlikPuani; // 1 ile 5 arasında bir puan
    private String kategori;           // Kategori bilgisi (örneğin: "Isitma,Sogutma")

    // Boş yapıcı metod (Jackson serileştirmesi için gerekebilir)
    public Cihaz() {
    }

    // Yapıcı metod: yeni bir cihaz oluştururken tüm bilgileri veriyoruz
    public Cihaz(String cihazAdi, int maliyet, int yillikEnerjiTasarrufu, int surdurulebilirlikPuani, String kategori) {
        this.cihazAdi = cihazAdi;
        this.maliyet = maliyet;
        this.yillikEnerjiTasarrufu = yillikEnerjiTasarrufu;
        this.surdurulebilirlikPuani = surdurulebilirlikPuani;
        this.kategori = kategori;
    }

    // -- Getters ve Setters (Spring Boot'un JSON döndürürken alanları okuyabilmesi için zorunlu) --
    
    public String getCihazAdi() {
        return cihazAdi;
    }

    public void setCihazAdi(String cihazAdi) {
        this.cihazAdi = cihazAdi;
    }

    public int getMaliyet() {
        return maliyet;
    }

    public void setMaliyet(int maliyet) {
        this.maliyet = maliyet;
    }

    public int getYillikEnerjiTasarrufu() {
        return yillikEnerjiTasarrufu;
    }

    public void setYillikEnerjiTasarrufu(int yillikEnerjiTasarrufu) {
        this.yillikEnerjiTasarrufu = yillikEnerjiTasarrufu;
    }

    public int getSurdurulebilirlikPuani() {
        return surdurulebilirlikPuani;
    }

    public void setSurdurulebilirlikPuani(int surdurulebilirlikPuani) {
        this.surdurulebilirlikPuani = surdurulebilirlikPuani;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Amaç fonksiyonundaki değeri hesaplıyoruz: E_i * S_i
    // Yani enerji tasarrufu ile sürdürülebilirlik puanının çarpımı
    public int degerHesapla() {
        return yillikEnerjiTasarrufu * surdurulebilirlikPuani;
    }
}
