package org.team.repo;

import java.util.ArrayList;
import java.util.List;
import org.team.core.KutuphaneBase;
import org.team.model.Kitap;
import org.team.model.Kutuphanelerim;

public class ArrayListKutuphane extends KutuphaneBase {

  public ArrayListKutuphane(Kutuphanelerim sehir) {
    super(sehir);

  }

  @Override
  protected List<Kitap> createList() {
    return new ArrayList<>();
  }

  @Override
  public Kitap indexIleEris(int index) {
    Kitap k = super.indexIleEris(index);
    System.out.println(
        "[ArrayList] index ile erişim (get " + index + "): direkt adresleme (konsept: O(1))");
    return k;
  }

  @Override
  public Kitap silIndex(int index) {
    Kitap silinen = super.silIndex(index);
    System.out.println("[ArrayList] '" + silinen.getBaslik()
        + "' çıkarıldı → sağdaki elemanlar kaydırıldı (konsept: O(n))");
    return silinen;
  }

  @Override
  public void ekle(Kitap kitap) {
    super.ekle(kitap);
    System.out.println(
        "[ArrayList] sona ekleme çoğunlukla , baş/ortaya ekleme kaydırma gerektirir.");
  }


}
