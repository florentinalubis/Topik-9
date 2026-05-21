import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // IMPLEMENTASI SET
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // data dobel

        // =========================
        // IMPLEMENTASI LIST
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // =========================
        // IMPLEMENTASI MAP
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // =========================
        // OUTPUT
        // =========================

        // Print ukuran Set
        System.out.println("Jumlah Registered ID: " + registeredID.size());

        // Print isi loginHistory
        System.out.println("\nLogin History:");
        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Ambil Job berdasarkan ID
        System.out.println("\nJob dari ID A02: " + memberJob.get("A02"));
    }
}