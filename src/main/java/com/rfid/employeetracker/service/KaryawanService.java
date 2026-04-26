package com.rfid.employeetracker.service;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import database.MongoConnection;
import org.bson.Document;

public class KaryawanService {
    
    private MongoCollection<Document> karyawanCollection;
    
    public KaryawanService(){
        MongoDatabase db = MongoConnection.getDatabase();
        karyawanCollection = db.getCollection("karyawan");
    }
    
    public void tambahKaryawan(String uid, String nama, String email, String noHp, String jabatan, String alamat){
        
        Document doc = new Document("uidRfid", uid)
                .append("nama", nama)
                .append("email", email)
                .append("noHp", noHp)
                .append("jabatan", jabatan)
                .append("alamat", alamat);
        
        karyawanCollection.insertOne(doc);
        
        System.out.println("Karyawan berhasil ditambahkan ke MongoDB");
    }
}
