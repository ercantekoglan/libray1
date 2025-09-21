package org.team;

import org.team.core.KutuphaneBase;
import org.team.model.Kitap;
import org.team.model.Kutuphanelerim;
import org.team.repo.ArrayListKutuphane;
import org.team.repo.LinkedListKutuphane;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

  public static void main(String[] args) {
    // ---------- ARRAYLIST TABANLI KÜTÜPHANE ----------
    KutuphaneBase arr = new ArrayListKutuphane(Kutuphanelerim.ISTANBUL);
    arr.doldurOrnek();
    arr.listele("[BAŞLANGIÇ][ArrayList]");

    Kitap arrGet = arr.indexIleEris(2); // C
    System.out.println("[ArrayList] get(2) → " + arrGet);

    Kitap arrRemoved = arr.silIndex(2); // C çıkar
    System.out.println("[ArrayList] remove(2) → " + arrRemoved);

    arr.ekle(new Kitap("F", "Y6", "I6", 1));
    arr.listele("[SON][ArrayList]");

    System.out.println("------------------------------------------------");

    // ---------- LINKEDLIST TABANLI KÜTÜPHANE ----------
    KutuphaneBase lnk = new LinkedListKutuphane(Kutuphanelerim.ANKARA);
    lnk.doldurOrnek();
    lnk.listele("[BAŞLANGIÇ][LinkedList]");

    Kitap lnkGet = lnk.indexIleEris(2); // C
    System.out.println("[LinkedList] get(2) → " + lnkGet);

    Kitap lnkRemoved = lnk.silIndex(2); // C çıkar
    System.out.println("[LinkedList] remove(2) → " + lnkRemoved);

    lnk.ekle(new Kitap("F", "Y6", "I6", 1));
    lnk.listele("[SON][LinkedList]");
  }
}