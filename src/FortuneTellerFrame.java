import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JTextArea fortuneDisplay;
    private JButton readFortuneButton;
    private JButton quitButton;

    private ArrayList<String> fortunes;
    private int lastFortuneIndex = -1;
    private Random random;

    private Font titleFont;
    private Font buttonFont;
    private Font fortuneFont;

    public FortuneTellerFrame() {
        random = new Random();
        initializeFortunes();
        createFonts();

        setTitle("Mystic Fortune Teller");
        setupFrameSize();

        createComponents();

        setResizable(true);
    }

    /**
     * list of fortunes
     */
    private void initializeFortunes() {
        fortunes = new ArrayList<>();
        fortunes.add("You will find a $20 bill in your old jeans pocket.");
        fortunes.add("A mysterious stranger will bring you coffee tomorrow.");
        fortunes.add("All the effort you are making will ultimately pay off.");
        fortunes.add("You will soon discover that your cat has been plotting against you all along.");
        fortunes.add("A typo in your email will lead to an unexpected promotion.");
        fortunes.add("Your future holds an unlimited supply of perfectly ripe avocados.");
        fortunes.add("Be careful who you trust. Salt and sugar look the same.");
        fortunes.add("Something exciting will happen on Thursday");
        fortunes.add("Your next sneeze will be perfectly timed to avoid an awkward conversation.");
        fortunes.add("You will become internet famous for exactly 15 minutes, as predicted.");
        fortunes.add("A squirrel will judge you, but ultimately show mercy.");
        fortunes.add("Your future self will thank you for reading this fortune.");
    }


    private void createFonts() {
        titleFont = new Font("Serif", Font.BOLD, 48);
        buttonFont = new Font("SansSerif", Font.BOLD, 16);
        fortuneFont = new Font("Monospaced", Font.PLAIN, 14);
    }


    private void setupFrameSize() {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension screenSize = toolkit.getScreenSize();

        int width = (int) (screenSize.width * 0.75);
        int height = (int) (screenSize.height * 0.75);

        setSize(width, height);

        // Center the frame
        int x = (screenSize.width - width) / 2;
        int y = (screenSize.height - height) / 2;
        setLocation(x, y);
    }

    private void createComponents() {
        setLayout(new BorderLayout(10, 10));

        // top panel
        add(createTopPanel(), BorderLayout.NORTH);

        // middle panel
        add(createMiddlePanel(), BorderLayout.CENTER);

        // bottom panel
        add(createBottomPanel(), BorderLayout.SOUTH);
    }

    /**
     * title and image
     */
    private JPanel createTopPanel() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(75, 0, 130)); // Indigo background
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // image icon
        ImageIcon icon = createFortuneIcon();

        JLabel titleLabel = new JLabel("🔮 Fortune Teller 🔮", icon, JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setVerticalTextPosition(JLabel.BOTTOM);
        titleLabel.setHorizontalTextPosition(JLabel.CENTER);

        topPanel.add(titleLabel);

        return topPanel;
    }

    private ImageIcon createFortuneIcon() {
        int size = 100;
        java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(
                size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        GradientPaint gradient = new GradientPaint(
                0, 0, new Color(200, 200, 255),
                size, size, new Color(100, 100, 200));
        g2d.setPaint(gradient);
        g2d.fillOval(10, 10, 80, 80);

        g2d.setColor(new Color(255, 255, 255, 150));
        g2d.fillOval(25, 20, 30, 30);

        g2d.dispose();

        return new ImageIcon(image);
    }

    private JPanel createMiddlePanel() {
        JPanel middlePanel = new JPanel(new BorderLayout());
        middlePanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        fortuneDisplay = new JTextArea();
        fortuneDisplay.setFont(fortuneFont);
        fortuneDisplay.setEditable(false);
        fortuneDisplay.setLineWrap(true);
        fortuneDisplay.setWrapStyleWord(true);
        fortuneDisplay.setBackground(new Color(255, 255, 230)); // Light yellow
        fortuneDisplay.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(fortuneDisplay);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        middlePanel.add(scrollPane, BorderLayout.CENTER);

        return middlePanel;
    }

    private JPanel createBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        readFortuneButton = new JButton("Read My Fortune!");
        readFortuneButton.setFont(buttonFont);
        readFortuneButton.setBackground(new Color(75, 0, 130));
        readFortuneButton.setForeground(Color.WHITE);
        readFortuneButton.setFocusPainted(false);
        readFortuneButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        readFortuneButton.addActionListener(e -> readFortune());

        quitButton = new JButton("Quit");
        quitButton.setFont(buttonFont);
        quitButton.setBackground(new Color(139, 0, 0));
        quitButton.setForeground(Color.WHITE);
        quitButton.setFocusPainted(false);
        quitButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        quitButton.addActionListener(e -> System.exit(0));

        bottomPanel.add(readFortuneButton);
        bottomPanel.add(quitButton);

        return bottomPanel;
    }

    private void readFortune() {
        int newIndex;

        do {
            newIndex = random.nextInt(fortunes.size());
        } while (newIndex == lastFortuneIndex && fortunes.size() > 1);

        lastFortuneIndex = newIndex;

        String fortune = fortunes.get(newIndex);

        if (fortuneDisplay.getText().length() > 0) {
            fortuneDisplay.append("\n");
        }

        fortuneDisplay.append("🌟 " + fortune + "\n");

        fortuneDisplay.setCaretPosition(fortuneDisplay.getDocument().getLength());
    }
}