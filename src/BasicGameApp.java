//Basic Game Application
//Version 2
// Basic Object, Image, Movement
// Astronaut moves to the right.
// Threaded

//K. Chun 8/2018

//*******************************************************************************
//Import Section
//Add Java libraries needed for the game
//import java.awt.Canvas;

//Graphics Libraries
import java.awt.Graphics2D;
import java.awt.image.BufferStrategy;
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;


//*******************************************************************************
// Class Definition Section

public class BasicGameApp implements Runnable {
	public int randXpos; //vary the spawn X location of characters
	public int randYpos; //vary the spawn Y location of character

   //Variable Definition Section
   //Declare the variables used in the program 
   //You can set their initial values too
   
   //Sets the width and height of the program window
	final int WIDTH = 1000;
	final int HEIGHT = 700;

   //Declare the variables needed for the graphics
	public JFrame frame;
	public Canvas canvas;
   public JPanel panel;
   
	public BufferStrategy bufferStrategy;
	public Image TatooinePic; //background
	public Image B1DroidPic;//character pic 1
	public Image MaulPic;//char pic 2
	public Image WattoPic;//char pic 3

   //Declare the objects used in the program
   //These are things that are made up of more than one variable type
	public Droid B1Droid; //character 1
	public Maul Maul1; //char 2
	public Watto Watto1; //char 3

   // Main method definition
   // This is the code that runs first and automatically
	public static void main(String[] args) {
		BasicGameApp ex = new BasicGameApp();   //creates a new instance of the game
		new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method  
	}


   // Constructor Method
   // This has the same name as the class
   // This section is the setup portion of the program
   // Initialize your variables and construct your program objects here.
	public BasicGameApp() {



      setUpGraphics();
       
      //variable and objects
      //create (construct) the objects needed for the game and load up 
		TatooinePic = Toolkit.getDefaultToolkit().getImage("TatooineBG.jpg");
		B1DroidPic = Toolkit.getDefaultToolkit().getImage("B1Droid.png");//load the picture
		MaulPic = Toolkit.getDefaultToolkit().getImage("DarthMaul.png");
		WattoPic = Toolkit.getDefaultToolkit().getImage("Watto.png");
		randXpos = (int) (Math.random() * 900) +1;
		randYpos = (int) (Math.random() * 700) +1;
		B1Droid = new Droid(randXpos,randYpos);
		randXpos = (int) (Math.random() * 900) +1;
		randYpos = (int) (Math.random() * 700) +1;
		Maul1 = new Maul(randXpos,randYpos);
		randXpos = (int) (Math.random() * 900) +1;
		randYpos = (int) (Math.random() * 700) +1;
		Watto1 = new Watto(randXpos,randYpos);





	}// BasicGameApp()

   
//*******************************************************************************
//User Method Section
//
// put your code to do things here.

   // main thread
   // this is the code that plays the game after you set things up
	public void run() {

      //for the moment we will loop things forever.
		while (true) {

         moveThings();  //move all the game objects
         render();  // paint the graphics
         pause(20); // sleep for 10 ms
		}
	}


	public void moveThings() {
		//calls the move( ) code in the objects
		B1Droid.move(); //in droid class
		Maul1.move(); //in maul class
		Watto1.move();//in watto class
		crashing();//interactions in motion

	}

	public void crashing (){
		if(Watto1.hitbox.intersects(B1Droid.hitbox) && Watto1.isCrashing==false && B1Droid.isAlive == true){
			B1Droid.isAlive = false;
		}//droid dies

		if(Watto1.hitbox.intersects(Maul1.hitbox) && Watto1.isCrashing==false && Maul1.isAlive==true){
			Watto1.dx = -Watto1.dx;
			Watto1.dy = -Watto1.dy;
			Maul1.dx = -Maul1.dx;
			Maul1.dy = -Maul1.dy;
		}//watto and maul bounce off eachother

		if(Maul1.hitbox.intersects(B1Droid.hitbox) && B1Droid.isAlive == false){
			B1Droid.isAlive = true;
		}//Droid is ressurected

	}//three interactions

   //Pauses or sleeps the computer for the amount specified in milliseconds
   public void pause(int time ){
   		//sleep
			try {
				Thread.sleep(time);
			} catch (InterruptedException e) {

			}
   }

   //Graphics setup method
   private void setUpGraphics() {
      frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.
   
      panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
      panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
      panel.setLayout(null);   //set the layout
   
      // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
      // and trap input events (Mouse and Keyboard events)
      canvas = new Canvas();  
      canvas.setBounds(0, 0, WIDTH, HEIGHT);
      canvas.setIgnoreRepaint(true);
   
      panel.add(canvas);  // adds the canvas to the panel.
   
      // frame operations
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
      frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
      frame.setResizable(false);   //makes it so the frame cannot be resized
      frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!
      
      // sets up things so the screen displays images nicely.
      canvas.createBufferStrategy(2);
      bufferStrategy = canvas.getBufferStrategy();
      canvas.requestFocus();
      System.out.println("DONE graphic setup");
   
   }


	//paints things on the screen using bufferStrategy
	private void render() {
		Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
		g.clearRect(0, 0, WIDTH, HEIGHT);

      //draw the image of the astronaut
		g.drawImage(TatooinePic, 0, 0, WIDTH, HEIGHT, null);
		if(B1Droid.isAlive == true){
		g.drawImage(B1DroidPic, B1Droid.xpos, B1Droid.ypos, B1Droid.width, B1Droid.height, null);
		}
		g.drawImage(MaulPic, Maul1.xpos, Maul1.ypos, Maul1.width, Maul1.height, null);
		g.drawImage(WattoPic, Watto1.xpos, Watto1.ypos, Watto1.width, Watto1.height, null);
		g.drawRect(Watto1.hitbox.x, Watto1.hitbox.y, Watto1.hitbox.width, Watto1.hitbox.height);
		g.drawRect(Maul1.hitbox.x, Maul1.hitbox.y, Maul1.hitbox.width, Maul1.hitbox.height);
		g.drawRect(B1Droid.hitbox.x, B1Droid.hitbox.y, B1Droid.hitbox.width, B1Droid.hitbox.height);

		g.dispose();

		bufferStrategy.show();
	}
}