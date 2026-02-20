/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week2;

/**
 *
 * @author HAAFIZ
 */
public class Restaurant {
    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private static byte id = 0;
    private int jumlahMenu;
    
    public Restaurant(){
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
        jumlahMenu = 0;
    }
    
    public String getNamaMakanan(int index){
        return nama_makanan[index];
    }
    
    public double getHargaMakanan(int index) {
        return harga_makanan[index];
    }

    public int getStok(int index) {
        return stok[index];
    }

    public int getJumlahMenu() {
        return jumlahMenu;
    }
    
    public void setStok(int index, int stokBaru) {
        if (stokBaru < 0) {
            System.out.println("Stok tidak boleh negatif!");
            return;
        }
        stok[index] = stokBaru;
    }
    
     public void tambahMenuMakanan(String nama, double harga, int stokAwal) {

        if (stokAwal < 0) {
            System.out.println("Stok tidak boleh negatif!");
            return;
        }

        if (jumlahMenu >= nama_makanan.length) {
            System.out.println("Kapasitas menu penuh!");
            return;
        }

        nama_makanan[jumlahMenu] = nama;
        harga_makanan[jumlahMenu] = harga;
        stok[jumlahMenu] = stokAwal;
        jumlahMenu++;
    }
     
     public void tampilMenuMakanan() {
        System.out.println("===== DAFTAR MENU =====");
        for (int i = 0; i < jumlahMenu; i++) {
            if (stok[i] > 0) {
                System.out.println(
                    i + ". " + nama_makanan[i] +
                    " | Stok: " + stok[i] +
                    " | Rp. " + harga_makanan[i]
                );
            }
        }
    }
     
     public void pesanMenu(int index, int jumlahPesan) {

        if (index < 0 || index >= jumlahMenu) {
            System.out.println("Menu tidak ditemukan!");
            return;
        }

        if (jumlahPesan <= 0) {
            System.out.println("Jumlah pesan tidak valid!");
            return;
        }

        if (stok[index] < jumlahPesan) {
            System.out.println("Pesanan ditolak! Stok tidak mencukupi.");
            return;
        }

        stok[index] -= jumlahPesan;

        double total = harga_makanan[index] * jumlahPesan;

        System.out.println("Pesanan berhasil!");
        System.out.println("Total bayar: Rp. " + total);
    }
}



