import javax.swing.*;
import java.awt.*;
import java.io.*;

public class NotepadApp extends JFrame {
    private JTextArea textArea;

    public NotepadApp() {
        setTitle("Notepad Bonus - Materi Stream");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");

        itemSave.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try (FileOutputStream fos = new FileOutputStream(file)) {
                    byte[] data = textArea.getText().getBytes();
                    fos.write(data);
                    JOptionPane.showMessageDialog(this, "File Berhasil Disimpan!");
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        itemOpen.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                try (FileInputStream fis = new FileInputStream(file)) {
                    textArea.setText("");
                    int data;
                    while ((data = fis.read()) != -1) {
                        textArea.append(String.valueOf((char) data));
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });

        menuFile.add(itemOpen);
        menuFile.add(itemSave);
        menuBar.add(menuFile);
        setJMenuBar(menuBar);
    }
}