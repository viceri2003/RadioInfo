package view;

import controller.Observer;
import controller.UpdateHandler;
import model.Channel;
import model.Program;
import model.RadioModel;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.time.format.DateTimeFormatter;
import javax.imageio.ImageIO;


public class RadioInfo extends JFrame implements Observer {

    private final RadioModel model = new RadioModel();
    private final ProgramTableModel tableModel = new ProgramTableModel();
    private JTable table;
    private JMenu channelMenu;
    private JLabel statusLabel;
    private int currentChannelId = -1;
    private Timer autoUpdateTimer;
    private JButton detailsButton;

    public RadioInfo() {
        super("Sveriges Radio");
        initGUI();

        new UpdateHandler(this).execute();

        autoUpdateTimer = new Timer(3600000, e -> performUpdate());
        autoUpdateTimer.start();


    }

    public void performUpdate(){
        if(currentChannelId != -1){
            statusLabel.setText("Uppdaterar tablå...");

            new UpdateHandler(currentChannelId, this).execute();;
        }
    }

    public void initGUI(){
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        channelMenu = new JMenu("Kanaler");
        channelMenu.add(new JMenuItem("Laddar kanaler..."));

        JMenu fileMenu = new JMenu("Arkiv");
        JMenuItem updateItem = new JMenuItem("Uppdatera nu");
        updateItem.addActionListener(e -> performUpdate());
        JMenuItem exitItem = new JMenuItem("Avsluta");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(updateItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        menuBar.add(fileMenu);
        menuBar.add(channelMenu);
        setJMenuBar(menuBar);

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getSelectionModel().addListSelectionListener(e -> {
            boolean hasSelection = table.getSelectedRow() >= 0;
            detailsButton.setEnabled(hasSelection);
        });
        JScrollPane tableScroll = new JScrollPane(table);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        detailsButton = new JButton("Visa Programinformation");
        detailsButton.setEnabled(false);
        detailsButton.addActionListener(e -> {
            openPopUp();
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(detailsButton);

        statusLabel = new JLabel("Redo");
        statusLabel.setBorder(BorderFactory.createEtchedBorder());

        buttonPanel.add(buttonPanel, BorderLayout.CENTER);
        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        add(tableScroll, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void openPopUp(){
        int row = table.getSelectedRow();
        if(row < 0){
            return;
        }

        Program p = tableModel.getProgram(row);
        JDialog dialog = new JDialog(this, "Programinformation", true);
        dialog.setSize(600,400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10,10));

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JLabel titleLabel = new JLabel(p.getTitle());
        titleLabel.setFont(new Font("Serif", Font.BOLD, 20));
        DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");
        JLabel timeLabel = new JLabel(p.getStartTime().format(timeFmt) + " - ");

        headerPanel.add(titleLabel, BorderLayout.NORTH);
        headerPanel.add(timeLabel, BorderLayout.CENTER);

        dialog.add(headerPanel, BorderLayout.NORTH);

        JTextArea descArea = new JTextArea(p.getDescription());
        descArea.setLineWrap(true);
        descArea.setWrapStyleWord(true);
        descArea.setEditable(false);
        descArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        dialog.add(new JScrollPane(descArea), BorderLayout.CENTER);

        JLabel popUpLabel = new JLabel();
        popUpLabel.setPreferredSize(new Dimension(200,200));
        popUpLabel.setHorizontalAlignment(JLabel.CENTER);
        dialog.add(popUpLabel, BorderLayout.SOUTH);

        String imgUrl = p.getImageUrl();

        if(imgUrl != null && !imgUrl.isEmpty()){
            popUpLabel.setText("Laddar bild...");

            new SwingWorker<ImageIcon, Void>() {
                @Override
                protected ImageIcon doInBackground() throws Exception {
                    URL url = new URL(imgUrl);
                    BufferedImage image = ImageIO.read(url);
                    if(image != null){
                        Image scaledImage = image.getScaledInstance(160, 160, Image.SCALE_SMOOTH);
                        return new ImageIcon(scaledImage);
                    }
                    return null;
                }
                @Override
                protected void done() {
                    try {
                        ImageIcon icon = get();
                        if (icon != null) {
                            popUpLabel.setText("");
                            popUpLabel.setIcon(icon);
                        } else {
                            popUpLabel.setText("Ingen bild");
                        }
                    } catch (Exception e) {
                        popUpLabel.setText("Fel vid bildladdning");
                    }
                }
            }.execute();
        } else {
            popUpLabel.setText("Ingen bild tillgänglig");
        }

    }

    /*private void updateDetailView(){
        int row = table.getSelectedRow();
        if(row < 0){
           descriptionArea.setText("");
           imageLabel.setIcon(null);
           imageLabel.setText("");
           return;
        }

        Program p = tableModel.getProgram(row);
        DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");

        StringBuilder sb = new StringBuilder();
        sb.append("Titel: ").append(p.getTitle()).append("\n");
        sb.append("Tid ").append(p.getStartTime().format(timeFmt)).append(" - ").append(p.getEndTime().format(timeFmt)).append("\n");

        sb.append(p.getDescription());

        descriptionArea.setText(sb.toString());
        descriptionArea.setCaretPosition(0);

        String imgUrl = p.getImageUrl();
        imageLabel.setIcon(null);

        if(imgUrl != null && !imgUrl.isEmpty()){
            imageLabel.setText("Laddar bild...");

            new SwingWorker<ImageIcon, Void>() {
                @Override
                protected ImageIcon doInBackground() throws Exception {
                    URL url = new URL(imgUrl);
                    BufferedImage image = ImageIO.read(url);
                    if(image != null){
                        Image scaledImage = image.getScaledInstance(160, 160, Image.SCALE_SMOOTH);
                        return new ImageIcon(scaledImage);
                    }
                    return null;
                }
                @Override
                protected void done() {
                    try {
                        ImageIcon icon = get();
                        if (icon != null) {
                            imageLabel.setText("");
                            imageLabel.setIcon(icon);
                        } else {
                            imageLabel.setText("Ingen bild");
                        }
                    } catch (Exception e) {
                        imageLabel.setText("Fel vid bildladdning");
                    }
                }
            }.execute();
        } else {
            imageLabel.setText("Ingen bild tillgänglig");
        }
    }*/

    @Override
    public void channelsAvailable(List<Channel> channels){
        model.updateChannels(channels);
        channelMenu.removeAll();

        for(Channel channel : channels){
            JMenuItem item = new JMenuItem(channel.getName());
            item.addActionListener(e -> {
                currentChannelId = channel.getId();
                statusLabel.setText("Laddar tablå för " + channel.getName() + "...");

                if(model.needsUpdate(currentChannelId)){
                    new UpdateHandler(currentChannelId, this).execute();
                }else{
                    List<Program> cached = model.getSchedule(currentChannelId);
                    tableModel.setPrograms(cached);
                    statusLabel.setText("Visar cachad tablå för " + channel.getName());
                }
            });
            channelMenu.add(item);
        }
        statusLabel.setText("Kanaler laddade");
    }

    @Override
    public void scheduleAvailable(int channelId, List<Program> programs) {
        model.updateSchedule(channelId, programs);
        if(currentChannelId == channelId){
            tableModel.setPrograms(programs);
            statusLabel.setText("Tablå uppdaterad: " + java.time.LocalDateTime.now());
        }
    }

    @Override
    public void errorOccurred(String s) {
        statusLabel.setText("Fel: " + s);
        JOptionPane.showMessageDialog(this, s, "Ett fel inträffade", JOptionPane.ERROR_MESSAGE);
    }


}
