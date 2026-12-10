import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class DataSaver {
    public static void main() {
        Scanner in = new Scanner(System.in);
        String fName = "";
        String lName = "";
        String ID = "";
        String email = "";
        int YOB = 0;
        String csvRec = "";
        boolean done = false;
        ArrayList<String> recs = new ArrayList<>();

        do {
            fName = SafeInput.getNonZeroLenString(in, "Enter first name");
            lName = SafeInput.getNonZeroLenString(in, "Enter last name");
            ID = SafeInput.getNonZeroLenString(in, "Enter ID");
            email = SafeInput.getNonZeroLenString(in, "Enter email");
            YOB = SafeInput.getRangedInt(in, "Enter year of birth", 1000, 3000);

            csvRec = fName + " " + lName + " " + ID + " " + email + " " + YOB;
            recs.add(csvRec);
            done = SafeInput.getYNConfirm(in, "Are you done?");
        } while (!done);

        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\data.csv");

        try {
            OutputStream out =
                    new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer =
                    new BufferedWriter(new OutputStreamWriter(out));

            for (String rec : recs) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }


    }
}