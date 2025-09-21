package org.team.model;

public class Kitap {


  private final String baslik;
  private final String yazar;
  private final String isbn;
  private final int adet;

  // İSTEDİĞİN ZORUNLU CONSTRUCTOR
  public Kitap(String baslik, String yazar, String isbn, int adet) {
    this.baslik = baslik;
    this.yazar = yazar;
    this.isbn = isbn;
    this.adet = adet;
  }

  public String getBaslik() {
    return baslik;
  }

  public String getYazar() {
    return yazar;
  }

  public String getIsbn() {
    return isbn;
  }

  public int getAdet() {
    return adet;
  }

  @Override
  public String toString() {
    return baslik + " - " + yazar + " (ISBN: " + isbn + ", Adet: " + adet + ")";


  }
}
