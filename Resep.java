public class Resep {
    private String namaMenu;
    private MyLinearList<String> bahanBahan;
    private String caraMasak;

    public Resep(String namaMenu, String caraMasak) {
        this.namaMenu = namaMenu;
        this.caraMasak = caraMasak;
        this.bahanBahan = new MyLinearList<>();
    }

    public void tambahBahan(String bahan) {
        this.bahanBahan.pushQ(bahan);
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public String getCaraMasak() {
        return caraMasak;
    }

    public void tampilkanResepDetail() {
        System.out.println("==================================================");
        System.out.println("RESEP: " + namaMenu.toUpperCase());
        System.out.println("==================================================");
        System.out.println("BAHAN-BAHAN:");
        
        MyLinearList<String> tempBahan = new MyLinearList<>();
        while (!this.bahanBahan.isEmpty()) {
            String b = this.bahanBahan.remove();
            System.out.println("- " + b);
            tempBahan.pushQ(b); 
        }
        while (!tempBahan.isEmpty()) {
            this.bahanBahan.pushQ(tempBahan.remove());
        }

        System.out.println("\nCARA MEMASAK:");
        System.out.println(caraMasak);
        System.out.println("==================================================");
    }
}