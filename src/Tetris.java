//Tommy Blossom
//5/25
//Tetris

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Tetris extends JPanel implements ActionListener, KeyListener {
    private int score = 0;
    private Piece fallingPiece;
    private final Timer timer;
    private int rotation = 0;
    private int changeX = 0;
    private int changeY = 0;
    private boolean gameOver = false;
    private boolean gamePaused = false;
    //Corresponding x and y values that are used to draw whats on the screen that relate to the 10 x 16 array.
    private final Point[][] coordinates = new Point[16][10];
    //what is drawn on the screen every time excluding the falling piece
    private Square[][] fallenPieces = new Square[16][10];
    //for checking complete rows
    private boolean[] rows = new boolean[16];
    public Tetris(){
        //fills the rows array to start
        for(int rowCounter = 0; rowCounter<16; rowCounter++){
             rows[rowCounter] = false;
        }
        //fills the coordinates array with coordinates that correspond to values of 1-16
        for(int yMarker=0; yMarker<800;yMarker+=50){
            for(int xMarker = 0; xMarker < 500; xMarker+=50){
                coordinates[yMarker/50][xMarker/50] = new Point(xMarker, yMarker);
            }
        }
        //Creates the 2d array of what is drawn as the background every time. Includes the pieces that have fallen and the empty squares.
        for(int yMarker=0; yMarker<800;yMarker+=50){
            for(int xMarker = 0; xMarker < 500; xMarker+=50){
                fallenPieces[yMarker/50][xMarker/50] = new Square(Color.black, new Point(xMarker/50,yMarker/50),false);
            }
        }
        setNewFallingPiece();
        addKeyListener(this);
        setFocusable(true);

        timer = new Timer(500, this);
        timer.start();
    }
    public static void main(String[] args) {
        JFrame myGame = new JFrame("Tetris");
        myGame.setBounds(0,0, 500, 850);
        myGame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Tetris game = new Tetris();
        game.setBackground(Color.BLACK);
        myGame.getContentPane().add(game);
        myGame.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        autoDropPiece();
        checkForCompleteRows();
        deleteCompletedRows();
        resetRowChecker();
        checkIfGameIsOver();
        System.out.println("action performed");

    }
    @Override
    public void keyTyped(KeyEvent e) {
    }
    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()){
            case KeyEvent.VK_SPACE:
                pauseAndUnpause();
                break;
            case KeyEvent.VK_S:
                inputDropPiece();
                System.out.println("down");
                break;
            case KeyEvent.VK_D:
                moveRight();
                System.out.println("right");
                break;
            case KeyEvent.VK_A:
                moveLeft();
                System.out.println("left");
                break;
            case KeyEvent.VK_W:
                rotatePiece();
                System.out.println("rotate");
                break;
            case KeyEvent.VK_DOWN:
                inputDropPiece();
                System.out.println("Down");
                break;
            case KeyEvent.VK_UP:
                rotatePiece();
                System.out.println("Rotate");
                break;
            case KeyEvent.VK_LEFT:
                moveLeft();
                System.out.println("Left");
                break;
            case KeyEvent.VK_RIGHT:
                moveRight();
                System.out.println("Right");
                break;
        }
    }

    public void pauseAndUnpause() {
        if(gamePaused)
            timer.start();
        else if(!gamePaused)
            timer.stop();
        gamePaused= !gamePaused;
        repaint();

    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    //NEW PIECE

    //resets piece location and rotation and adds the piece that just fell to the array fallenPieces
    public void resetPiece() {
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            fallenPieces[s.getSquareLoc().y + changeY][s.getSquareLoc().x+changeX].setOccupied(true);
            fallenPieces[s.getSquareLoc().y + changeY][s.getSquareLoc().x+changeX].setSquareColor(s.getSquareColor());
            fallenPieces[s.getSquareLoc().y + changeY][s.getSquareLoc().x+changeX].setSquareLoc(new Point(s.getSquareLoc().x+changeX, s.getSquareLoc().y+changeY));
        }
        changeX = 0;
        changeY = 0;
        rotation = 0;
        setNewFallingPiece();
        repaint();
    }
    // generates a random piece that is set as the new falling Piece
    public void setNewFallingPiece(){
        int randomNumber = (int)((Math.random()*7)+1);
        switch(randomNumber) {
            case 1:
                fallingPiece = new OPiece();
                break;
            case 2:
                fallingPiece = new IPiece();
                break;
            case 3:
                fallingPiece = new LPiece();
                break;
            case 4:
                fallingPiece = new JPiece();
                break;
            case 5:
                fallingPiece = new TPiece();
                break;
            case 6:
                fallingPiece = new SPiece();
                break;
            case 7:
                fallingPiece = new ZPiece();
                break;
        }
    }

    //PIECE TRANSFORMATIONS

    // adds one to the rotation which changes the piece to the next configuration and checks if those squares are occupied
    public void rotatePiece() {
        if(gamePaused)
            return;
        boolean space = true;
        if(rotation>=3) {
            //check if at where i am going to rotate to is occupied
            for (Square s : fallingPiece.getPieceConfigurations()[0]){
                if(s.getSquareLoc().x + changeX < 0) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().x + changeX > 9) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().y+changeY > 15) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().y+changeY <0) {
                    space = false;
                    break;
                }
                if(fallenPieces[s.getSquareLoc().y+changeY][s.getSquareLoc().x+changeX].isOccupied()) {
                    space = false;
                    break;
                }
            }
            if(space) {
                rotation = 0;
                repaint();
            }
        }
        else{
            for (Square s : fallingPiece.getPieceConfigurations()[rotation+1]){
                if(s.getSquareLoc().x + changeX < 0) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().x + changeX > 9) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().y+changeY > 15) {
                    space = false;
                    break;
                }
                if(s.getSquareLoc().y+changeY <0) {
                    space = false;
                    break;
                }
                if(fallenPieces[s.getSquareLoc().y+changeY][s.getSquareLoc().x+changeX].isOccupied()) {
                    space = false;
                    break;
                }
            }
            if(space) {
                rotation++;
                repaint();
            }
        }
    }
    //uses a changeX variable to determine whether or not there is space to move the piece one
    // left and subtracts one from the change x variable if that is the case
    public void moveLeft(){
        if(gamePaused)
            return;
        boolean leftSpace = true;
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            if (s.getSquareLoc().x + changeX <= 0) {
                leftSpace = false;
                break;
            }
            if(fallenPieces[s.getSquareLoc().y+changeY][s.getSquareLoc().x+changeX-1].isOccupied()) {
                leftSpace = false;
                break;
            }
        }
            if(leftSpace){
            changeX-=1;
            repaint();
        }
    }


    public void moveRight(){
        if(gamePaused)
            return;
        boolean rightSpace = true;
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            if(s.getSquareLoc().x + changeX >=9){
                rightSpace= false;
                break;
            }
            if(fallenPieces[s.getSquareLoc().y+changeY][s.getSquareLoc().x+changeX+1].isOccupied()) {
                rightSpace = false;
                break;
            }
        }
        if(rightSpace){
            changeX+=1;
            repaint();
        }
    }
    //This is the command for when the player wants to speed up how fast the piece falls and add to their score
    // checks if there is space to move down and adds one to the changeY variable if there is space
    public void inputDropPiece(){
        if(gamePaused)
            return;
        boolean belowSpace = true;
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            if(s.getSquareLoc().y + changeY >=15){
                belowSpace = false;
                break;
            }
            if(fallenPieces[s.getSquareLoc().y+changeY+1][s.getSquareLoc().x+changeX].isOccupied()) {
                belowSpace = false;
                break;
            }
        }
        if(belowSpace) {
            changeY += 1;
            repaint();
            score++;
        }
    }
    //method that drops the piece down one if there is space. If there is no space it calls the method to start a new piece at the top
    public void autoDropPiece(){
        boolean belowSpace = true;
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            if(s.getSquareLoc().y + changeY >=15){
                belowSpace = false;
                break;
            }
            if(fallenPieces[s.getSquareLoc().y+changeY+1][s.getSquareLoc().x+changeX].isOccupied()) {
                belowSpace = false;
                break;
            }
        }
        if(belowSpace) {
            changeY += 1;
            repaint();
        }
        else
            resetPiece();
    }


    //checks if any of the squares above the top line are filled and if they are the game is over
    public void checkIfGameIsOver(){
        boolean topRowsOccupied = false;
        for(Square s: fallenPieces[0]){
            if(s.isOccupied()) {
                topRowsOccupied = true;
                break;
            }
        }
        for(Square s: fallenPieces[1]){
            if(s.isOccupied()) {
                topRowsOccupied = true;
                break;
            }
        }
        if(topRowsOccupied)
            gameOver = true;
    }

    //DELETING ROWS

    //Checks the whole board to see if any of the rows are filled and if they are sets the corresponding row in the rows array to true
    public void checkForCompleteRows(){
        for(int rowCounter = 0; rowCounter<16; rowCounter++){
            boolean rowFull = true;
            for(Square s: fallenPieces[rowCounter]){
                if (!s.isOccupied()) {
                    rowFull = false;
                    break;
                }
            }
            if(rowFull)
                rows[rowCounter] = true;
        }
    }
    //Deletes any rows that are marked true in the rows array by setting the color and occupancy of the square to that of the one above it
    // The top row is filled with empty, black squares
    public void deleteCompletedRows(){
        int rowsDeleted = 0;
        for(int rowCounter = 0; rowCounter<16;rowCounter++){
            if(rows[rowCounter]){
                for(int rowGuide = rowCounter;rowGuide>0; rowGuide--){
                    for(int columnGuide = 0; columnGuide<10; columnGuide++){
                        fallenPieces[rowGuide][columnGuide].setSquareColor(fallenPieces[rowGuide-1][columnGuide].getSquareColor());
                        fallenPieces[rowGuide][columnGuide].setOccupied(fallenPieces[rowGuide-1][columnGuide].isOccupied());
                    }
                    resetTopRow();
                }
                rowsDeleted++;
            }
        }
        repaint();
        if(rowsDeleted == 1)
            score+=40;
        else if(rowsDeleted==2)
            score+=100;
        else if(rowsDeleted==3)
            score+=400;
        else if(rowsDeleted>=4){
            score+=1200;
        }
    }

    //sets the top row to be only unoccupied, black squares
    public void resetTopRow() {
        for(Square s: fallenPieces[0]){
            s.setOccupied(false);
            s.setSquareColor(Color.black);
        }
    }
    //Resets the row array
    public void resetRowChecker() {
        for(int rowCounter = 0; rowCounter<16; rowCounter++){
            rows[rowCounter] = false;
        }
    }

    //DRAWING

    public void paintComponent(Graphics g){
        //draws the board and score if the game is not over
        if(!gameOver) {
            drawBoard(g);
            drawPiece(g);
            drawGrid(g);
            g.setColor(Color.white);
            g.drawLine(0, 100, 500, 100);
            drawScore(g);
            if(gamePaused)
                drawPause(g);
        }
        //draws GAME OVER if the game is over
        else{
            g.setColor(Color.black);
            g.fillRect(0,0,500,800);
            g.setColor(Color.red);
            g.setFont(new Font("Gill Sans", Font.BOLD, 70));
            g.drawString("GAME OVER", 20, 400);
        }
    }

    public void drawPause(Graphics g) {
        g.setColor(Color.white);
        g.fillRect(215,300,25,100);
        g.fillRect(260,300,25,100);
    }

    public void drawGrid(Graphics g) {
        g.setColor(Color.black);
        g.drawLine(0,50,500,50);
        for(int i = 150; i < 800; i+=50){
            g.drawLine(0,i,500,i);
        }
        for(int i = 0; i < 500; i+=50){
            g.drawLine(i,0,i,800);
        }
    }
    public void drawBoard(Graphics g){
        for(Square[] row: fallenPieces){
            for(Square s: row){
                g.setColor(s.getSquareColor());
                g.fillRect(coordinates[s.getSquareLoc().y][s.getSquareLoc().x].x, coordinates[s.getSquareLoc().y][s.getSquareLoc().x].y, 50,50);
            }
        }
    }
    public void drawScore(Graphics g){
        g.setColor(Color.white);
        g.setFont(new Font("Gill Sans", Font.BOLD, 24));
        g.drawString("Score: " + score, 5, 30);
    }
    //change to the array, switch x and y
    public void drawPiece(Graphics g){
        g.setColor(fallingPiece.getPieceConfigurations()[rotation][0].getSquareColor());
        for(Square s: fallingPiece.getPieceConfigurations()[rotation]){
            g.fillRect(coordinates[s.getSquareLoc().y + changeY][s.getSquareLoc().x+changeX].x,coordinates[s.getSquareLoc().y + changeY][s.getSquareLoc().x + changeX].y,50,50);
        }
    }
}
