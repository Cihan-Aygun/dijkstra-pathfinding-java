# Adana Rota Planlama — Java

Durakları graf üzerinde tutup Dijkstra ile rota bulan bir algoritma çalışması. İki seçenek var: en az durak geçişi veya en kısa mesafe. Aktarma sayısı sonuçta gösterilir; ayrıca optimize edilmez.

## Çalıştırma

Java 17+ ile proje klasöründe:

```sh
mkdir -p build
javac -d build *.java tests/*.java
java -cp build StudentTests
java -cp build Main
```

`Stop.txt`, `Line.txt`, `Trip.txt` ve `Distance.txt` aynı klasörde olmalı. Program başlangıç ve varış durak kimliklerini, sonra ölçütü sorar.

## Kısa notlar

Graf komşuluk listesiyle, arama `PriorityQueue` ile yazıldı. Başlangıç ve varış aynıysa tek duraklı, sıfır mesafeli sonuç döner. Bilinmeyen duraklar ve eksik mesafeler açık hata verir; eksik mesafe sıfır sayılmaz. Sefer kayıtları hat/yön/sıra bilgisine göre sıralanır.

Testler aynı durak, bulunamayan rota, iki ölçüt, eksik mesafe ve sırasız veri durumlarını kapsar. GitHub Actions aynı komutları Java 17 ile çalıştırır.

Depodaki ekran görüntüsü: [örnek çıktı](Ekran%20g%C3%B6r%C3%BCnt%C3%BCs%C3%BC%202026-02-10%20125753.png).

Bu veriyle algoritma denemesi yapılabilir; güncel otobüs saatleri veya gerçek zamanlı ulaşım hizmeti değildir. Saat, bekleme ve trafik hesaba katılmaz. İleride aktarma maliyeti ve küçük bir harita eklenebilir.
