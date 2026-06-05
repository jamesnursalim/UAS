// KELOMPOK 1 

// 535230107 (James Nursalim) 
// 535230105 (Andreas Setiawan Harefa) 
// 535220157 (Dustin J.A.Welliken) 
// 535220168 (Vincent Laurent) 
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("MENGINISIALISASI SISTEM BUKU RESEP...");
        
        TrieTree bukuResep = new TrieTree();
        MyArrayList<String> daftarResep = DataResep.getInitialData();
        
        for (int i = 0; i < daftarResep.size(); i++) {
            bukuResep.insert(daftarResep.get(i)); 
        }
        
        System.out.println("Berhasil memuat " + daftarResep.size() + " resep ke dalam Trie Tree!");
        System.out.println("Struktur data Array List & Linear List Terintegrasi.");
        System.out.println("========================================");
        
        while (true) {
            System.out.println("\n--- MENU BUKU RESEP DIGITAL ---");
            System.out.println("1. Lihat Kategori & Cari Detail Resep");
            System.out.println("2. Keluar dari Program");
            System.out.print("Pilih menu (1/2): ");
            
            String pilihan = scanner.nextLine();
            
            if (pilihan.equals("1")) {
                // MENAMPILKAN SEMUA LIST BAHAN DASAR YANG KITA PUNYA
                System.out.println("\n=======================================");
                System.out.println("      DAFTAR BAHAN DASAR TERSEDIA      ");
                System.out.println("=======================================");
                System.out.println(" * Ayam      * Daging (Sapi)  * Kambing");
                System.out.println(" * Bebek     * Ikan           * Udang");
                System.out.println(" * Cumi      * Sayur          * Tahu");
                System.out.println(" * Tempe     * Telur          * Mie / Nasi");
                System.out.println("=======================================");
                System.out.print("Ketik bahan utama yang ingin kamu masak: ");
                
                String kataKunci = scanner.nextLine();
                
                MyLinearList<String> hasilPencarian = bukuResep.searchPrefix(kataKunci);
                
                System.out.println("\n=== HASIL REKOMENDASI ===");
                if (!hasilPencarian.isEmpty()) {
                    System.out.println("Ditemukan menu dengan kata kunci '" + kataKunci + "':");
                    
                    MyArrayList<String> listMenuLayar = new MyArrayList<>(100);
                    int nomor = 1;
                    
                    while (!hasilPencarian.isEmpty()) {
                        String menu = hasilPencarian.remove();
                        
                        String[] kata = menu.split(" ");
                        StringBuilder sb = new StringBuilder();
                        for (String k : kata) {
                            if (k.length() > 0) {
                                sb.append(Character.toUpperCase(k.charAt(0)))
                                  .append(k.substring(1))
                                  .append(" ");
                            }
                        }
                        String menuRapi = sb.toString().trim();
                        
                        System.out.println(nomor + ". " + menuRapi);
                        listMenuLayar.add(menuRapi); 
                        nomor++;
                    }
                    
                    System.out.println("-------------------------");
                    System.out.print("Pilih nomor menu untuk melihat resep detail (Ketik 0 untuk kembali): ");
                    
                    try {
                        int pilihanNomor = Integer.parseInt(scanner.nextLine());
                        
                        if (pilihanNomor > 0 && pilihanNomor <= listMenuLayar.size()) {
                            String namaMenuTerpilih = listMenuLayar.get(pilihanNomor - 1);
                            String detailResep = DataResep.getDetail(namaMenuTerpilih);
                            
                            System.out.println("\n" + detailResep + "\n");
                        } else {
                            System.out.println("\nKembali ke menu utama...");
                        }
                    } catch (Exception e) {
                        System.out.println("\nInput harus berupa angka yang valid! Kembali ke menu utama...");
                    }
                    
                } else {
                    System.out.println("Maaf, tidak ada resep dengan kata kunci '" + kataKunci + "' di database.");
                }
                System.out.println("=========================");
                
            } else if (pilihan.equals("2")) {
                System.out.println("\nTerima kasih telah menggunakan Buku Resep Digital! Selamat memasak.");
                break;
            } else {
                System.out.println("\nPilihan tidak valid, silakan coba lagi.");
            }
        }
        
        scanner.close();
    }
}