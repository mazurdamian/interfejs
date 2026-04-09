// ═══════════════════════════════════════════════════════
// PLIK: MainInterfejs.java
// ═══════════════════════════════════════════════════════
public class MainInterfejs {
 public static void main(String[] args) {
 System.out.println("=== Interfejsy — przykład ===\n");
 // ── Polimorfizm przez interfejs ───────────────────────────────
 // Zmienna typu Pojazd może przechowywać KAŻDY obiekt
 // który implementuje interfejs Pojazd.
 Pojazd auto = new Samochod("Toyota Corolla", 1800);
 Pojazd elektryk = new SamochodElektryczny("Tesla Model 3", 80);
 // Wywołanie metody domyślnej z interfejsu Pojazd:
 auto.wyswietlStatus();
 elektryk.wyswietlStatus();
 System.out.println();
 // ── Praca z samochodem spalinowym ─────────────────────
 // Musimy rzutować na Silnikowy żeby użyć metod tego interfejsu:
 Silnikowy silnikowy = (Silnikowy) auto;
 silnikowy.uruchomSilnik();
 auto.jedz();
 auto.zatrzymajSie();
 System.out.println();
 // ── Praca z samochodem elektrycznym ───────────────
 Elektryczny el = (Elektryczny) elektryk;
 System.out.println("Poziom naładowania: " + el.getPoziomNaladowania() + "%");
 elektryk.jedz();
 elektryk.jedz();
 System.out.println("Poziom po jeździe: " + el.getPoziomNaladowania() + "%");
 el.naladujAkumulator();
 // ── instanceof — sprawdź czy obiekt implementuje interfejs ───
 System.out.println("\n--- instanceof ---");
 System.out.println("auto instanceof Pojazd: " + (auto instanceof Pojazd));
 System.out.println("auto instanceof Silnikowy: " + (auto instanceof Silnikowy));
 System.out.println("auto instanceof Elektryczny: " + (auto instanceof Elektryczny));
 }
}
// ── Oczekiwany wynik:
// === Interfejsy — przykład ===
//
// Pojazd: Toyota Corolla jest gotowy do jazdy.
// Pojazd: Tesla Model 3 jest gotowy do jazdy.
//
// Toyota Corolla: Silnik uruchomiony! (pojemność: 1800 cm³)
// Toyota Corolla: Jadę! Vrrrr...
// Toyota Corolla: Hamuję... Zatrzymałem się.
//
// Poziom naładowania: 80%
// Tesla Model 3: Jadę cicho... (bateria: 80%)
// Tesla Model 3: Jadę cicho... (bateria: 70%)
// Poziom po jeździe: 70%
// Tesla Model 3: Naładowano do 100%!
//
// --- instanceof ---
// auto instanceof Pojazd: true
// auto instanceof Silnikowy: true
// auto instanceof Elektryczny: false
