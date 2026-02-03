/*
 * Sallai András, 2024-02-19
 * Copyright (c) 2024, Sallai András
 * Licenc: MIT
 * Refaktorálva: Ewemor Martin  2026.02.03 II-N
 */

// A fájl writer import
import java.io.FileWriter;
import java.io.IOException;
// A print wirter import:
import java.io.PrintWriter;

/*
 * A fájkezelő osztály
 */
public class Filehandler {

    public void writeCostToFile(Cost cost) {
        try {
            tryWriteCostToFile(cost);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public void tryWriteCostToFile(Cost cost) throws IOException {
        // Próba, hogy lefut-e.
        FileWriter fw = new FileWriter("adat.txt", true);
        fw.write(cost.delivery.toString());
        fw.write(":");
        fw.write(cost.business.toString());
        fw.write(":");
        fw.write(cost.repair.toString());
        fw.write("\n");
        fw.close();
    }

    private String genRow(Cost cost){
        StringBuilder sb = new StringBuilder();
        sb.append(cost.delivery.toString());
        sb.append(":");
        sb.append(cost.business.toString());
        sb.append(":");
        sb.append(cost.repair.toString());
        sb.append("\n");
        return sb.toString();   
    }
}
