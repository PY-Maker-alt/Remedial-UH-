import java.util.ArrayList;
import java.util.Scanner;

public class Perpustakaan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<String> buku = new ArrayList<>();
        buku.add("buku menjadi ganteng seperti atalah");
        buku.add("buku menjadi kaya dalam 1 detik");
        buku.add("buku cara makan");
        buku.add("buku cara buka tutup botol");
        buku.add("buku cara mminum");

        // status false = tersedia, true = dipinjam
        ArrayList<Boolean> dipinjam = new ArrayList<>();
        for (int i = 0; i < buku.size(); i++)
            dipinjam.add(false);

        boolean running = true;

        while (running) {
            System.out.println("\n=== Aplikasi Perpustakaan ===");
            System.out.println("1. Lihat Daftar Buku");
            System.out.println("2. Pinjem Buku");
            System.out.println("3. Kembaliin Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            String line = input.nextLine().trim();
            int pilih;
            try {
                pilih = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid — masukkan nomor (1-4).");
                continue;
            }

            switch (pilih) {
                case 1:
                    System.out.println("\n--- Daftar Buku ---");
                    for (int i = 0; i < buku.size(); i++) {
                        String status = dipinjam.get(i) ? " (Dipinjam)" : " (Tersedia)";
                        System.out.println((i + 1) + ". " + buku.get(i) + status);
                    }
                    break;

                case 2:
                    System.out.println("\n--- Pinjam Buku ---");
                    for (int i = 0; i < buku.size(); i++) {
                        String status = dipinjam.get(i) ? " (Dipinjam)" : " (Tersedia)";
                        System.out.println((i + 1) + ". " + buku.get(i) + status);
                    }
                    System.out.print("Pilih nomor buku yang ingin dipinjam: ");
                    String pinjamLine = input.nextLine().trim();
                    try {
                        int pinjam = Integer.parseInt(pinjamLine);
                        if (pinjam >= 1 && pinjam <= buku.size()) {
                            if (!dipinjam.get(pinjam - 1)) {
                                dipinjam.set(pinjam - 1, true);
                                System.out.println("Buku \"" + buku.get(pinjam - 1) + "\" berhasil dipinjam!");
                            } else {
                                System.out.println("Maaf, buku tersebut sudah dipinjam.");
                            }
                        } else {
                            System.out.println("Nomor buku tidak valid!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Input tidak valid — masukkan nomor buku.");
                    }
                    break;

                case 3:
                    System.out.println("\n--- Kembalikan Buku ---");
                    boolean adaDipinjam = false;
                    for (int i = 0; i < buku.size(); i++) {
                        if (dipinjam.get(i)) {
                            System.out.println((i + 1) + ". " + buku.get(i));
                            adaDipinjam = true;
                        }
                    }
                    if (!adaDipinjam) {
                        System.out.println("Tidak ada buku yang sedang dipinjam.");
                        break;
                    }
                    System.out.print("Pilih nomor buku yang ingin dikembalikan: ");
                    String balikLine = input.nextLine().trim();
                    try {
                        int balik = Integer.parseInt(balikLine);
                        if (balik >= 1 && balik <= buku.size()) {
                            if (dipinjam.get(balik - 1)) {
                                dipinjam.set(balik - 1, false);
                                System.out.println("Buku \"" + buku.get(balik - 1) + "\" berhasil dikembalikan!");
                            } else {
                                System.out.println("Buku tersebut tidak sedang dipinjam.");
                            }
                        } else {
                            System.out.println("Nomor buku tidak valid!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Input tidak valid — masukkan nomor buku.");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;

                default:
                    System.out.println("Menu tidak tersedia! Masukkan 1-4.");
            }
        }

        input.close();
    }
}
