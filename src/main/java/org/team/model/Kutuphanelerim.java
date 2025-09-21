package org.team.model;

public enum Kutuphanelerim {
	ISTANBUL("İstanbul"), ANKARA("Ankara"), IZMIR("İzmir");

	private final String sehirAdi;

	Kutuphanelerim(String sehirAdi) {
		this.sehirAdi = sehirAdi;

	}

	public String getSehirAdi() {

		return sehirAdi;
	}
}
