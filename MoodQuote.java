import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MoodQuote extends JFrame implements ActionListener {

    JLabel judul, deskripsi, sumber;
    JTextArea kutipan;
    JButton tombolBaru, tombolReset;

    String[] quotes = {
        "Jangan takut gagal, karena setiap kegagalan adalah pelajaran.",
        "Percayalah, usaha kecil hari ini bisa membawa perubahan besar.",
        "Tidak perlu menjadi sempurna, cukup terus berkembang.",
        "Kesuksesan dimulai dari keberanian untuk mencoba.",
        "Jangan menyerah hanya karena perjalanan terasa sulit.",
        "Berhenti membandingkan halaman pertama milikmu dengan halaman kesepuluh milik orang lain.",
        "Lelah itu wajar, berhenti sejenak itu perlu, yang tidak boleh adalah menyerah pada keadaan.",
        "Kamu lebih kuat dari yang kamu bayangkan.",
        "kata-kata mu begitu hebat, Tapi sholat mu selalu telat, Impianmu ingin terwujud, Tapi malas untuk bersujud."
    };

    public MoodQuote() {

        // Top-level Container
        setTitle("MoodQuote - Daily Motivation");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel utama
        JPanel utama = new JPanel(new BorderLayout(10, 15));
        utama.setBackground(new Color(245, 240, 255));
        utama.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // Panel judul
        judul = new JLabel("MoodQuote");
        judul.setFont(new Font("Arial", Font.BOLD, 28));
        judul.setForeground(new Color(105, 75, 160));
        judul.setHorizontalAlignment(JLabel.CENTER);

        deskripsi = new JLabel("One quote, one new inspiration.");
        deskripsi.setHorizontalAlignment(JLabel.CENTER);

        JPanel panelAtas = new JPanel(new GridLayout(2, 1, 5, 5));
        panelAtas.setBackground(new Color(245, 240, 255));
        panelAtas.add(judul);
        panelAtas.add(deskripsi);

        // Panel kutipan
        kutipan = new JTextArea(
            "Klik tombol di bawah untuk mendapatkan motivasi hari ini."
        );
        kutipan.setFont(new Font("Arial", Font.BOLD, 17));
        kutipan.setForeground(new Color(75, 60, 100));
        kutipan.setBackground(Color.WHITE);
        kutipan.setLineWrap(true);
        kutipan.setWrapStyleWord(true);
        kutipan.setEditable(false);
        kutipan.setMargin(new Insets(35, 25, 35, 25));

        sumber = new JLabel("- MoodQuote");
        sumber.setHorizontalAlignment(JLabel.CENTER);

        JPanel panelTengah = new JPanel(new BorderLayout(5, 10));
        panelTengah.setBackground(new Color(245, 240, 255));
        panelTengah.add(kutipan, BorderLayout.CENTER);
        panelTengah.add(sumber, BorderLayout.SOUTH);

        // Panel tombol
        tombolBaru = new JButton("Inspirasi Baru");
        tombolReset = new JButton("Reset");

        tombolBaru.addActionListener(this);
        tombolReset.addActionListener(this);

        tombolBaru.setBackground(new Color(125, 90, 190));
        tombolBaru.setForeground(Color.WHITE);

        JPanel panelTombol = new JPanel(new FlowLayout());
        panelTombol.setBackground(new Color(245, 240, 255));
        panelTombol.add(tombolBaru);
        panelTombol.add(tombolReset);

        // Menggabungkan panel
        utama.add(panelAtas, BorderLayout.NORTH);
        utama.add(panelTengah, BorderLayout.CENTER);
        utama.add(panelTombol, BorderLayout.SOUTH);

        add(utama);

        setVisible(true);
    }

    // Event Listener
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == tombolBaru) {

            int index = (int) (Math.random() * quotes.length);

            kutipan.setText(quotes[index]);

        } else if (e.getSource() == tombolReset) {

            kutipan.setText(
                "Klik tombol di bawah untuk mendapatkan motivasi hari ini."
            );
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MoodQuote());
    }
}
