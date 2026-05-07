import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

public class NotesWindow {

   
    private JFrame frame;

    
    private JList<Note> noteList;
    private DefaultListModel<Note> listModel;

   
    private JTextField titleBox;
    private JTextArea contentBox;

    
    private JButton newButton;
    private JButton saveButton;
    private JButton deleteButton;
    private JButton clearButton;

    
    private ArrayList<Note> allNotes;

   
    private NoteFileManager fileManager;

    
    private int selectedIndex = -1;

    public NotesWindow() {

       
        fileManager = new NoteFileManager();
        allNotes = fileManager.loadAllNotes();

       
        frame = new JFrame("Med Study Assistant - My Notes");
        frame.setSize(800, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(240, 248, 255));

      
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(0, 102, 153));
        topPanel.setPreferredSize(new Dimension(800, 50));

        JLabel appTitle = new JLabel("Med Study Assistant - Notes");
        appTitle.setFont(new Font("Arial", Font.BOLD, 18));
        appTitle.setForeground(Color.WHITE);
        topPanel.add(appTitle);

        
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BorderLayout());
        leftPanel.setPreferredSize(new Dimension(220, 500));
        leftPanel.setBackground(new Color(220, 237, 250));

        JLabel listLabel = new JLabel("  My Notes");
        listLabel.setFont(new Font("Arial", Font.BOLD, 14));
        listLabel.setForeground(new Color(0, 80, 130));

       
        listModel = new DefaultListModel<Note>();

        
        for (int i = 0; i < allNotes.size(); i++) {
            listModel.addElement(allNotes.get(i));
        }

        noteList = new JList<Note>(listModel);
        noteList.setFont(new Font("Arial", Font.PLAIN, 13));
        noteList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        noteList.setBackground(new Color(235, 245, 255));

        
        noteList.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    showSelectedNote();
                }
            }
        });

        JScrollPane listScroll = new JScrollPane(noteList);

        leftPanel.add(listLabel, BorderLayout.NORTH);
        leftPanel.add(listScroll, BorderLayout.CENTER);

        
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BorderLayout(5, 5));
        rightPanel.setBackground(new Color(240, 248, 255));

        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(new Color(240, 248, 255));

        JLabel titleLabel = new JLabel("Note Title:");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));

        titleBox = new JTextField(35);
        titleBox.setFont(new Font("Arial", Font.PLAIN, 13));

        titlePanel.add(titleLabel);
        titlePanel.add(titleBox);

        
        JLabel contentLabel = new JLabel("  Note Content:");
        contentLabel.setFont(new Font("Arial", Font.BOLD, 13));

        contentBox = new JTextArea();
        contentBox.setFont(new Font("Arial", Font.PLAIN, 13));
        contentBox.setLineWrap(true);
        contentBox.setWrapStyleWord(true);
        contentBox.setBackground(new Color(255, 255, 255));

        JScrollPane contentScroll = new JScrollPane(contentBox);
        contentScroll.setPreferredSize(new Dimension(500, 350));

        rightPanel.add(titlePanel, BorderLayout.NORTH);
        rightPanel.add(contentLabel, BorderLayout.CENTER);
        rightPanel.add(contentScroll, BorderLayout.SOUTH);

        
        rightPanel.setLayout(new BorderLayout(5, 5));
        rightPanel.add(titlePanel, BorderLayout.NORTH);

        JPanel contentWrapper = new JPanel(new BorderLayout());
        contentWrapper.setBackground(new Color(240, 248, 255));
        contentWrapper.add(contentLabel, BorderLayout.NORTH);
        contentWrapper.add(contentScroll, BorderLayout.CENTER);

        rightPanel.add(contentWrapper, BorderLayout.CENTER);

        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(new Color(210, 232, 248));

        newButton    = new JButton("New Note");
        saveButton   = new JButton("Save Note");
        deleteButton = new JButton("Delete Note");
        clearButton  = new JButton("Clear");

       
        styleButton(newButton,    new Color(34, 139, 34));
        styleButton(saveButton,   new Color(0, 102, 204));
        styleButton(deleteButton, new Color(180, 30, 30));
        styleButton(clearButton,  new Color(120, 120, 120));

        newButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearInputs();
                selectedIndex = -1;
                noteList.clearSelection();
                titleBox.requestFocus();
            }
        });

        
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveNote();
            }
        });

        
        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteNote();
            }
        });

        
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearInputs();
                selectedIndex = -1;
                noteList.clearSelection();
            }
        });

        bottomPanel.add(newButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(deleteButton);
        bottomPanel.add(clearButton);

       
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(leftPanel, BorderLayout.WEST);
        frame.add(rightPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null);
    }

    
    public void styleButton(JButton button, Color color) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setPreferredSize(new Dimension(120, 35));
        button.setFocusPainted(false);
    }

    
    public void showSelectedNote() {

        int index = noteList.getSelectedIndex();

        if (index >= 0 && index < allNotes.size()) {
            selectedIndex = index;
            Note selected = allNotes.get(index);
            titleBox.setText(selected.getTitle());
            contentBox.setText(selected.getContent());
        }
    }

    
    public void saveNote() {

        String title   = titleBox.getText().trim();
        String content = contentBox.getText().trim();

       
        if (title.equals("")) {
            JOptionPane.showMessageDialog(frame,
                    "Please enter a title for your note.",
                    "Empty Title",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (content.equals("")) {
            JOptionPane.showMessageDialog(frame,
                    "Please write something in the note content.",
                    "Empty Content",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedIndex == -1) {

           
            Note newNote = new Note(title, content);
            allNotes.add(newNote);
            listModel.addElement(newNote);

            JOptionPane.showMessageDialog(frame,
                    "Note saved successfully!",
                    "Saved",
                    JOptionPane.INFORMATION_MESSAGE);

        } else {

            
            Note existingNote = allNotes.get(selectedIndex);
            existingNote.setTitle(title);
            existingNote.setContent(content);

            
            listModel.set(selectedIndex, existingNote);

            JOptionPane.showMessageDialog(frame,
                    "Note updated successfully!",
                    "Updated",
                    JOptionPane.INFORMATION_MESSAGE);
        }

       
        fileManager.saveAllNotes(allNotes);
    }

   
    public void deleteNote() {

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(frame,
                    "Please select a note to delete.",
                    "No Note Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        
        int answer = JOptionPane.showConfirmDialog(frame,
                "Are you sure you want to delete this note?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (answer == JOptionPane.YES_OPTION) {

            allNotes.remove(selectedIndex);
            listModel.remove(selectedIndex);

            clearInputs();
            selectedIndex = -1;

            
            fileManager.saveAllNotes(allNotes);

            JOptionPane.showMessageDialog(frame,
                    "Note deleted.",
                    "Deleted",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

   
    public void clearInputs() {
        titleBox.setText("");
        contentBox.setText("");
    }

    
    public void show() {
        frame.setVisible(true);
    }

}
