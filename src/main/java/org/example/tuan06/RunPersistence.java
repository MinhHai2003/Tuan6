package org.example._21054971_nguyenhodangquang_tuan06;

import jakarta.persistence.Persistence;

public class RunPersistence {
    public static void main(String[] args) {
        Persistence.createEntityManagerFactory("mariadb").createEntityManager();
    }
}
