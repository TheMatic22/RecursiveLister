import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {
    private JTextArea fileArea;
    private JButton loadButton;
    private JButton quitButton;
    private  JButton startButton;

    public RecursiveLister() {
        setTitle("Recursive File Lister");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        JLabel titleLabel = new JLabel("File Lister", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10,10,0,10));
        add(titleLabel, BorderLayout.NORTH);

        fileArea = new JTextArea(25,70);
        fileArea.setEditable(false);
        fileArea.setFont(new Font("TimesNewRoman", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(fileArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0,10,0,10));
        add(scrollPane, BorderLayout.CENTER);

        startButton = new JButton("Start");
        quitButton = new JButton("Quit");
        startButton.addActionListener(e -> chooseAndList());
        quitButton.addActionListener(e -> System.exit(0));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
    }
    private void chooseAndList()
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION)
        {
            File chosen = chooser.getSelectedFile();
            fileArea.setText("");
            listFiles(chosen);
            fileArea.setCaretPosition(0);
        }
    }
    private void listFiles(File current)
    {
        if (current.isFile())
        {
            fileArea.append(current.getAbsolutePath() + "\n");
            return;
        }

        File[] children = current.listFiles();
        if (children == null)
        {
            fileArea.append("[Cannot open: " + current.getAbsolutePath() + "]\n");
            return;
        }

        for (File child : children)
        {
            listFiles(child);
        }
    }
    public static void main(String[] args)
    {
        try
        {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (Exception ex)
        {

        }
        SwingUtilities.invokeLater(() -> new RecursiveLister().setVisible(true));
    }

}