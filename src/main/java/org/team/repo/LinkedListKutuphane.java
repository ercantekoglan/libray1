package org.team.repo;


import java.util.LinkedList;
import java.util.List;
import org.team.core.KutuphaneBase;
import org.team.model.Kitap;
import org.team.model.Kutuphanelerim;


public class LinkedListKutuphane extends KutuphaneBase {

  public LinkedListKutuphane(Kutuphanelerim sehir) {
    super(sehir);
  }

  @Override
  protected List<Kitap> createList() {
    return new LinkedList<>();
  }

  @Override
  public Kitap indexIleEris(int index) {
    Kitap k = super.indexIleEris(index);
    System.out.println(
        "[LinkedList] index ile erişim (get " + index + "): baş/sondan ");
    return k;
  }

  @Override
  public Kitap silIndex(int index) {
    Kitap silinen = super.silIndex(index);
    System.out.println("[LinkedList] '" + silinen.getBaslik()
        + "' çıkarıldı → bağlantılar ");
    return silinen;
  }

  @Override
  public void ekle(Kitap kitap) {
    super.ekle(kitap);
    System.out.println(
        "[LinkedList] sona ekleme O(1); başa ekleme/removeFirst ");
  }
}

