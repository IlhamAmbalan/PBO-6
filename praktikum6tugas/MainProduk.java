/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6tugas;

/**
 *
 * @author Asus
 */
public class MainProduk {

    public static void main(String[] args) {
        Buku buku = new Buku("Bumi", 90000);
        Pakaian pakaian = new Pakaian("Uniqlo", 250000);
        Elektronik elektronik = new Elektronik("Laptop Asus", 6000000);
        KeranjangBelanja keranjangbelanja = new KeranjangBelanja();
        
        keranjangbelanja.tambahProduk(buku);
        keranjangbelanja.tambahProduk(pakaian);
        keranjangbelanja.tambahProduk(elektronik);
        
        System.out.println("Harga Awal Sebelum Diskon:");
        buku.hargaNormal();
        pakaian.hargaNormal();
        elektronik.hargaNormal();
        
        System.out.println("\nHarga Setelah Diskon:");
        System.out.println("Harga produk " + buku.nama + " setelah diskon : Rp" + (buku.harga - buku.hitungDiskon()));
        System.out.println("Harga produk " + pakaian.nama + " setelah diskon : Rp" + (pakaian.harga - pakaian.hitungDiskon()));
        System.out.println("Harga produk " + elektronik.nama + " setelah diskon : Rp" + (elektronik.harga - elektronik.hitungDiskon()));
        
        double total = keranjangbelanja.hitungTotal();
        System.out.println("\nTotal Harga Semua Produk : Rp" + total);
    }   


}
