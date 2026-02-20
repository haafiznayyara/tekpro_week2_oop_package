/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week2;

/**
 *
 * @author HAAFIZ
 */
public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant menu = new Restaurant();
        
        menu.tambahMenuMakanan("Pizza", 250000, 20);
        menu.tambahMenuMakanan("Spaghetti",80000, 20);
        menu.tambahMenuMakanan("Tenderloin Steak", 60000, 30);
        menu.tambahMenuMakanan("Chicken Steak", 45000, 30);
        
        menu.tampilMenuMakanan();
        
        System.out.println("\n=== PEMESANAN ===");
        menu.pesanMenu(0, 2);
        menu.pesanMenu(1, 25); // ini untuk case jika stok kurang

        System.out.println("\n=== MENU SETELAH PEMESANAN ===");
        menu.tampilMenuMakanan();
    }
}