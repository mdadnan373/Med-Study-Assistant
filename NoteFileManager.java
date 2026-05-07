import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class NoteFileManager {

    
    private String fileName = "notes.txt";

    
    public void saveAllNotes(ArrayList<Note> noteList) {

        try {

            FileWriter fw = new FileWriter(fileName, false); 
            BufferedWriter bw = new BufferedWriter(fw);

           
            for (int i = 0; i < noteList.size(); i++) {

                Note currentNote = noteList.get(i);

                
                bw.write("---TITLE---");
                bw.newLine();
                bw.write(currentNote.getTitle());
                bw.newLine();
                bw.write("---CONTENT---");
                bw.newLine();
                bw.write(currentNote.getContent());
                bw.newLine();
                bw.write("---END---");
                bw.newLine();
            }

            bw.close();
            fw.close();

        } catch (Exception e) {
            System.out.println("Error saving notes: " + e.getMessage());
        }
    }

   
    public ArrayList<Note> loadAllNotes() {

        ArrayList<Note> noteList = new ArrayList<Note>();

        
        File file = new File(fileName);
        if (!file.exists()) {
            return noteList; 
        }

        try {

            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;
            String title = "";
            String content = "";
            boolean readingContent = false;

            while ((line = br.readLine()) != null) {

                if (line.equals("---TITLE---")) {
                    
                    title = br.readLine();
                    readingContent = false;

                } else if (line.equals("---CONTENT---")) {
                  
                    content = "";
                    readingContent = true;

                } else if (line.equals("---END---")) {
                    
                    Note note = new Note(title, content);
                    noteList.add(note);
                    readingContent = false;

                } else if (readingContent) {
                   
                    if (content.equals("")) {
                        content = line;
                    } else {
                        content = content + "\n" + line;
                    }
                }
            }

            br.close();
            fr.close();

        } catch (Exception e) {
            System.out.println("Error loading notes: " + e.getMessage());
        }

        return noteList;
    }

}
