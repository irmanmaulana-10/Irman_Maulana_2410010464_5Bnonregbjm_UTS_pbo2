
package id.desa.app;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(
            () -> new LoginFrame().setVisible(true)
        );
    }
}

class UI {
    static final Color GREEN = new Color(16,150,115);
    static final Color GREEN2 = new Color(14,165,150);
    static final Color BG = new Color(242,249,250);
    static final Color TEXT = new Color(25,45,55);
    static final Color MUTED = new Color(100,122,132);
    static final Color LINE = new Color(220,234,237);
    static final Color SIDEBAR = new Color(15,55,70);

    static Font font(float size, boolean bold) {
        return new Font("Segoe UI",
            bold ? Font.BOLD : Font.PLAIN,
            (int) size);
    }

    static JButton button(String text, boolean primary) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(font(13,true));
        b.setForeground(Color.WHITE);
        b.setBackground(primary
            ? new Color(0,137,105)
            : new Color(37,99,235));

        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(
            Cursor.HAND_CURSOR));

        b.setBorder(new CompoundBorder(
            new LineBorder(new Color(0,112,88),1),
            new EmptyBorder(10,18,10,18)
        ));

        b.setPreferredSize(new Dimension(155,46));
        return b;
    }

    static JButton dangerButton(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(font(13,true));
        b.setForeground(Color.WHITE);
        b.setBackground(new Color(198,45,58));
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(
            Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(155,46));
        return b;
    }

    static void styleNav(JButton b, boolean active) {
        b.setUI(new BasicButtonUI());
        b.setOpaque(true);
        b.setContentAreaFilled(true);
        b.setBorderPainted(false);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setBackground(active
            ? new Color(0,145,116)
            : new Color(18,62,79));
        b.setFont(font(14,true));
        b.setBorder(new EmptyBorder(12,14,12,8));
        b.setCursor(Cursor.getPredefinedCursor(
            Cursor.HAND_CURSOR));
    }

    static JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setFont(font(13,true));
        l.setForeground(TEXT);
        return l;
    }

    static void error(Component c, Exception e) {
        JOptionPane.showMessageDialog(c,
            "Tidak dapat memproses data.\n" + e.getMessage(),
            "Informasi",
            JOptionPane.ERROR_MESSAGE);
    }

    static JPanel whitePanel() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        p.setBorder(new CompoundBorder(
            new LineBorder(LINE),
            new EmptyBorder(16,16,16,16)));
        return p;
    }

    static JTable table(DefaultTableModel model) {
        JTable t = new JTable(model);
        t.setRowHeight(29);
        t.setFont(font(12,false));
        t.getTableHeader().setFont(font(12,true));
        t.getTableHeader().setBackground(
            new Color(225,243,246));
        t.getTableHeader().setForeground(TEXT);
        t.setGridColor(LINE);
        t.setSelectionBackground(new Color(218,245,237));
        t.setSelectionForeground(TEXT);
        return t;
    }

    static DefaultTableModel model(String... cols) {
        return new DefaultTableModel(cols,0) {
            @Override
            public boolean isCellEditable(int r,int c) {
                return false;
            }
        };
    }
}

class LoginFrame extends JFrame {

    private final JTextField username =
        new JTextField("admin",18);

    private final JPasswordField password =
        new JPasswordField("admin123",18);

    LoginFrame() {
        setTitle("Login Administrator | Pelayanan Desa");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(470,390);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new GridBagLayout());
        root.setBackground(new Color(226,244,243));

        JPanel card = UI.whitePanel();
        card.setLayout(new BoxLayout(card,BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(350,290));

        JLabel mark = new JLabel("DESA DIGITAL");
        mark.setFont(UI.font(13,true));
        mark.setForeground(UI.GREEN2);
        mark.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Administrasi Desa");
        title.setFont(UI.font(23,true));
        title.setForeground(UI.TEXT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Silakan masuk untuk melanjutkan");
        sub.setFont(UI.font(12,false));
        sub.setForeground(UI.MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(12));
        card.add(mark);
        card.add(Box.createVerticalStrut(7));
        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(sub);
        card.add(Box.createVerticalStrut(24));

        card.add(UI.label("Username"));
        username.setMaximumSize(new Dimension(320,36));
        card.add(Box.createVerticalStrut(5));
        card.add(username);
        card.add(Box.createVerticalStrut(13));

        card.add(UI.label("Password"));
        password.setMaximumSize(new Dimension(320,36));
        card.add(Box.createVerticalStrut(5));
        card.add(password);
        card.add(Box.createVerticalStrut(18));

        JButton masuk = UI.button("MASUK KE APLIKASI",true);
        masuk.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(masuk);

        JLabel hint = new JLabel("Akun awal: admin / admin123");
        hint.setFont(UI.font(10,false));
        hint.setForeground(UI.MUTED);
        hint.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalStrut(8));
        card.add(hint);

        root.add(card);
        add(root);

        masuk.addActionListener(e -> {
            try {
                if(DbCrud.login(
                    username.getText().trim(),
                    new String(password.getPassword()))) {

                    dispose();
                    new DashboardFrame().setVisible(true);

                } else {
                    JOptionPane.showMessageDialog(this,
                        "Username atau password salah.");
                }
            } catch(SQLException ex) {
                UI.error(this,ex);
            }
        });

        getRootPane().setDefaultButton(masuk);
    }
}

class DashboardFrame extends JFrame {

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JButton[] nav = new JButton[5];

    private final String[] names = {
        "Dashboard",
        "Data Penduduk",
        "Pelayanan Surat",
        "Mutasi Penduduk",
        "Laporan"
    };

    DashboardFrame() {
        setTitle("Sistem Informasi Pelayanan Administrasi Desa");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1050,680));
        setSize(1220,760);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel sidebar = new JPanel();
        sidebar.setBackground(UI.SIDEBAR);
        sidebar.setPreferredSize(new Dimension(225,0));
        sidebar.setLayout(new BoxLayout(sidebar,BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(22,15,18,15));

        JLabel logo = new JLabel(" DESA DIGITAL");
        logo.setForeground(Color.WHITE);
        logo.setFont(UI.font(20,true));
        sidebar.add(logo);

        JLabel caption = new JLabel(" SISTEM ADMINISTRASI DESA");
        caption.setForeground(new Color(174,224,229));
        caption.setFont(UI.font(9,true));

        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(caption);
        sidebar.add(Box.createVerticalStrut(38));

        String[] menuText = {
            "01   DASHBOARD",
            "02   DATA PENDUDUK",
            "03   PELAYANAN SURAT",
            "04   MUTASI PENDUDUK",
            "05   LAPORAN"
        };

        for(int i=0;i<names.length;i++) {
            final int idx = i;
            nav[i] = new JButton(menuText[i]);
            nav[i].setHorizontalAlignment(SwingConstants.LEFT);
            nav[i].setAlignmentX(Component.LEFT_ALIGNMENT);
            nav[i].setMaximumSize(new Dimension(205,52));
            nav[i].setPreferredSize(new Dimension(205,52));

            UI.styleNav(nav[i],i==0);
            nav[i].addActionListener(e -> showPage(idx));

            sidebar.add(nav[i]);
            sidebar.add(Box.createVerticalStrut(9));
        }

        sidebar.add(Box.createVerticalGlue());

        JLabel user = new JLabel(" ADMINISTRATOR");
        user.setForeground(new Color(190,230,235));
        user.setFont(UI.font(12,true));
        sidebar.add(user);

        JButton logout = UI.button("KELUAR APLIKASI",false);
        logout.setAlignmentX(Component.LEFT_ALIGNMENT);
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        sidebar.add(Box.createVerticalStrut(10));
        sidebar.add(logout);

        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(UI.BG);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(new CompoundBorder(
            new MatteBorder(0,0,1,0,UI.LINE),
            new EmptyBorder(15,24,15,24)));

        JLabel page = new JLabel(
            "Sistem Informasi Pelayanan Administrasi Desa");
        page.setFont(UI.font(16,true));
        page.setForeground(UI.TEXT);

        JLabel date = new JLabel(LocalDate.now().format(
            DateTimeFormatter.ofPattern("dd MMMM yyyy")));

        top.add(page,BorderLayout.WEST);
        top.add(date,BorderLayout.EAST);
        right.add(top,BorderLayout.NORTH);

        content.setBackground(UI.BG);
        content.add(new HomePanel(this),"0");
        content.add(new PendudukPanel(),"1");
        content.add(new SuratPanel(),"2");
        content.add(new MutasiPanel(),"3");
        content.add(new LaporanPanel(),"4");

        right.add(content,BorderLayout.CENTER);
        add(sidebar,BorderLayout.WEST);
        add(right,BorderLayout.CENTER);

        showPage(0);
    }

    void showPage(int i) {
        cards.show(content,String.valueOf(i));

        for(int j=0;j<nav.length;j++) {
            UI.styleNav(nav[j],j==i);
        }
    }
}

class HomePanel extends JPanel {

    HomePanel(DashboardFrame frame) {
        setLayout(new BorderLayout(0,18));
        setBackground(UI.BG);
        setBorder(new EmptyBorder(24,26,24,26));

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(new BoxLayout(heading,BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Dashboard");
        title.setFont(UI.font(25,true));
        title.setForeground(UI.TEXT);

        JLabel sub = new JLabel(
            "Ringkasan aktivitas pelayanan administrasi desa");
        sub.setFont(UI.font(13,false));
        sub.setForeground(UI.MUTED);

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(sub);

        JPanel stats = new JPanel(new GridLayout(1,3,15,0));
        stats.setOpaque(false);

        stats.add(stat("TOTAL PENDUDUK","0","Terdaftar di database"));
        stats.add(stat("SURAT TERCATAT","0","Data surat administrasi"));
        stats.add(stat("DATA MUTASI","0","Riwayat mutasi penduduk"));

        try {
            ((JLabel)((JPanel)stats.getComponent(0)).getComponent(2))
                .setText(String.valueOf(DbCrud.hitung("penduduk")));

            ((JLabel)((JPanel)stats.getComponent(1)).getComponent(2))
                .setText(String.valueOf(DbCrud.hitung("surat")));

            ((JLabel)((JPanel)stats.getComponent(2)).getComponent(2))
                .setText(String.valueOf(DbCrud.hitung("mutasi_penduduk")));

        } catch(Exception ex) {
            JLabel warn = new JLabel("Database belum terhubung.");
            warn.setForeground(Color.RED);
            heading.add(warn);
        }

        JPanel middle = UI.whitePanel();
        middle.setLayout(new BorderLayout(12,12));

        JLabel welcome = new JLabel(
            "Selamat Datang di Sistem Pelayanan Administrasi Desa");
        welcome.setFont(UI.font(18,true));
        welcome.setForeground(UI.TEXT);

        JTextArea desc = new JTextArea(
            "Aplikasi ini membantu petugas desa mengelola data penduduk, " +
            "mencatat pelayanan surat administrasi, dan mendokumentasikan " +
            "mutasi penduduk secara terkomputerisasi. Gunakan menu di " +
            "sebelah kiri untuk mulai mengelola data.");

        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setEditable(false);
        desc.setOpaque(false);
        desc.setFont(UI.font(13,false));
        desc.setForeground(UI.MUTED);

        middle.add(welcome,BorderLayout.NORTH);
        middle.add(desc,BorderLayout.CENTER);

        JPanel quick = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        quick.setOpaque(false);

        JButton p = UI.button("+ DATA PENDUDUK",true);
        JButton s = UI.button("+ BUAT SURAT",false);
        JButton m = UI.button("+ CATAT MUTASI",false);

        p.addActionListener(e -> frame.showPage(1));
        s.addActionListener(e -> frame.showPage(2));
        m.addActionListener(e -> frame.showPage(3));

        quick.add(p);
        quick.add(s);
        quick.add(m);

        middle.add(quick,BorderLayout.SOUTH);

        JPanel body = new JPanel(new BorderLayout(0,18));
        body.setOpaque(false);
        body.add(stats,BorderLayout.NORTH);
        body.add(middle,BorderLayout.CENTER);

        add(heading,BorderLayout.NORTH);
        add(body,BorderLayout.CENTER);
    }

    private JPanel stat(String title,String value,String note) {
        JPanel p = UI.whitePanel();
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));

        JLabel t = new JLabel(title);
        t.setFont(UI.font(11,true));
        t.setForeground(UI.MUTED);

        JLabel v = new JLabel(value);
        v.setFont(UI.font(31,true));
        v.setForeground(UI.GREEN);

        JLabel n = new JLabel(note);
        n.setFont(UI.font(11,false));
        n.setForeground(UI.MUTED);

        p.add(t);
        p.add(Box.createVerticalStrut(12));
        p.add(v);
        p.add(Box.createVerticalStrut(5));
        p.add(n);

        return p;
    }
}

class PendudukPanel extends JPanel {

    private final JTextField nik = new JTextField(16);
    private final JTextField nama = new JTextField(20);
    private final JTextField alamat = new JTextField(22);
    private final JTextField hp = new JTextField(14);
    private final JTextField cari = new JTextField(16);

    private final JComboBox<String> jk =
        new JComboBox<>(new String[]{"Laki-laki","Perempuan"});

    private final DefaultTableModel model =
        UI.model("NIK","Nama Lengkap","Jenis Kelamin","Alamat","No. HP");

    private final JTable table = UI.table(model);

    PendudukPanel() {
        setLayout(new BorderLayout(12,12));
        setBackground(UI.BG);
        setBorder(new EmptyBorder(22,24,22,24));

        JPanel pageTitle = title(
            "DATA PENDUDUK",
            "Kelola informasi identitas penduduk desa.");

        JPanel form = UI.whitePanel();
        form.setLayout(new BorderLayout(10,12));

        JPanel fields = new JPanel(new GridLayout(2,3,12,10));
        fields.setOpaque(false);

        fields.add(field("NIK (16 DIGIT)",nik));
        fields.add(field("NAMA LENGKAP",nama));
        fields.add(field("JENIS KELAMIN",jk));
        fields.add(field("NOMOR HP",hp));
        fields.add(field("ALAMAT",alamat));

        JButton save = UI.button("SIMPAN DATA",true);
        JButton update = UI.button("UBAH DATA",false);
        JButton del = UI.dangerButton("HAPUS DATA");
        JButton clear = UI.button("BERSIHKAN FORM",false);

        for(JButton b : new JButton[]{save,update,del,clear}) {
            b.setPreferredSize(new Dimension(155,46));
            b.setFont(UI.font(13,true));
        }

        JPanel actions = new JPanel(
            new FlowLayout(FlowLayout.LEFT,10,4));
        actions.setOpaque(false);

        actions.add(save);
        actions.add(update);
        actions.add(del);
        actions.add(clear);

        form.add(fields,BorderLayout.CENTER);
        form.add(actions,BorderLayout.SOUTH);

        JPanel tableCard = UI.whitePanel();
        tableCard.setLayout(new BorderLayout(8,10));

        JPanel search = new JPanel(
            new FlowLayout(FlowLayout.LEFT,7,0));
        search.setOpaque(false);

        search.add(UI.label("CARI PENDUDUK:"));
        search.add(cari);

        JButton find = UI.button("CARI DATA",true);
        JButton reload = UI.button("MUAT ULANG",false);

        search.add(find);
        search.add(reload);

        tableCard.add(search,BorderLayout.NORTH);
        tableCard.add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel top = new JPanel(new BorderLayout(0,12));
        top.setOpaque(false);
        top.add(pageTitle,BorderLayout.NORTH);
        top.add(form,BorderLayout.CENTER);

        add(top,BorderLayout.NORTH);
        add(tableCard,BorderLayout.CENTER);

        // SIMPAN DATA
        save.addActionListener(e -> run(() -> {
            validateForm();

            DbCrud.simpanPenduduk(
                nik.getText().trim(),
                nama.getText().trim(),
                (String)jk.getSelectedItem(),
                alamat.getText().trim(),
                hp.getText().trim()
            );

            clear();
            load("");

            JOptionPane.showMessageDialog(
                this,"Data berhasil disimpan.");
        }));

        // UBAH DATA
        update.addActionListener(e -> run(() -> {
            if(nik.getText().isBlank()) {
                throw new IllegalArgumentException(
                    "Pilih data dari tabel terlebih dahulu.");
            }

            validateForm();

            DbCrud.ubahPenduduk(
                nik.getText().trim(),
                nama.getText().trim(),
                (String)jk.getSelectedItem(),
                alamat.getText().trim(),
                hp.getText().trim()
            );

            load("");

            JOptionPane.showMessageDialog(
                this,"Data berhasil diperbarui.");
        }));

        // HAPUS DATA
        del.addActionListener(e -> run(() -> {
            if(nik.getText().isBlank()) {
                throw new IllegalArgumentException(
                    "Pilih data dari tabel terlebih dahulu.");
            }

            int answer = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data penduduk ini?",
                "KONFIRMASI HAPUS",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if(answer == JOptionPane.YES_OPTION) {
                DbCrud.hapusPenduduk(nik.getText().trim());
                clear();
                load("");

                JOptionPane.showMessageDialog(
                    this,"Data berhasil dihapus.");
            }
        }));

        clear.addActionListener(e -> clear());
        find.addActionListener(e -> load(cari.getText().trim()));
        reload.addActionListener(e -> {
            cari.setText("");
            load("");
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            if(!e.getValueIsAdjusting()
                && table.getSelectedRow() >= 0) {

                int r = table.getSelectedRow();

                nik.setText(model.getValueAt(r,0).toString());
                nik.setEditable(false);
                nama.setText(model.getValueAt(r,1).toString());
                jk.setSelectedItem(model.getValueAt(r,2));
                alamat.setText(model.getValueAt(r,3).toString());
                hp.setText(String.valueOf(model.getValueAt(r,4)));
            }
        });

        load("");
    }

    private JPanel title(String a,String b) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));

        JLabel x = new JLabel(a);
        x.setFont(UI.font(23,true));
        x.setForeground(UI.TEXT);

        JLabel y = new JLabel(b);
        y.setFont(UI.font(12,false));
        y.setForeground(UI.MUTED);

        p.add(x);
        p.add(Box.createVerticalStrut(4));
        p.add(y);

        return p;
    }

    private JPanel field(String s,JComponent c) {
        JPanel p = new JPanel(new BorderLayout(0,5));
        p.setOpaque(false);
        p.add(UI.label(s),BorderLayout.NORTH);
        p.add(c,BorderLayout.CENTER);
        return p;
    }

    private void validateForm() {
        if(nik.getText().isBlank()
            || nama.getText().isBlank()
            || alamat.getText().isBlank()) {
            throw new IllegalArgumentException(
                "NIK, nama, dan alamat wajib diisi.");
        }

        if(!nik.getText().trim().matches("\\d{16}")) {
            throw new IllegalArgumentException(
                "NIK harus terdiri dari 16 angka.");
        }
    }

    private void load(String q) {
        try {
            model.setRowCount(0);
            for(Object[] r : DbCrud.getPenduduk(q)) {
                model.addRow(r);
            }
        } catch(Exception ex) {
            UI.error(this,ex);
        }
    }

    private void clear() {
        nik.setText("");
        nik.setEditable(true);
        nama.setText("");
        alamat.setText("");
        hp.setText("");
        jk.setSelectedIndex(0);
        table.clearSelection();
    }

    private void run(Action a) {
        try {
            a.go();
        } catch(Exception ex) {
            UI.error(this,ex);
        }
    }

    interface Action {
        void go() throws Exception;
    }
}

class SuratPanel extends JPanel {

    private final JTextField nomor = new JTextField(18);
    private final JTextField nik = new JTextField(16);
    private final JTextField keperluan = new JTextField(24);

    private final JComboBox<String> jenis =
        new JComboBox<>(new String[]{
            "Surat Keterangan Domisili",
            "Surat Keterangan Usaha",
            "Surat Keterangan Tidak Mampu",
            "Surat Pengantar",
            "Surat Keterangan Pindah"
        });

    private final DefaultTableModel model =
        UI.model("Nomor Surat","Nama Penduduk",
            "Jenis Surat","Keperluan","Tanggal","Status");

    SuratPanel() {
        setLayout(new BorderLayout(12,12));
        setBackground(UI.BG);
        setBorder(new EmptyBorder(22,24,22,24));

        JPanel form = UI.whitePanel();
        form.setLayout(new GridLayout(2,4,12,10));

        form.add(field("NOMOR SURAT",nomor));
        form.add(field("NIK PENDUDUK",nik));
        form.add(field("JENIS SURAT",jenis));
        form.add(field("KEPERLUAN",keperluan));

        JButton save = UI.button("SIMPAN SURAT",true);
        JPanel act = new JPanel(new FlowLayout(FlowLayout.LEFT));
        act.setOpaque(false);
        act.add(save);
        form.add(act);

        JPanel table = UI.whitePanel();
        table.setLayout(new BorderLayout(8,8));

        JLabel list = new JLabel("RIWAYAT SURAT ADMINISTRASI");
        list.setFont(UI.font(15,true));

        table.add(list,BorderLayout.NORTH);
        table.add(new JScrollPane(UI.table(model)),
            BorderLayout.CENTER);

        JPanel head = head("PELAYANAN SURAT",
            "Catat permohonan dan penerbitan surat administrasi.");

        JPanel top = new JPanel(new BorderLayout(0,12));
        top.setOpaque(false);
        top.add(head,BorderLayout.NORTH);
        top.add(form,BorderLayout.CENTER);

        add(top,BorderLayout.NORTH);
        add(table,BorderLayout.CENTER);

        save.addActionListener(e -> {
            try {
                if(nomor.getText().isBlank()
                    || nik.getText().isBlank()) {
                    throw new IllegalArgumentException(
                        "Nomor surat dan NIK wajib diisi.");
                }

                DbCrud.simpanSurat(
                    nomor.getText().trim(),
                    nik.getText().trim(),
                    (String)jenis.getSelectedItem(),
                    keperluan.getText().trim()
                );

                nomor.setText("");
                nik.setText("");
                keperluan.setText("");

                load();

                JOptionPane.showMessageDialog(
                    this,"Surat berhasil dicatat.");

            } catch(Exception ex) {
                UI.error(this,ex);
            }
        });

        load();
    }

    private JPanel head(String a,String b) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));

        JLabel x = new JLabel(a);
        x.setFont(UI.font(23,true));
        x.setForeground(UI.TEXT);

        JLabel y = new JLabel(b);
        y.setFont(UI.font(12,false));
        y.setForeground(UI.MUTED);

        p.add(x);
        p.add(Box.createVerticalStrut(4));
        p.add(y);

        return p;
    }

    private JPanel field(String s,JComponent c) {
        JPanel p = new JPanel(new BorderLayout(0,5));
        p.setOpaque(false);
        p.add(UI.label(s),BorderLayout.NORTH);
        p.add(c,BorderLayout.CENTER);
        return p;
    }

    private void load() {
        try {
            model.setRowCount(0);
            for(Object[] r : DbCrud.getSurat()) {
                model.addRow(r);
            }
        } catch(Exception ex) {
            UI.error(this,ex);
        }
    }
}

class MutasiPanel extends JPanel {

    private final JTextField nik = new JTextField(16);
    private final JTextField ket = new JTextField(24);

    private final JComboBox<String> jenis =
        new JComboBox<>(new String[]{
            "Masuk","Pindah","Lahir","Meninggal"
        });

    private final DefaultTableModel model =
        UI.model("ID","NIK","Nama","Jenis Mutasi",
            "Tanggal","Keterangan");

    MutasiPanel() {
        setLayout(new BorderLayout(12,12));
        setBackground(UI.BG);
        setBorder(new EmptyBorder(22,24,22,24));

        JPanel f = UI.whitePanel();
        f.setLayout(new GridLayout(2,3,12,10));

        f.add(field("NIK PENDUDUK",nik));
        f.add(field("JENIS MUTASI",jenis));
        f.add(field("KETERANGAN",ket));

        JButton save = UI.button("SIMPAN MUTASI",true);
        JPanel a = new JPanel(new FlowLayout(FlowLayout.LEFT));
        a.setOpaque(false);
        a.add(save);
        f.add(a);

        JPanel t = UI.whitePanel();
        t.setLayout(new BorderLayout(8,8));

        JLabel l = new JLabel("RIWAYAT MUTASI PENDUDUK");
        l.setFont(UI.font(15,true));

        t.add(l,BorderLayout.NORTH);
        t.add(new JScrollPane(UI.table(model)),
            BorderLayout.CENTER);

        JPanel h = head("MUTASI PENDUDUK",
            "Catat penduduk masuk, pindah, lahir, atau meninggal.");

        JPanel top = new JPanel(new BorderLayout(0,12));
        top.setOpaque(false);
        top.add(h,BorderLayout.NORTH);
        top.add(f,BorderLayout.CENTER);

        add(top,BorderLayout.NORTH);
        add(t,BorderLayout.CENTER);

        save.addActionListener(e -> {
            try {
                if(nik.getText().isBlank()) {
                    throw new IllegalArgumentException(
                        "NIK wajib diisi.");
                }

                DbCrud.simpanMutasi(
                    nik.getText().trim(),
                    (String)jenis.getSelectedItem(),
                    ket.getText().trim()
                );

                nik.setText("");
                ket.setText("");
                load();

                JOptionPane.showMessageDialog(
                    this,"Data mutasi berhasil disimpan.");

            } catch(Exception ex) {
                UI.error(this,ex);
            }
        });

        load();
    }

    private JPanel head(String a,String b) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p,BoxLayout.Y_AXIS));

        JLabel x = new JLabel(a);
        x.setFont(UI.font(23,true));
        x.setForeground(UI.TEXT);

        JLabel y = new JLabel(b);
        y.setFont(UI.font(12,false));
        y.setForeground(UI.MUTED);

        p.add(x);
        p.add(Box.createVerticalStrut(4));
        p.add(y);

        return p;
    }

    private JPanel field(String s,JComponent c) {
        JPanel p = new JPanel(new BorderLayout(0,5));
        p.setOpaque(false);
        p.add(UI.label(s),BorderLayout.NORTH);
        p.add(c,BorderLayout.CENTER);
        return p;
    }

    private void load() {
        try {
            model.setRowCount(0);
            for(Object[] r : DbCrud.getMutasi()) {
                model.addRow(r);
            }
        } catch(Exception ex) {
            UI.error(this,ex);
        }
    }
}

class LaporanPanel extends JPanel {

    LaporanPanel() {
        setLayout(new BorderLayout(12,12));
        setBackground(UI.BG);
        setBorder(new EmptyBorder(22,24,22,24));

        JPanel h = new JPanel();
        h.setOpaque(false);
        h.setLayout(new BoxLayout(h,BoxLayout.Y_AXIS));

        JLabel title = new JLabel("LAPORAN ADMINISTRASI");
        title.setFont(UI.font(23,true));
        title.setForeground(UI.TEXT);

        JLabel sub = new JLabel(
            "Ringkasan jumlah data yang tersimpan pada database.");
        sub.setFont(UI.font(12,false));
        sub.setForeground(UI.MUTED);

        h.add(title);
        h.add(Box.createVerticalStrut(4));
        h.add(sub);

        JPanel card = UI.whitePanel();
        card.setLayout(new GridLayout(4,2,10,14));

        addRow(card,"Jumlah Penduduk","penduduk");
        addRow(card,"Jumlah Surat","surat");
        addRow(card,"Jumlah Mutasi","mutasi_penduduk");

        JLabel info = new JLabel(
            "Laporan dihitung langsung dari database.");
        info.setForeground(UI.MUTED);
        card.add(info);

        JButton refresh = UI.button("PERBARUI LAPORAN",true);

        refresh.addActionListener(e -> {
            removeAll();
            add(new LaporanPanel());
            revalidate();
            repaint();
        });

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottom.setOpaque(false);
        bottom.add(refresh);

        add(h,BorderLayout.NORTH);
        add(card,BorderLayout.CENTER);
        add(bottom,BorderLayout.SOUTH);
    }

    private void addRow(JPanel p,String label,String table) {
        JLabel l = new JLabel(label);
        l.setFont(UI.font(14,true));
        l.setForeground(UI.TEXT);

        JLabel v = new JLabel();
        v.setFont(UI.font(20,true));
        v.setForeground(UI.GREEN);

        try {
            v.setText(String.valueOf(DbCrud.hitung(table))+" data");
        } catch(Exception ex) {
            v.setText("Database belum tersedia");
        }

        p.add(l);
        p.add(v);
    }
}
