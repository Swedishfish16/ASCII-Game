import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

public class GameWindow{

    private int rows, cols;
    JFrame frame;
    JPanel panel;

    private String windowTitle;
    private int frameWidth = 500;
    private int frameHeight = 500;
    

    private GameMap gameMap;

    public GameWindow(String windowTitle, GameMap gameMap){
        this.rows = gameMap.getMap().length;
        this.cols = gameMap.getMap()[0].length;
        this.windowTitle = windowTitle;
        this.frame = new JFrame(windowTitle);
        this.panel = new JPanel(new GridLayout(rows, cols));
        this.gameMap = gameMap;
        
    }



    //function loads the window
    public void run(){
        frame.setSize(frameWidth, frameHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        panel.setBackground(Color.BLACK);
        frame.setMinimumSize(new Dimension(500, 500));

        //updates the tiles
        updateTiles();
        
        /////////////////////

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // key bindings

        //up
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("W"), "moveUp");
        panel.getActionMap().put("moveUp", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){
                gameMap.setPlayerPos("up");
                updateTiles();
            }
        });

        //down
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("S"), "moveDown");
        panel.getActionMap().put("moveDown", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){
                gameMap.setPlayerPos("down");
                updateTiles();
            }
        });

        //left
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("A"), "moveLeft");
        panel.getActionMap().put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){
                gameMap.setPlayerPos("left");
                updateTiles();
            }
        });

        //right
        panel.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("D"), "moveRight");
        panel.getActionMap().put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e){
                gameMap.setPlayerPos("right");
                updateTiles();
            }
        });
    }

    public void updateTiles(){
        panel.removeAll();

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                JLabel tile = new JLabel(String.valueOf(gameMap.getMap()[i][j]), SwingConstants.CENTER);
                tile.setFont(new Font("Monospaced", Font.PLAIN,  36));
                tile.setForeground(Color.WHITE);
                panel.add(tile);
            }
        }
        panel.revalidate();
        panel.repaint();

    }
}
