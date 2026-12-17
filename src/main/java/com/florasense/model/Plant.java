package com.florasense.model;

import java.util.ArrayList;
import java.util.List;

public class Plant {
    private String id;
    private String namaLokal;
    private String namaIlmiah;
    private String deskripsi;
    private String tinggi;
    private String aroma;
    private String kategori;
    private String image;

    // Rich Semantic Web fields from Knowledge_Tanaman_Hias_Diperluas.owl
    private String kelompok;
    private String subKelas;
    private String keluargaTanaman;
    private String warna;
    private List<String> warnaList = new ArrayList<>();
    private String bentukDaun;
    private String tingkatKesulitan;
    private String umurBerbunga;
    private String karakteristikKhusus;
    private String sinonim;

    private String pencahayaan;
    private String pencahayaanId;
    private String penyiraman;
    private String penyiramanId;
    private String kelembapan;
    private String suhu;
    private String mediaTanam;
    private String pemupukan;
    private String metodeBudidaya;
    private String dataran;
    private String penyangga;

    private String hamaRingkas;
    private String penyakitRingkas;
    private String pencemaranRingkas;
    private String varianRingkas;

    private List<Pest> hamaList = new ArrayList<>();
    private List<Disease> penyakitList = new ArrayList<>();

    public Plant() {
    }

    public Plant(String id, String namaLokal, String namaIlmiah, String deskripsi,
                 String tinggi, String aroma, String kategori, String image) {
        this.id = id;
        this.namaLokal = namaLokal;
        this.namaIlmiah = namaIlmiah;
        this.deskripsi = deskripsi;
        this.tinggi = tinggi;
        this.aroma = aroma;
        this.kategori = kategori;
        this.image = image;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNamaLokal() {
        return namaLokal;
    }

    public void setNamaLokal(String namaLokal) {
        this.namaLokal = namaLokal;
    }

    public String getNamaIlmiah() {
        return namaIlmiah;
    }

    public void setNamaIlmiah(String namaIlmiah) {
        this.namaIlmiah = namaIlmiah;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getTinggi() {
        return tinggi;
    }

    public void setTinggi(String tinggi) {
        this.tinggi = tinggi;
    }

    public String getAroma() {
        return aroma;
    }

    public void setAroma(String aroma) {
        this.aroma = aroma;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getKelompok() {
        return kelompok;
    }

    public void setKelompok(String kelompok) {
        this.kelompok = kelompok;
    }

    public String getSubKelas() {
        return subKelas;
    }

    public void setSubKelas(String subKelas) {
        this.subKelas = subKelas;
    }

    public String getKeluargaTanaman() {
        return keluargaTanaman;
    }

    public void setKeluargaTanaman(String keluargaTanaman) {
        this.keluargaTanaman = keluargaTanaman;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    public List<String> getWarnaList() {
        return warnaList;
    }

    public void setWarnaList(List<String> warnaList) {
        this.warnaList = warnaList;
    }

    public String getBentukDaun() {
        return bentukDaun;
    }

    public void setBentukDaun(String bentukDaun) {
        this.bentukDaun = bentukDaun;
    }

    public String getTingkatKesulitan() {
        return tingkatKesulitan;
    }

    public void setTingkatKesulitan(String tingkatKesulitan) {
        this.tingkatKesulitan = tingkatKesulitan;
    }

    public String getUmurBerbunga() {
        return umurBerbunga;
    }

    public void setUmurBerbunga(String umurBerbunga) {
        this.umurBerbunga = umurBerbunga;
    }

    public String getKarakteristikKhusus() {
        return karakteristikKhusus;
    }

    public void setKarakteristikKhusus(String karakteristikKhusus) {
        this.karakteristikKhusus = karakteristikKhusus;
    }

    public String getSinonim() {
        return sinonim;
    }

    public void setSinonim(String sinonim) {
        this.sinonim = sinonim;
    }

    public String getPencahayaan() {
        return pencahayaan;
    }

    public void setPencahayaan(String pencahayaan) {
        this.pencahayaan = pencahayaan;
    }

    public String getPencahayaanId() {
        return pencahayaanId;
    }

    public void setPencahayaanId(String pencahayaanId) {
        this.pencahayaanId = pencahayaanId;
    }

    public String getPenyiraman() {
        return penyiraman;
    }

    public void setPenyiraman(String penyiraman) {
        this.penyiraman = penyiraman;
    }

    public String getPenyiramanId() {
        return penyiramanId;
    }

    public void setPenyiramanId(String penyiramanId) {
        this.penyiramanId = penyiramanId;
    }

    public String getKelembapan() {
        return kelembapan;
    }

    public void setKelembapan(String kelembapan) {
        this.kelembapan = kelembapan;
    }

    public String getSuhu() {
        return suhu;
    }

    public void setSuhu(String suhu) {
        this.suhu = suhu;
    }

    public String getMediaTanam() {
        return mediaTanam;
    }

    public void setMediaTanam(String mediaTanam) {
        this.mediaTanam = mediaTanam;
    }

    public String getPemupukan() {
        return pemupukan;
    }

    public void setPemupukan(String pemupukan) {
        this.pemupukan = pemupukan;
    }

    public String getMetodeBudidaya() {
        return metodeBudidaya;
    }

    public void setMetodeBudidaya(String metodeBudidaya) {
        this.metodeBudidaya = metodeBudidaya;
    }

    public String getDataran() {
        return dataran;
    }

    public void setDataran(String dataran) {
        this.dataran = dataran;
    }

    public String getPenyangga() {
        return penyangga;
    }

    public void setPenyangga(String penyangga) {
        this.penyangga = penyangga;
    }

    public String getHamaRingkas() {
        return hamaRingkas;
    }

    public void setHamaRingkas(String hamaRingkas) {
        this.hamaRingkas = hamaRingkas;
    }

    public String getPenyakitRingkas() {
        return penyakitRingkas;
    }

    public void setPenyakitRingkas(String penyakitRingkas) {
        this.penyakitRingkas = penyakitRingkas;
    }

    public String getPencemaranRingkas() {
        return pencemaranRingkas;
    }

    public void setPencemaranRingkas(String pencemaranRingkas) {
        this.pencemaranRingkas = pencemaranRingkas;
    }

    public String getVarianRingkas() {
        return varianRingkas;
    }

    public void setVarianRingkas(String varianRingkas) {
        this.varianRingkas = varianRingkas;
    }

    public List<Pest> getHamaList() {
        return hamaList;
    }

    public void setHamaList(List<Pest> hamaList) {
        this.hamaList = hamaList;
    }

    public List<Disease> getPenyakitList() {
        return penyakitList;
    }

    public void setPenyakitList(List<Disease> penyakitList) {
        this.penyakitList = penyakitList;
    }
}
