package com.rfid.employeetracker.objects;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
        
public class LogAbsensi {
    private String idLog;
    private String uidRfid;
    private String nama;
    private LocalDateTime waktuMasuk;
    private LocalDateTime waktuKeluar;
    private String status;

    public LogAbsensi() {
        //
    }

    public LogAbsensi(String idLog, String uidRfid, String nama, LocalDateTime waktuMasuk, LocalDateTime waktuKeluar, String status) {
        this.idLog = idLog;
        this.uidRfid = uidRfid;
        this.nama = nama;
        this.waktuMasuk = waktuMasuk;
        this.waktuKeluar = waktuKeluar;
        this.status = status;
    }
    
    public String getTanggal(){
        if (waktuMasuk == null)return "-";
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMMM yyyy", new Locale("id", "ID"));
        
        return waktuMasuk.format(formatter);
    }
    
    public String getJamMasuk(){
        if (waktuMasuk == null)return "-";
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HH.mm");
        return waktuMasuk.format(formatter);
    }
    
    public String getJamKeluar(){
        if (waktuKeluar == null)return "-";
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HH.mm");
        return waktuKeluar.format(formatter);
    }
    
    public long getDurasiJamKerja(){
        if (waktuMasuk == null || waktuKeluar == null) return 0;
        
        return java.time.Duration.between(waktuMasuk, waktuKeluar).toHours();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIdLog() {
        return idLog;
    }

    public void setIdLog(String idLog) {
        this.idLog = idLog;
    }

    public String getUidRfid() {
        return uidRfid;
    }

    public void setUidRfid(String uidRfid) {
        this.uidRfid = uidRfid;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }

    public LocalDateTime getWaktuMasuk() {
        return waktuMasuk;
    }

    public void setWaktuMasuk(LocalDateTime waktuMasuk) {
        this.waktuMasuk = waktuMasuk;
    }

    public LocalDateTime getWaktuKeluar() {
        return waktuKeluar;
    }

    public void setWaktuKeluar(LocalDateTime waktuKeluar) {
        this.waktuKeluar = waktuKeluar;
    }
    
    
}
