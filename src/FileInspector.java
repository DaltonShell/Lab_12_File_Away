import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.CREATE;

public class FileInspector {
    static void main() {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";
        String[] words;
        int lineCnt = 0;
        int wordCnt = 0;
        int charCnt = 0;

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));

            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                InputStream in =
                        new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader =
                        new BufferedReader(new InputStreamReader(in));

                while (reader.ready()) {
                    rec = reader.readLine();
                    lineCnt++;
                    charCnt += rec.length();
                    words = rec.split(" ");
                    wordCnt += words.length;
                    System.out.printf("\nLine %4d. %-60s ", lineCnt, rec);
                }
                reader.close();
                System.out.println("\n\nData file read!");
                System.out.println("File name " + selectedFile.getName());
                System.out.println("Lines " + lineCnt);
                System.out.println("Words " + wordCnt);
                System.out.println("Characters " + charCnt);
            } else {
                System.out.println("No file selected!");
            }
        }
        catch (FileNotFoundException e){
            System.out.println("File not found!");
            e.printStackTrace();
        }
        catch (IOException e){
            e.printStackTrace();
        }


    }

}
