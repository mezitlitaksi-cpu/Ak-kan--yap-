# Akış Kontrolü

Android 8.0+ için yardımcı uygulama. Yalnızca BiTaksi Sürücü paketini (`com.projectslender`) izler. Kullanıcı yüzen kontrolü AÇIK yaptığında ekrandaki görünür, etkin ve tam adı **Kabul Et** olan düğmeye bir kez dokunmayı dener. Düğme kaybolana kadar yeniden dokunmaz.

## APK oluşturma
GitHub Actions, main dalına her gönderimde otomatik olarak debug APK oluşturur. GitHub deposunda **Actions** bölümünden `Android APK` iş akışını açın; tamamlanınca **Artifacts** altında `akis-kontrolu-debug-apk` dosyası bulunur.

## İlk kullanım
1. Uygulamayı açın.
2. Erişilebilirlik iznini etkinleştirin.
3. Diğer uygulamaların üzerinde gösterme iznini verin.
4. "Yüzen kontrolü başlat" düğmesine basın.
5. BiTaksi içinde ekrandaki küçük düğmeyle AKIŞ AÇIK/KAPALI seçin. Küçük düğmeye uzun basmak yüzen kontrolü kapatır.

Uygulama ağ isteği göndermez, BiTaksi verilerini okumaz ve uygulama korumalarını aşmaz. Arayüz değişirse algılama çalışmayabilir; gerçek cihazda test edilmelidir.