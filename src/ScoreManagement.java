import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class ScoreManagement {
    private static String FILE = "data/scoreboard.dat";

    public static void saveScore(String username, int score) {
        new Thread(() -> {
            try (PrintWriter pw = new PrintWriter(new FileWriter(FILE, true))) {
                String timestamp = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd,HH:mm:ss"));
                pw.println(username + "," + timestamp + "," + score);
            } catch (IOException e) {
                System.out.println("Error occured whlie score saving...");
            }
        }).start();
    }

    public static List<String> getTopScore() {
        List<String[]> scores = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(" , ");
                scores.add(parts);
            }
        } catch (IOException e) {
            System.out.println("Error...");
        }
        scores.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));

        List<String> top = new ArrayList<>();
        for (
                int i = 0; i < Math.min(10, scores.size()); i++) {
            top.add(scores.get(i)[0] + " : " + scores.get(i)[1]);
        }
        return top;
    }

    public static List<String[]> getHistory(String username) {
        List<String[]> history = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if(parts.length < 4)continue;
                String userPart  = parts[0].trim();
                String datePart  = parts[1].trim();
                String timePart  = parts[2].trim();
                String scorePart = parts[3].trim();
                if (userPart.equals(username.trim())) {
                    history.add(new String[]{datePart , timePart , scorePart});
                }
            }
        } catch (IOException e) {
            System.out.println("History read error");
        }
        return history;
    }

    public static List<String[]> getHighScores(int n) {
        List<String[]> all = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 4) continue;
                String user = parts[0];
                String date = parts[1];
                String time = parts[2];
                int scr = Integer.parseInt(parts[3]);
                all.add(new String[]{ user, date, time, String.valueOf(scr) });
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // Skorlara göre azalan sırala
        all.sort((a, b) -> Integer.parseInt(b[3]) - Integer.parseInt(a[3]));
        // En iyi n’ini al
        return all.size() > n ? all.subList(0, n) : all;
    }


}
