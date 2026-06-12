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
        MyArrayList<Resep> daftarResep = DataResep.getInitialData();
        
        for (int i = 0; i < daftarResep.size(); i++) {
            bukuResep.insert(daftarResep.get(i)); 
        }
        
        System.out.println("Berhasil memuat " + daftarResep.size() + " Objek Resep ke dalam Node Berakar!");
        System.out.println("========================================");
        
        while (true) {
            System.out.println("\n--- MENU BUKU RESEP DIGITAL COMPLEX ---");
            System.out.println("1. Lihat Kategori & Cari Detail Resep");
            System.out.println("2. Lihat Cetak Struktur Pohon (Trie Tree) di Memori");
            System.out.println("3. Keluar dari Program");
            System.out.print("Pilih menu (1/2/3): ");
            
            String pilihan = scanner.nextLine();
            
            if (pilihan.equals("1")) {
                System.out.println("\n==========================================================================");
                System.out.println("                        KATEGORI UTAMA YANG TERSEDIA                      ");
                System.out.println("==========================================================================");
                System.out.println(" * Ayam    * Daging    * Sapi      * Kambing   * Bebek    * Ikan");
                System.out.println(" * Udang   * Cumi      * Seafood   * Mie       * Nasi     * Sayur");
                System.out.println(" * Tahu    * Tempe     * Telur     ");
                System.out.println("==========================================================================");
                System.out.print("Ketik kata kunci pencarian resep (contoh: 'Ayam' atau 'Cumi Saus'): ");
                
                String kataKunci = scanner.nextLine();
                MyLinearList<Resep> hasilPencarian = bukuResep.searchPrefix(kataKunci);
                
                System.out.println("\n=== HASIL REKOMENDASI HIERARKIS ===");
                if (!hasilPencarian.isEmpty()) {
                    MyArrayList<Resep> listMenuLayar = new MyArrayList<>(200);
                    int nomor = 1;
                    
                    while (!hasilPencarian.isEmpty()) {
                        Resep r = hasilPencarian.remove();
                        
                        String[] kata = r.getNamaMenu().split(" ");
                        StringBuilder sb = new StringBuilder();
                        for (String k : kata) {
                            if (k.length() > 0) {
                                sb.append(Character.toUpperCase(k.charAt(0))).append(k.substring(1)).append(" ");
                            }
                        }
                        
                        System.out.println(nomor + ". " + sb.toString().trim());
                        listMenuLayar.add(r); 
                        nomor++;
                    }
                    
                    System.out.println("-------------------------");
                    System.out.print("Pilih nomor menu untuk mengekstrak objek resep (Ketik 0 untuk kembali): ");
                    
                    try {
                        int pilihanNomor = Integer.parseInt(scanner.nextLine());
                        if (pilihanNomor > 0 && pilihanNomor <= listMenuLayar.size()) {
                            Resep resepTerpilih = listMenuLayar.get(pilihanNomor - 1);
                            System.out.println();
                            resepTerpilih.tampilkanResepDetail(); 
                        }
                    } catch (Exception e) {
                        System.out.println("\nInput tidak valid!");
                    }
                } else {
                    System.out.println("Data tidak ditemukan di cabang node.");
                }
                
            } else if (pilihan.equals("2")) {
                System.out.println("\n=== VISUALISASI STRUKTUR POHON TRIE TREE DI MEMORI RAM ===");
                bukuResep.cetakStrukturTrie();
                System.out.println("==========================================================");
                
            } else if (pilihan.equals("3")) {
                System.out.println("\nProgram dihentikan. Terima kasih!");
                break;
            }
        }
        scanner.close();
    }
}