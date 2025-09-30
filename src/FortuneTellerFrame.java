import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private final ArrayList<String> fortunes = new ArrayList<>();
    private final JTextArea fortuneArea = new JTextArea(10, 40);
    private int lastIndex = -1;
    private final Random rand = new Random();

    public FortuneTellerFrame() {
        setTitle("Fortune Teller");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Set frame size and center it using Toolkit
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();
        int width = screenSize.width * 3 / 4;
        int height = screenSize.height * 3 / 4;
        setSize(width, height);
        setLocationRelativeTo(null); // Center

        // Build and add panels
        add(createTopPanel(), BorderLayout.NORTH);
        add(createMiddlePanel(), BorderLayout.CENTER);
        add(createBottomPanel(), BorderLayout.SOUTH);

        // Load fortunes
        loadFortunes();
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel();

        // Load image from classpath
        ImageIcon icon = null;
        try {
            icon = new ImageIcon(getClass().getResource("/fortune.png"));
        } catch (Exception e) {
            System.err.println("Image not found! Make sure 'fortune.png' is in /src folder.");
        }

        JLabel label = new JLabel("Fortune Teller", icon, JLabel.CENTER);
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);
        label.setFont(new Font("Serif", Font.BOLD, 48));
        panel.add(label);

        return panel;
    }

    private JScrollPane createMiddlePanel() {
        fortuneArea.setEditable(false);
        fortuneArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        JScrollPane scrollPane = new JScrollPane(fortuneArea);
        return scrollPane;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel();

        JButton readButton = new JButton("Read My Fortune!");
        readButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        readButton.addActionListener(e -> showRandomFortune());

        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 16));
        quitButton.addActionListener(e -> System.exit(0));

        panel.add(readButton);
        panel.add(quitButton);

        return panel;
    }

    private void loadFortunes() {
        fortunes.add("You will discover a bug that solves itself.");
        fortunes.add("Today is a good day to commit your code.");
        fortunes.add("Your next coffee will be surprisingly satisfying.");
        fortunes.add("Avoid semicolons. They're watching you.");
        fortunes.add("Your IDE has missed you.");
        fortunes.add("Someone will send you a meme about Java.");
        fortunes.add("Your variable names will finally make sense.");
        fortunes.add("Beware of the null pointer in your path.");
        fortunes.add("Happiness is one try-catch block away.");
        fortunes.add("The universe approves your indentation.");
        fortunes.add("You will ace your next lab.");
        fortunes.add("Don't trust the fortune cookie. Trust your code.");
    }

    private void showRandomFortune() {
        if (fortunes.isEmpty()) return;

        int index;
        do {
            index = rand.nextInt(fortunes.size());
        } while (index == lastIndex);

        lastIndex = index;
        String fortune = fortunes.get(index);
        fortuneArea.append(fortune + "\n");
    }
}
