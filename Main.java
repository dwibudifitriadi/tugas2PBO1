import java.util.Scanner;
import java.util.Locale;

class Main {
    Scanner scan = new Scanner(System.in);
    static Mahasiswa[] mhsArray = new Mahasiswa[100];
    static int jumlahMahasiswa = 0;

    public Main(){
        this.scan.useLocale(Locale.US);
    }
    public static void main(String[] args){
        Mahasiswa m1 = new Mahasiswa();
        m1.setNama("Dwi Budi");
        m1.setNim("24552011093");
        m1.setProdi("Desain Komunikasi Visual");
        m1.setUmur(19);
        m1.setIpk(3.5f);
        m1.setDosenWali("Abdurrohman");
        m1.getDosenWali();
        mhsArray[jumlahMahasiswa++] = m1;

        Main app = new Main();
        app.menuUtama();
    }

    void menuUtama(){
        boolean running = true;
        while(running){
            printGaris();
            System.out.println("SISTEM INFORMASI MAHASISWA");
            printGaris();
            System.out.println("1. Daftar mahasiswa");
            System.out.println("2. Cari data pakai NIM");
            System.out.println("3. Hitung rata-rata IPK");
            System.out.println("4. Ganti dosen wali");
            System.out.println("5. Tambah mahasiswa");
            System.out.println("6. Kelola KRS");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");
            int pilihan = scan.nextInt();
            scan.nextLine();
            switch (pilihan){
                case 1:
                    daftarMahasiswa();
                    break;
                case 2:
                    cariMahasiswaByNIM();
                    break;
                case 3:
                    ratarataIPK();
                    break;
                case 4:
                    gantiDosenWali();
                    break;
                case 5:
                    tambahMahasiswa();
                    break;
                case 6:
                    menuKelolaKRS();
                    break;
                case 0:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 0-5.");
            }
            if (running && pilihan != 0){
                System.out.println("\nTekan Enter untuk kembali ke menu utama...");
                scan.nextLine();
            }
        }
    }

    static void printGaris(){
        System.out.println("======================================");
    }

    static void daftarMahasiswa(){
        printGaris();
        System.out.println("DAFTAR MAHASISWA:");

        if(jumlahMahasiswa == 0){
            System.out.println("Belum ada data mahasiswa.");
            printGaris();
            return;
        }

        for (int i = 0; i < jumlahMahasiswa; i++) {
            Mahasiswa m = mhsArray[i];
            System.out.println("No. " + (i + 1));
            if (m.getDosenWali() != null) {
                m.infoSingkat(m.getDosenWali());
            } else {
                m.infoSingkat();
            }
            printGaris();
        }
        System.out.println("Total: " + jumlahMahasiswa + " mahasiswa");
    }

    static void ratarataIPK(){
        printGaris();
        System.out.println("RATA-RATA IPK MAHASISWA");

        if(jumlahMahasiswa == 0){
            System.out.println("Belum ada data mahasiswa.");
            printGaris();
            return;
        }

        float jumlah = 0;
        for (int i = 0; i < jumlahMahasiswa; i++){
            jumlah += mhsArray[i].getIpk();
        }
        float ratarata = jumlah / jumlahMahasiswa;
        System.out.printf("Rata-rata IPK dari %d mahasiswa adalah: %.2f\n", jumlahMahasiswa, ratarata);
        printGaris();
    }

    void gantiDosenWali(){
        printGaris();
        System.out.println("GANTI DOSEN WALI MAHASISWA");

        if(jumlahMahasiswa == 0){
            System.out.println("Belum ada data mahasiswa.");
            printGaris();
            return;
        }

        System.out.println("DAFTAR MAHASISWA & DOSEN WALINYA");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("No. " + i);
            System.out.println("Nama : " + mhsArray[i].getNama());
            if (mhsArray[i].getDosenWali() != null){
                System.out.println("Dosen Wali: " + mhsArray[i].getDosenWali().nama);
            } else{
                System.out.println("Dosen Wali: Belum ada");
            }
            printGaris();
        }

        System.out.print("Pilih nomor mahasiswa yang mau diubah (0 s/d " + (jumlahMahasiswa - 1) + ") : ");
        int pilihan = scan.nextInt();
        scan.nextLine();

        if (pilihan >= 0 && pilihan < jumlahMahasiswa){
            System.out.println("\nKamu memilih : " + mhsArray[pilihan].getNama());
            System.out.print("Masukkan nama dosen wali yang baru : ");
            String namaDosenWaliBaru = scan.nextLine();
            mhsArray[pilihan].setDosenWali(namaDosenWaliBaru);
            System.out.println("\n[SUKSES] Dosen wali untuk " + mhsArray[pilihan].getNama() + " berhasil diubah!");
            System.out.println("Dosen Wali Baru: " + mhsArray[pilihan].getDosenWali().nama);
        } else {
            System.out.println("[ERROR] Pilihan tidak valid.");
        }
        printGaris();
    }

    void tambahMahasiswa(){
        printGaris();
        System.out.println("TAMBAH MAHASISWA BARU");

        if(jumlahMahasiswa >= mhsArray.length){
            System.out.println("[ERROR] Kapasitas mahasiswa penuh! Tidak bisa menambah data baru.");
            printGaris();
            return;
        }

        System.out.print("Berapa mahasiswa yang mau ditambah? (1-" + (mhsArray.length - jumlahMahasiswa) + ") : ");

        if (!scan.hasNextInt()) {
            System.out.println("[ERROR] Input harus berupa angka!");
            scan.next();
            scan.nextLine();
            return;
        }

        int jumlahTambahMahasiswa = scan.nextInt();
        scan.nextLine();

        if (jumlahTambahMahasiswa <= 0) {
            System.out.println("[ERROR] Jumlah mahasiswa harus lebih dari 0.");
            return;
        }

        if (jumlahTambahMahasiswa > (mhsArray.length - jumlahMahasiswa)) {
            System.out.println("[ERROR] Kapasitas tidak mencukupi! Hanya bisa menambah " + (mhsArray.length - jumlahMahasiswa) + " mahasiswa.");
            return;
        }

        for (int i = 0; i < jumlahTambahMahasiswa; i++) {
            System.out.println("\n--- Data Mahasiswa ke-" + (jumlahMahasiswa + 1) + " ---");

            System.out.print("Masukkan Nama: ");
            String nama = scan.nextLine();
            System.out.print("Masukkan Umur : ");
            int umur = scan.nextInt();
            String nim = validasiNIM();

            System.out.print("Masukkan Prodi: ");
            String prodi = scan.nextLine();

            float ipk = validasiIPK();
            scan.nextLine();

            System.out.print("Masukkan Nama Dosen Wali Awal: ");
            String namaDosenWali = scan.nextLine();

            Mahasiswa mahasiswaBaru = new Mahasiswa();
            mahasiswaBaru.setNama(nama);
            mahasiswaBaru.setUmur(umur);
            mahasiswaBaru.setProdi(prodi);
            mahasiswaBaru.setNim(nim);
            mahasiswaBaru.setIpk(ipk);
            mahasiswaBaru.setDosenWali(namaDosenWali);
            mhsArray[jumlahMahasiswa++] = mahasiswaBaru;

            System.out.println("[SUKSES] Mahasiswa '" + nama + "' berhasil ditambahkan.");
        }

        System.out.println("\n[SUKSES] Total " + jumlahTambahMahasiswa + " mahasiswa berhasil ditambahkan.");
        System.out.println("Total mahasiswa saat ini: " + jumlahMahasiswa);
        printGaris();
    }

    String validasiNIM() {
        String nim;
        boolean nimValid = false;
        do {
            System.out.print("Masukkan NIM: ");
            nim = scan.nextLine().trim();
            if (nim.isEmpty()) {
                System.out.println("[ERROR] NIM tidak boleh kosong!");
                continue;
            }
            if (isNimExist(nim)) {
                System.out.println("[ERROR] NIM '" + nim + "' sudah terdaftar! Silakan gunakan NIM yang berbeda.");
            } else {
                nimValid = true;
            }
        } while (!nimValid);
        return nim;
    }
    boolean isNimExist(String nim) {
        for (int i = 0; i < jumlahMahasiswa; i++) {
            if (mhsArray[i].getNim().equalsIgnoreCase(nim)) {
                return true;
            }
        }
        return false;
    }

    float validasiIPK(){
        float ipk = -1.0f;
        while (ipk < 0.0f || ipk > 4.0f) {
            System.out.print("Masukkan IPK (0.00 - 4.00, gunakan titik sebagai desimal): ");
            if (scan.hasNextFloat()) {
                ipk = scan.nextFloat();
                if (ipk >= 0.0f && ipk <= 4.0f) {
                    break;
                } else {
                    System.out.println("[ERROR] IPK harus berada dalam rentang 0.00 hingga 4.00. Silakan coba lagi.");
                }
            } else {
                System.out.println("[ERROR] Input tidak valid. Pastikan Anda memasukkan angka desimal (float) dan menggunakan titik (.). Silakan coba lagi.");
                scan.next();
            }
        }
        return ipk;
    }

    void cariMahasiswaByNIM(){
        printGaris();
        System.out.println("CARI DATA MAHASISWA BERDASARKAN NIM");

        if (jumlahMahasiswa == 0) {
            System.out.println("[INFO] Daftar mahasiswa kosong. Tidak ada yang bisa dicari.");
            printGaris();
            return;
        }

        System.out.print("Masukkan NIM Mahasiswa yang dicari: ");
        String nimCari = scan.nextLine();

        Mahasiswa foundMhs = null;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            if (mhsArray[i].getNim().equalsIgnoreCase(nimCari)) {
                foundMhs = mhsArray[i];
                break;
            }
        }

        printGaris();
        if (foundMhs != null) {
            System.out.println("[SUKSES] Mahasiswa dengan NIM " + nimCari + " ditemukan!");
            foundMhs.infoSingkat();
            if (foundMhs.getDosenWali() != null) {
                System.out.println("Dosen Wali : " + foundMhs.getDosenWali().nama);
            } else {
                System.out.println("Dosen Wali : Belum Ditetapkan");
            }
        } else {
            System.out.println("[INFO] Maaf, Mahasiswa dengan NIM " + nimCari + " TIDAK DITEMUKAN.");
        }
        printGaris();
    }
    void menuKelolaKRS() {
        if (jumlahMahasiswa == 0) {
            System.out.println("[INFO] Belum ada data mahasiswa. Silakan tambah mahasiswa terlebih dahulu.");
            return;
        }
        int pilihan;
        do {
            printGaris();
            System.out.println("KELOLA KRS MAHASISWA");
            printGaris();
            System.out.println("1. Tambah Mata Kuliah ke KRS");
            System.out.println("2. Hapus Mata Kuliah dari KRS");
            System.out.println("3. Lihat KRS Mahasiswa");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilihan: ");
            pilihan = scan.nextInt();
            scan.nextLine();
            switch (pilihan) {
                case 1:
                    tambahMataKuliahKeKRS();
                    break;
                case 2:
                    hapusMataKuliahDariKRS();
                    break;
                case 3:
                    lihatKRSMahasiswa();
                    break;
                case 0:
                    System.out.println("Kembali ke menu utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 0-3.");
            }
            if (pilihan != 0) {
                System.out.println("\nTekan Enter untuk melanjutkan...");
                scan.nextLine();
            }
        } while (pilihan != 0);
    }
    int validasiSKS() {
        int sks = -1;
        while (sks < 1 || sks > 6) {
            System.out.print("Masukkan SKS (1-6): ");
            if (!scan.hasNextInt()) {
                System.out.println("[ERROR] SKS harus berupa angka antara 1-6!");
                scan.next();
                continue;
            }
            sks = scan.nextInt();
            scan.nextLine();
            if (sks < 1 || sks > 6) {
                System.out.println("[ERROR] SKS harus berada dalam rentang 1-6!");
            }
        }
        return sks;
    }
    void tambahMataKuliahKeKRS() {
        printGaris();
        System.out.println("TAMBAH MATA KULIAH KE KRS");

        Mahasiswa mhs = pilihMahasiswa();
        if (mhs == null) return;

        System.out.println("\nMasukkan data mata kuliah:");

        String kode = validasiKodeMataKuliah(mhs);

        System.out.print("Masukkan Nama Mata Kuliah: ");
        String nama = scan.nextLine();

        int sks = validasiSKS();

        try {
            MataKuliah mk = new MataKuliah();
            mk.setKode_matkul(kode);
            mk.setNama_mk(nama);
            mk.setSks(sks);
            mhs.tambahMataKuliah(mk);
            System.out.println("\n[SUKSES] Mata kuliah berhasil ditambahkan ke KRS!");

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    void hapusMataKuliahDariKRS() {
        printGaris();
        System.out.println("HAPUS MATA KULIAH DARI KRS");

        Mahasiswa mhs = pilihMahasiswa();
        if (mhs == null) return;

        if (mhs.getKrs().isEmpty()) {
            System.out.println("[INFO] KRS mahasiswa " + mhs.getNama() + " kosong.");
            return;
        }

        System.out.println("\nKRS Mahasiswa " + mhs.getNama() + ":");
        mhs.tampilKRS();

        System.out.print("Masukkan Kode Mata Kuliah yang akan dihapus: ");
        String kodeHapus = scan.nextLine();

        try {
            mhs.hapusMataKuliah(kodeHapus);
            System.out.println("[SUKSES] Mata kuliah berhasil dihapus dari KRS!");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    String validasiKodeMataKuliah(Mahasiswa mhs) {
        String kode;
        boolean kodeValid = false;
        do {
            System.out.print("Masukkan Kode Mata Kuliah: ");
            kode = scan.nextLine().trim();
            if (kode.isEmpty()) {
                System.out.println("[ERROR] Kode mata kuliah tidak boleh kosong!");
                continue;
            }
            boolean duplikat = false;
            for (MataKuliah mk : mhs.getKrs()) {
                if (mk.getKode_Matkul().equalsIgnoreCase(kode)) {
                    System.out.println("[ERROR] Kode mata kuliah '" + kode + "' sudah ada di KRS mahasiswa ini!");
                    duplikat = true;
                    break;
                }
            }
            if (!duplikat) {
                kodeValid = true;
            }

        } while (!kodeValid);
        return kode;
    }

    void lihatKRSMahasiswa() {
        printGaris();
        System.out.println("LIHAT KRS MAHASISWA");

        Mahasiswa mhs = pilihMahasiswa();
        if (mhs == null) return;

        mhs.tampilKRS();
    }
    Mahasiswa pilihMahasiswa() {
        System.out.println("\nDaftar Mahasiswa:");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println((i + 1) + ". " + mhsArray[i].getNim() + " - " + mhsArray[i].getNama());
        }

        System.out.print("Pilih nomor mahasiswa (1-" + jumlahMahasiswa + "): ");
        if (!scan.hasNextInt()) {
            System.out.println("[ERROR] Input harus berupa angka!");
            scan.next();
            return null;
        }

        int pilihan = scan.nextInt();
        scan.nextLine();

        if (pilihan < 1 || pilihan > jumlahMahasiswa) {
            System.out.println("[ERROR] Pilihan tidak valid!");
            return null;
        }

        return mhsArray[pilihan - 1];
    }

}