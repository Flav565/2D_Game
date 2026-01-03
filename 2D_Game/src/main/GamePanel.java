package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import entity.Player;
import object.SuperObject;
import tile.TileManager;

public class GamePanel extends JPanel implements Runnable {

//SCREEN SETTINGS
	final int originalTileSize=16;  //16x16
	final int scale=3;  //16x3 e ben karakterin te u=duket me i madh 
    
	public final int tileSize=originalTileSize*scale; //48*48 tile
    public final int maxScreenCol=16; //pra vertikalisht 16 kolona
    public final int maxScreenRow=12; //horizontalisht 12 rreshta
    public final int screenWidth=tileSize*maxScreenCol; //768 pixels
    public final int screenHeight=tileSize*maxScreenRow; //576 pixels
    
    //WORLD SETTINGS
    public final int maxWorldCol = 66;
    public final int maxWorldRow = 67;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;
    
    //FPS
    int FPS = 60;
    
    TileManager tileM = new TileManager(this);
    KeyHandler keyH = new KeyHandler();
    Thread gameThread;//kontrollon rrjedhen e lojes po te mos perdoret thread loja mund te levize ngadale,te ngrije....
    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    public Player player = new Player(this, keyH);
    public SuperObject obj[] = new SuperObject[10];
    
    
//KRIJOJME KONSTRUKTORET ME PARAMETRA PER GAME PANEL
    public GamePanel() {
    	this.setPreferredSize(new Dimension(screenWidth, screenHeight));
    	this.setBackground(Color.black);
    	this.setDoubleBuffered(true); //Kjo parandalon dridhjen (flickering) në animacione dhe lojëra 2D
    	this.addKeyListener(keyH);
    	this.setFocusable(true);//with this, this GamePanel can be 'focused" to recieve key input
    	
    }
    
    public void setupGame() {
    	aSetter.setObject();
    }
    
    public void startGameThread() {
    	gameThread = new Thread(this);//ne kte rast this eshte contsr per kete klase
    	gameThread.start();
    }
    
    
	@Override
	//When an object implementing interface Runnable is used to create a thread,
	// starting the thread causes the object's run method to be called in that separately executing thread
	/*public void run() {
		
		while(gameThread != null) {

		 double drawInterval = 1000000000/FPS;  //0.01666 seconds
		 double nextDrawTime = System.nanoTime() + drawInterval;
			
			// 1 UPDATE: update information such as character positions
			update();//Even during a short key touch,the update() get's caled so many times and add 4(speed) to playerY each time
			
			
			
			repaint();// 2 DRAW: draw the screen with updated information
			
			
			
			try {
				double remainingTime = nextDrawTime - System.nanoTime();
				remainingTime = remainingTime/1000000;
				
				if(remainingTime <0) {
					remainingTime = 0;
				}
				
				Thread.sleep((long) remainingTime);

				nextDrawTime += drawInterval;
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	*/
	public void run() {
		
		double drawInterval = 1000000000/FPS;
		double delta = 0;  //sa frame kemi grumbulluar, pra nese ka kaluar mjaftueshem kohe per nje update
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0;
		int drawCount = 0;
		
	while(gameThread != null) {
		
		currentTime = System.nanoTime();
		
		delta += (currentTime - lastTime) / drawInterval;
		timer += (currentTime - lastTime);
		lastTime = currentTime;
		
	if(delta >= 1) {
		update();
		repaint();
		delta--;
		drawCount++;
	  }
	
	if(timer >= 1000000000) {
		System.out.println("FPS:" + drawCount);
		drawCount = 0;
		timer = 0;
	}
	}
   }
	
	public void update() {
	
		player.update();
	}
	
	public void paintComponent(Graphics g) { 
		
		super.paintComponent(g);
		
		Graphics2D g2=(Graphics2D)g; //graphics 2D class extends the Graphics class to provide more sophisticated control over geometry,
		//coordinate transformations, color managment, and text layout
		//TILE
		tileM.draw(g2);
		
		//OBJECT
		for(int i = 0; i < obj.length; i++) {
			if(obj[i] != null) {  //Check if the slot is not empty to avoid NullPointer error
				obj[i].draw(g2, this);
			}
		}
		
		//PLAYER
		player.draw(g2);
		
		g2.dispose();//mbyll objektin grafik pasi mbaron
	}
}
