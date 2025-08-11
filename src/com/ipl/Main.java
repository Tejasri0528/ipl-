package com.ipl;

import java.util.ArrayList;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PlayerManager manager = new PlayerManager();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- IPL Player Management ---");
            System.out.println("1) Add Player");
            System.out.println("2) View All Players");
            System.out.println("3) Update Player by ID");
            System.out.println("4) Delete Player by ID");
            System.out.println("5) Search Player by ID");
            System.out.println("0) Exit");
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = readInt(sc);
                    System.out.print("Team: ");
                    String team = sc.nextLine();
                    System.out.print("Role (Batsman/Bowler/Allrounder/Wicketkeeper): ");
                    String role = sc.nextLine();
                    Player p = manager.addPlayer(name, age, team, role);
                    System.out.println("Player added with ID " + p.getId());
                    break;
                case 2:
                    manager.viewAllPlayers();
                    break;
                case 3:
                    System.out.print("Enter Player ID to update: ");
                    int uid = readInt(sc);
                    Optional<Player> opt = manager.findById(uid);
                    if (opt.isPresent()) {
                        Player existing = opt.get();
                        System.out.println("Leave blank to keep current value.");
                        System.out.println("Current name: " + existing.getName());
                        System.out.print("New name: ");
                        String nname = sc.nextLine();
                        if (!nname.isBlank()) existing.setName(nname);
                        System.out.println("Current age: " + existing.getAge());
                        System.out.print("New age (enter for no change): ");
                        String sages = sc.nextLine();
                        if (!sages.isBlank()) {
                            try { existing.setAge(Integer.parseInt(sages)); } catch (NumberFormatException e) { System.out.println("Invalid age input. Keeping old value."); }
                        }
                        System.out.println("Current team: " + existing.getTeam());
                        System.out.print("New team: ");
                        String nteam = sc.nextLine();
                        if (!nteam.isBlank()) existing.setTeam(nteam);
                        System.out.println("Current role: " + existing.getRole());
                        System.out.print("New role: ");
                        String nrole = sc.nextLine();
                        if (!nrole.isBlank()) existing.setRole(nrole);
                        System.out.println("Player updated.");
                    } else {
                        System.out.println("Player with ID " + uid + " not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter Player ID to delete: ");
                    int did = readInt(sc);
                    boolean removed = manager.deleteById(did);
                    if (removed) System.out.println("Player deleted."); else System.out.println("Player not found.");
                    break;
                case 5:
                    System.out.print("Enter Player ID to search: ");
                    int sid = readInt(sc);
                    Optional<Player> found = manager.findById(sid);
                    if (found.isPresent()) System.out.println(found.get()); else System.out.println("Player not found.");
                    break;
                case 0:
                    System.out.println("Exiting... goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid integer: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }
}

class Player {
    private final int id;
    private String name;
    private int age;
    private String team;
    private String role;

    Player(int id, String name, int age, String team, String role) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.team = team;
        this.role = role;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Team: %s | Role: %s", id, name, age, team, role);
    }
}

class PlayerManager {
    private final ArrayList<Player> players = new ArrayList<>();
    private int nextId = 1;

    public Player addPlayer(String name, int age, String team, String role) {
        Player p = new Player(nextId++, name, age, team, role);
        players.add(p);
        return p;
    }

    public void viewAllPlayers() {
        if (players.isEmpty()) {
            System.out.println("No players found.");
            return;
        }
        System.out.println("\n-- Players List --");
        for (Player p : players) System.out.println(p);
    }

    public Optional<Player> findById(int id) {
        return players.stream().filter(p -> p.getId() == id).findFirst();
    }

    public boolean deleteById(int id) {
        Optional<Player> opt = findById(id);
        if (opt.isPresent()) { players.remove(opt.get()); return true; }
        return false;
    }
}

/*
Eclipse setup instructions:
1. Open Eclipse -> File > New > Java Project. Name it `IPLPlayerManagement`.
2. Create a package: Right-click `src` > New > Package > enter `com.ipl`.
3. Right-click the package > New > Class > Name: `Main` (with `public static void main(String[] args)` checked).
4. Replace the generated Main.java with the whole content of this file.
5. Run: Right-click Main.java > Run As > Java Application.

Notes & next steps:
- This is an in-memory console app (data lost on exit). If you want persistence, I can add file-based (CSV/JSON) save-load or use a simple SQLite DB.
- I can split classes into separate files (Player.java, PlayerManager.java, Main.java) if you'd prefer the standard layout.
*/
