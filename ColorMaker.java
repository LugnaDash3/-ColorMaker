import java.awt.*;
import java.awt.event.*;

public class ColorMaker extends Frame implements AdjustmentListener, ActionListener {

    Scrollbar[] bars = new Scrollbar[12];      
    Label[] labels = new Label[12];
    Label[] vals = new Label[12];

    String[] colorNames = {
        "Red", "Green", "Blue", "Cyan", "Magenta", "Yellow",
        "Orange", "Purple", "Pink", "Brown", "Gray",
        "Teal"                     
    };

    Color[] labelColors = {
        Color.red, Color.green, Color.blue, Color.cyan, Color.magenta, Color.yellow,
        Color.orange, new Color(128, 0, 128), Color.pink, new Color(165, 42, 42), Color.gray,
        new Color(0, 128, 128)     
    };

    Label titleLabel;
    Panel colorPanel;
    Button resetBtn;

    public ColorMaker() {

        setTitle("Color Maker - Horizontal UI");
        setSize(1250, 700);     
        setLayout(null);
        setBackground(new Color(240, 245, 255));

        
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width - getWidth()) / 2, (d.height - getHeight()) / 2);

        
        titleLabel = new Label("Preview Color", Label.CENTER);
        titleLabel.setBounds(250, 50, 750, 40);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.white);
        titleLabel.setBackground(Color.black);
        add(titleLabel);

        
        resetBtn = new Button("Reset");
        resetBtn.setBounds(580, 110, 100, 35);
        resetBtn.setBackground(new Color(255, 210, 120));
        resetBtn.setFont(new Font("Arial", Font.BOLD, 14));
        resetBtn.addActionListener(this);
        add(resetBtn);

        
        int xStart = 40;
        int yRow1 = 180;
        int yRow2 = 260;

        int w = 150;
        int h = 25;
        int gap = 180;

        for (int i = 0; i < 12; i++) {

            bars[i] = new Scrollbar(Scrollbar.HORIZONTAL, 0, 1, 0, 256);
            labels[i] = new Label(colorNames[i], Label.CENTER);
            vals[i] = new Label("0", Label.CENTER);

            labels[i].setFont(new Font("Arial", Font.BOLD, 13));
            labels[i].setForeground(labelColors[i]);
            vals[i].setFont(new Font("Arial", Font.BOLD, 12));

            int currentX = xStart + (i % 6) * gap;
            int currentY = (i < 6 ? yRow1 : yRow2);

            labels[i].setBounds(currentX, currentY - 25, w, 20);
            bars[i].setBounds(currentX, currentY, w, h);
            vals[i].setBounds(currentX, currentY + 30, w, 20);

            add(labels[i]);
            add(bars[i]);
            add(vals[i]);

            bars[i].addAdjustmentListener(this);
        }

        
        colorPanel = new Panel();
        colorPanel.setBounds(250, 350, 750, 250);
        colorPanel.setBackground(Color.black);
        add(colorPanel);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { System.exit(0); }
        });

        setVisible(true);
    }


    public void adjustmentValueChanged(AdjustmentEvent e) {

        int r = bars[0].getValue();
        int g = bars[1].getValue();
        int b = bars[2].getValue();

        int c = bars[3].getValue();
        int m = bars[4].getValue();
        int y = bars[5].getValue();

        int o = bars[6].getValue();
        int p = bars[7].getValue();
        int pi = bars[8].getValue();
        int br = bars[9].getValue();
        int gr = bars[10].getValue();
        int t = bars[11].getValue();   

        for (int i = 0; i < 12; i++) vals[i].setText("" + bars[i].getValue());

        
        int R = r + c + (int)(p * 0.5) + (int)(pi * 1.0) + (int)(o * 1.0) +
                (int)(br * 0.65) + (int)(gr * 0.5) + (int)(t * 0.1);

        int G = g + y + (int)(pi * 0.4) + (int)(o * 0.65) + (int)(br * 0.26) +
                (int)(gr * 0.5) + (int)(t * 0.8);  

        int B = b + m + (int)(p * 0.5) + (int)(pi * 0.7) + (int)(br * 0.26) +
                (int)(gr * 0.5) + (int)(t * 0.8);  

        
        R = Math.min(255, R);
        G = Math.min(255, G);
        B = Math.min(255, B);

        colorPanel.setBackground(new Color(R, G, B));
    }

    
    public void actionPerformed(ActionEvent e) {

        for (Scrollbar s : bars) s.setValue(0);
        for (Label v : vals) v.setText("0");

        colorPanel.setBackground(Color.black);
    }

    public static void main(String[] args) {
        new ColorMaker();
    }
}
