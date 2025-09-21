package org.team.core;

import java.util.List;
import org.team.model.Kitap;
import org.team.model.Kutuphanelerim;

public abstract class KutuphaneBase {

  protected final List<Kitap> kitaplar;
  private final Kutuphanelerim sehir;

  protected KutuphaneBase(Kutuphanelerim sehir) {
    this.sehir = sehir;
    this.kitaplar = createList();
  }

  public Kitap indexIleEris(int index) {
    return kitaplar.get(index);

  }

  protected abstract List<Kitap> createList();

  public Kitap araBaslik(String baslik) {
    for (Kitap k : kitaplar) {

      if (k.getBaslik().equalsIgnoreCase(baslik)) {
        return k;
      }
    }
    return null;
  }

  public void ekle(Kitap kitap) {

    kitaplar.add(kitap);
  }

  public Kitap silIndex(int index) {
    return kitaplar.remove(index);
  }

  public Kutuphanelerim getSehir() {

    return sehir;
  }

  public List<Kitap> tumu() {

    return kitaplar;

  }

  public void doldurOrnek() {
    ekle(new Kitap("A", "Y1", "I1", 1));
    ekle(new Kitap("B", "Y2", "I2", 1));
    ekle(new Kitap("C", "Y3", "I3", 1));
    ekle(new Kitap("D", "Y4", "I4", 1));
    ekle(new Kitap("E", "Y5", "I5", 1));


  }

  public void listele(String prefix) {

    System.out.println(prefix + "  " + getSehir().getSehirAdi() + "---" + kitaplar);

  }

}
