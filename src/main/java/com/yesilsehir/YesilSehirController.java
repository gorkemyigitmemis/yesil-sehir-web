package com.yesilsehir;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

// YesilSehirController.java
// Algoritma hesaplamalarını yapan ve web isteklerini karşılayan REST Denetleyicisi
@RestController
@CrossOrigin(origins = "*") // CORS isteklerine izin veriyoruz
public class YesilSehirController {

    // Elektriğin güncel kWh fiyatı (TL) - sabit değişken
    private static final double ELEKTRIK_KWH_FIYATI = 2.5;

    // 45 adet gerçekçi cihaz verisinden oluşan veri kümemiz
    private final Cihaz[] tumCihazlar = new Cihaz[] {
        // -- Aydınlatma Sistemleri (6 adet) --
        new Cihaz("LED Panel Aydinlatma",            1500,  320, 4, "Aydinlatma"),
        new Cihaz("Hareket Sensorlu Koridor Lambasi", 800,  180, 3, "Aydinlatma"),
        new Cihaz("Gunes Enerjili Bahce Lambasi",    1200,  250, 5, "Aydinlatma"),
        new Cihaz("Akilli Dimmer Aydinlatma",        2000,  400, 4, "Aydinlatma"),
        new Cihaz("Fotoselli Sokak Lambasi",         3500,  600, 5, "Aydinlatma"),
        new Cihaz("LED Serit Aydinlatma",             600,  100, 3, "Aydinlatma"),

        // -- Isıtma Sistemleri (6 adet) --
        new Cihaz("Yerden Isitma Sistemi",           8000, 1200, 5, "Isitma"),
        new Cihaz("Akilli Termostat",                2500,  500, 4, "Isitma"),
        new Cihaz("Isi Pompasi",                    12000, 1800, 5, "Isitma"),
        new Cihaz("Gunes Enerjili Su Isitici",       5000,  900, 5, "Isitma"),
        new Cihaz("Elektrikli Kombi",                7000, 1000, 4, "Isitma"),
        new Cihaz("Infrared Isitici Panel",          1800,  350, 3, "Isitma"),

        // -- Soğutma Sistemleri (6 adet) --
        new Cihaz("Inverter Klima",                  6000,  800, 4, "Sogutma"),
        new Cihaz("Evaporatif Sogutucu",             3500,  550, 4, "Sogutma"),
        new Cihaz("Akilli Fan Sistemi",              1000,  200, 3, "Sogutma"),
        new Cihaz("VRF Klima Sistemi",              15000, 2000, 5, "Sogutma"),
        new Cihaz("Tavan Vantilatoru",                700,  120, 2, "Sogutma"),
        new Cihaz("Serbest Sogutma Unitesi",         9000, 1400, 5, "Sogutma"),

        // -- Yenilenebilir Enerji Sistemleri (6 adet) --
        new Cihaz("Cati Tipi Gunes Paneli 3kW",     18000, 4200, 5, "YenilenebilirEnerji"),
        new Cihaz("Balkon Tipi Mini Gunes Paneli",    4500,  800, 4, "YenilenebilirEnerji"),
        new Cihaz("Dikey Eksenli Ruzgar Turbini",   12000, 2200, 5, "YenilenebilirEnerji"),
        new Cihaz("Cati Ruzgar Turbini 1kW",         8500, 1500, 4, "YenilenebilirEnerji"),
        new Cihaz("Hibrit Gunes-Ruzgar Sistemi",    25000, 5500, 5, "YenilenebilirEnerji"),
        new Cihaz("Tasinabilir Gunes Enerji Kiti",   2000,  350, 3, "YenilenebilirEnerji"),

        // -- Akıllı Bina / Ev Cihazları (6 adet) --
        new Cihaz("Varlik Sensorlu Akilli Priz",      600,  180, 4, "AkilliCihaz"),
        new Cihaz("Mesai Ogrenimli Akilli Termostat", 3500,  650, 5, "AkilliCihaz"),
        new Cihaz("Merkezi Guc Yonetim Rolesi",      4500,  750, 4, "AkilliCihaz"),
        new Cihaz("Akilli Enerji Izleme Paneli",     2800,  400, 4, "AkilliCihaz"),
        new Cihaz("Otomatik Panjur/Jaluzi Sistemi",  3200,  500, 3, "AkilliCihaz"),
        new Cihaz("Akilli Aydinlatma Kontrol Unitesi",1500,  280, 4, "AkilliCihaz"),

        // -- Hibrit Cihazlar (15 adet) --
        new Cihaz("Akilli Isi Pompasi (Isitma+Sogutma)",   14000, 2500, 5, "Isitma,Sogutma"),
        new Cihaz("VRF Iklimlendirme Sistemi",             20000, 3200, 5, "Isitma,Sogutma"),
        new Cihaz("Hibrit Isitma-Sogutma Unitesi",         10000, 1600, 4, "Isitma,Sogutma"),
        new Cihaz("Solar Destekli Isitma Paneli",     6000, 1100, 5, "YenilenebilirEnerji,Isitma"),
        new Cihaz("Gunes Enerjili Split Klima",       9500, 1300, 4, "YenilenebilirEnerji,Sogutma"),
        new Cihaz("IoT Tabanli Akilli Aydinlatma",    2200,  380, 4, "AkilliCihaz,Aydinlatma"),
        new Cihaz("Akilli Solar Sarj Istasyonu",     15000, 2800, 5, "YenilenebilirEnerji,AkilliCihaz"),
        new Cihaz("Akilli Ruzgar Turbini Yoneticisi", 8000, 1500, 4, "YenilenebilirEnerji,AkilliCihaz"),
        new Cihaz("Solar Sokak Aydinlatma Diregi",    5500,  950, 5, "YenilenebilirEnerji,Aydinlatma"),
        new Cihaz("Fotovoltaik Cephe Aydinlatmasi",  13000, 2400, 5, "YenilenebilirEnerji,Aydinlatma"),
        new Cihaz("IoT Geri Kazanimli Isi Degistirici", 11000, 2100, 5, "Isitma,AkilliCihaz"),
        new Cihaz("Akilli Havalandirma ve Nem Alici",  7500, 1300, 4, "Sogutma,AkilliCihaz"),
        new Cihaz("Isi Geri Kazanimli Havalandirma",   12500, 2300, 5, "Isitma,Sogutma,AkilliCihaz"),
        new Cihaz("Jeotermal Destekli Isi Pompasi",   25000, 4500, 5, "YenilenebilirEnerji,Isitma,Sogutma"),
        new Cihaz("Akilli Yonetimli Solar Aydinlatma", 4000,  750, 5, "YenilenebilirEnerji,Aydinlatma,AkilliCihaz")
    };

    // Sitenin uyku moduna geçmesini engellemek için ping endpoint'i
    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }

    // Optimizasyonu gerçekleştiren endpoint
    @PostMapping("/api/optimize")
    public OptimizationResponse optimize(@RequestBody OptimizationRequest request) {
        int butce = request.getButce();
        List<String> kategoriler = request.getKategoriler();

        // 1. ADIM: Filtreleme
        Cihaz[] filtrelenmisler = cihazlariFiltrele(tumCihazlar, kategoriler);

        // Eğer filtre sonucu hiç cihaz kalmadıysa boş yanıt dönüyoruz
        if (filtrelenmisler.length == 0) {
            return new OptimizationResponse(new ArrayList<>(), 0, butce, 0, 0, 0.0, 0.0, ELEKTRIK_KWH_FIYATI);
        }

        // 2. ADIM: Knapsack Algoritması
        boolean[] secilenler = knapsackCoz(filtrelenmisler, butce);

        // 3. ADIM: Sonuçların toplanması
        List<Cihaz> secilenCihazlarListesi = new ArrayList<>();
        int toplamMaliyet = 0;
        int toplamTasarruf = 0;
        int amacDegeri = 0;

        for (int i = 0; i < filtrelenmisler.length; i++) {
            if (secilenler[i]) {
                secilenCihazlarListesi.add(filtrelenmisler[i]);
                toplamMaliyet += filtrelenmisler[i].getMaliyet();
                toplamTasarruf += filtrelenmisler[i].getYillikEnerjiTasarrufu();
                amacDegeri += filtrelenmisler[i].degerHesapla();
            }
        }

        // Amortisman hesabı
        double yillikFinansalGetiri = toplamTasarruf * ELEKTRIK_KWH_FIYATI;
        double amortismanSuresi = 0.0;
        if (yillikFinansalGetiri > 0) {
            amortismanSuresi = toplamMaliyet / yillikFinansalGetiri;
        }

        return new OptimizationResponse(
                secilenCihazlarListesi,
                toplamMaliyet,
                (butce - toplamMaliyet),
                toplamTasarruf,
                amacDegeri,
                yillikFinansalGetiri,
                amortismanSuresi,
                ELEKTRIK_KWH_FIYATI
        );
    }

    // Seçilen kategorilere göre filtreleme yapan yardımcı metot (Strict Subset mantığı)
    private Cihaz[] cihazlariFiltrele(Cihaz[] cihazlar, List<String> secilenKategoriler) {
        if (secilenKategoriler == null || secilenKategoriler.isEmpty() || secilenKategoriler.contains("Tum")) {
            return cihazlar;
        }

        List<Cihaz> filtrelenmisList = new ArrayList<>();
        for (Cihaz cihaz : cihazlar) {
            String[] cihazKategorileri = cihaz.getKategori().split(",");
            boolean tumKategorilerSeciliMi = true;

            for (String kat : cihazKategorileri) {
                String temizKat = kat.trim();
                if (!secilenKategoriler.contains(temizKat)) {
                    tumKategorilerSeciliMi = false;
                    break;
                }
            }

            if (tumKategorilerSeciliMi) {
                filtrelenmisList.add(cihaz);
            }
        }

        return filtrelenmisList.toArray(new Cihaz[0]);
    }

    // 0-1 Knapsack dinamik programlama çözümü
    private boolean[] knapsackCoz(Cihaz[] cihazlar, int butce) {
        int cihazSayisi = cihazlar.length;
        int[][] dp = new int[cihazSayisi + 1][butce + 1];

        // DP tablosunu doldurma
        for (int i = 1; i <= cihazSayisi; i++) {
            int maliyet = cihazlar[i - 1].getMaliyet();
            int deger = cihazlar[i - 1].degerHesapla(); // E_i * S_i

            for (int w = 0; w <= butce; w++) {
                dp[i][w] = dp[i - 1][w];
                if (maliyet <= w) {
                    int alirsakDeger = dp[i - 1][w - maliyet] + deger;
                    if (alirsakDeger > dp[i][w]) {
                        dp[i][w] = alirsakDeger;
                    }
                }
            }
        }

        // Geriye doğru iz sürerek seçilen elemanları bulma (backtracking)
        boolean[] secilenler = new boolean[cihazSayisi];
        int kalanButce = butce;

        for (int i = cihazSayisi; i >= 1; i--) {
            if (dp[i][kalanButce] != dp[i - 1][kalanButce]) {
                secilenler[i - 1] = true;
                kalanButce = kalanButce - cihazlar[i - 1].getMaliyet();
            }
        }

        return secilenler;
    }

    // -- Request ve Response sınıfları --

    public static class OptimizationRequest {
        private int butce;
        private List<String> kategoriler;

        public int getButce() {
            return butce;
        }

        public void setButce(int butce) {
            this.butce = butce;
        }

        public List<String> getKategoriler() {
            return kategoriler;
        }

        public void setKategoriler(List<String> kategoriler) {
            this.kategoriler = kategoriler;
        }
    }

    public static class OptimizationResponse {
        private List<Cihaz> secilenCihazlar;
        private int toplamMaliyet;
        private int kalanButce;
        private int toplamEnerjiTasarrufu;
        private int amacFonksiyonuDegeri;
        private double yillikFinansalGetiri;
        private double amortismanSuresi;
        private double elektrikFiyati;

        public OptimizationResponse(List<Cihaz> secilenCihazlar, int toplamMaliyet, int kalanButce,
                                    int toplamEnerjiTasarrufu, int amacFonksiyonuDegeri,
                                    double yillikFinansalGetiri, double amortismanSuresi,
                                    double elektrikFiyati) {
            this.secilenCihazlar = secilenCihazlar;
            this.toplamMaliyet = toplamMaliyet;
            this.kalanButce = kalanButce;
            this.toplamEnerjiTasarrufu = toplamEnerjiTasarrufu;
            this.amacFonksiyonuDegeri = amacFonksiyonuDegeri;
            this.yillikFinansalGetiri = yillikFinansalGetiri;
            this.amortismanSuresi = amortismanSuresi;
            this.elektrikFiyati = elektrikFiyati;
        }

        // Getters
        public List<Cihaz> getSecilenCihazlar() {
            return secilenCihazlar;
        }

        public int getToplamMaliyet() {
            return toplamMaliyet;
        }

        public int getKalanButce() {
            return kalanButce;
        }

        public int getToplamEnerjiTasarrufu() {
            return toplamEnerjiTasarrufu;
        }

        public int getAmacFonksiyonuDegeri() {
            return amacFonksiyonuDegeri;
        }

        public double getYillikFinansalGetiri() {
            return yillikFinansalGetiri;
        }

        public double getAmortismanSuresi() {
            return amortismanSuresi;
        }

        public double getElektrikFiyati() {
            return elektrikFiyati;
        }
    }
}
