package com.rfid.employeetracker.objects;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class Karyawan {
    @BsonId // Menandakan bahwa field ini adalah "_id" di MongoDB
    private ObjectId id;
    
    private String uidRfid;      // SHA256
    private String idKaryawan;   // AES
    private String namaLengkap;
    private String email;
    private String noHp;
    private String jabatan;
    private String alamat;
    private String foto;

    public Karyawan() {

    }

    // Constructor untuk insert data baru (ID belum ada/auto-generated dari Mongo)
    public Karyawan(String uidRfid,String IdKaryawan, String namaLengkap,
                    String email, String noHp,
                    String jabatan, String alamat) {
        this.uidRfid = uidRfid;
        this.idKaryawan = IdKaryawan;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.noHp = noHp;
        this.jabatan = jabatan;
        this.alamat = alamat;
    }
    
    // Constructor lengkap (Dipakai saat memuat data yang sudah memiliki ID)
    public Karyawan(ObjectId id, String uidRfid,String IdKaryawan, String namaLengkap,
                    String email, String noHp,
                    String jabatan, String alamat) {
        this.id = id;
        this.uidRfid = uidRfid;
        this.idKaryawan = IdKaryawan;
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.noHp = noHp;
        this.jabatan = jabatan;
        this.alamat = alamat;
    }
    
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getUidRfid() {
        return uidRfid;
    }

    public void setUidRfid(String uidRfid) {
        this.uidRfid = uidRfid;
    }

    public String getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(String idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String jabatan) {
        this.jabatan = jabatan;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "Karyawan{" +
                "id=" + (id != null ? id.toHexString() : "null") +
                "uidRfid=" + uidRfid +
                ", idKaryawan=" + idKaryawan +
                ", namaLengkap=" + namaLengkap +
                ", email=" + email +
                ", noHp=" + noHp +
                ", jabatan=" + jabatan +
                ", alamat=" + alamat +
                '}';
    }
}