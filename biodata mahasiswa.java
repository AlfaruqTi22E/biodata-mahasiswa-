import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BiodataMahasiswa extends JFrame {

    private JTextField txtNim, txtNama, txtProdi;
    private JTextArea txtOutput;

    public BiodataMahasiswa() {
        setTitle("Aplikasi Biodata Mahasiswa");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Input
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 10));
        panelInput.setBorder(new TitledBorder("Input Data"));

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtProdi = new JTextField();

        panelInput.add(new JLabel("NIM"));
        panelInput.add(txtNim);
        panelInput.add(new JLabel("Nama"));
        panelInput.add(txtNama);
        panelInput.add(new JLabel("Program Studi"));
        panelInput.add(txtProdi);

        // Panel Tombol
        JPanel panelTombol = new JPanel(new FlowLayout());
        JButton btnTampilkan = new JButton("Tampilkan");
        JButton btnReset = new JButton("Reset");
        panelTombol.add(btnTampilkan);
        panelTombol.add(btnReset);

        // Panel Output
        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBorder(new TitledBorder("Output"));
        txtOutput = new JTextArea();
        txtOutput.setEditable(false);
        txtOutput.setFont(new Font("Monospaced", Font.PLAIN, 13));
        panelOutput.add(new JScrollPane(txtOutput), BorderLayout.CENTER);

        // Gabungkan panel atas (input + tombol)
        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));
        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);

        // Aksi tombol Tampilkan
        btnTampilkan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nim = txtNim.getText();
                String nama = txtNama.getText();
                String prodi = txtProdi.getText();

                String hasil = "========== BIODATA MAHASISWA ==========\n\n"
                        + "NIM           : " + nim + "\n"
                        + "Nama          : " + nama + "\n"
                        + "Program Studi : " + prodi + "\n";

                txtOutput.setText(hasil);
            }
        });

        // Aksi tombol Reset
        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtNim.setText("");
                txtNama.setText("");
                txtProdi.setText("");
                txtOutput.setText("");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BiodataMahasiswa().setVisible(true));
    }
}
