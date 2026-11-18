
import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.awt.event.*;
import java.util.*;

public class Main extends JFrame implements KeyListener,MouseListener{


    static int fps = 100;

    Ant ant = new Ant(new Point(0,0),this);

    Grid grid = new Grid(ant,this);
    
    int goToFrame = 0;

    boolean pause = false;

    boolean tick = false;

    boolean right = false;
    boolean left = false;
    boolean up = false;
    boolean down = false;

    BufferedImage img = new BufferedImage(2000,2000,BufferedImage.TYPE_INT_RGB);

    public static void main(String[] args) {
        new Main();
    }
    public Main(){

        init(this);
    
        while (true){
            
            
            
            //
            cammove();
            if(!pause){
                if(goToFrame==0){
                    mainloop();
                }else{
                    for (int i = 0;i<goToFrame;i++)mainloop();
                    pause=true;
                }
            }else{
                if(tick){
                mainloop();

               }
            tick = false; 
            }
            repaint();
            try {
                Thread.sleep(1000/fps);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

    }
   
    public void mainloop() {
        ant.antmove();
    }
public void init(JFrame f){
        frameInit(f);
        buttonInit(this);
        grid.gridInit();
}

     public void frameInit(JFrame f){
        f.setLayout(new FlowLayout());
        f.setTitle("Langton's ant");
        f.setSize(1377,768);
        f.setExtendedState(MAXIMIZED_BOTH);

        f.addKeyListener(this);
        f.addMouseListener(this);
        f.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
        setVisible(true);
    }
    


    public void cammove(){
        if(up)grid.offsety++;
        if(right)grid.offsetx--;
        if(left)grid.offsetx++;
        if(down)grid.offsety--;
    }
    
    @Override
    public void paint(Graphics g) {

        drawImg();
        g.drawImage(img,0,0,this);

    }
    public void drawImg(){

        Graphics g = img.getGraphics();
        g.setColor(Color.white);
        g.fillRect(0,0,getWidth(),getHeight());
           
        if(grid.gridon){
        for (int x = (int)0;x<grid.gridsX+1;x++){         
            for (int y = (int)0;y<grid.gridsY+1;y++){
                g.setColor(Color.black);
                g.drawRect(x*block.width,y*block.height,block.width,block.height);    
            }
        }
    }


        grid.gridpaint(g);


        ant.antpaint(g);

    
    }


    @Override
    public void keyTyped(KeyEvent e){}

    @Override
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode()==KeyEvent.VK_W)up=true;
        if(e.getKeyCode()==KeyEvent.VK_A)left=true;
        if(e.getKeyCode()==KeyEvent.VK_S)down=true;
        if(e.getKeyCode()==KeyEvent.VK_D)right=true;
        if(e.getKeyCode()==KeyEvent.VK_E&&pause)tick=true;
        if(e.getKeyCode()==KeyEvent.VK_SPACE)pause=!pause;       
    }

    @Override
    public void keyReleased(KeyEvent e){
        if(e.getKeyCode()==KeyEvent.VK_W)up=false;
        if(e.getKeyCode()==KeyEvent.VK_A)left=false;
        if(e.getKeyCode()==KeyEvent.VK_S)down=false;
        if(e.getKeyCode()==KeyEvent.VK_D)right=false;
    }



    @Override
    public void mousePressed(MouseEvent e) {
        int mx = (this.getMousePosition().x/grid.bs)-grid.offsetx;
        int my = (this.getMousePosition().y/grid.bs)-grid.offsety;
        int aisIn=0;
        boolean nx = false;
        boolean ny = false;
    if(mx<0&&my>0){
        aisIn = 1;
    }else if(mx<=0&&my<=0){
        aisIn = 2;    
    }else if(mx>0&&my<0){
        aisIn = 3;    
    }else if(mx>=0&&my>=0){
        aisIn = 0;    
    }
    if(mx==0&&my==0)aisIn=0;
        
        if(mx<0){nx=true;
        }else{nx=false;}
        if(my<0){ny=true;
        }else{ny=false;}
        if(nx){mx*=-1;}
        if(ny){my*=-1;}
        grid.increaseGrid(new Point(mx,my),aisIn);
        grid.grid[aisIn].get(mx).get(my).state+=1;
        if(grid.grid[aisIn].get(mx).get(my).state==2)grid.grid[aisIn].get(mx).get(my).state=0;
        if(nx){mx*=-1;}
        if(ny){my*=-1;}
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        
    }


    @Override
    public void mouseReleased(MouseEvent e) {

    }


    @Override
    public void mouseEntered(MouseEvent e) {

    }


    @Override
    public void mouseExited(MouseEvent e) {

    }

 

public void buttonInit(Main m){

    Button b1 = new Button("increase box size");
        b1.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
        grid.bs++;

        int ox = grid.offsetx-(int)(grid.gridsX/2);
        int oy = grid.offsety-(int)(grid.gridsY/2);
        
        block.width = grid.bs;
        block.height = grid.bs;

        grid.gridsX = (int)(getWidth()/block.width);
        grid.gridsY = (int)(getHeight()/block.height);    

        
        grid.offsetx = (int)(grid.gridsX/2)+ox;
        grid.offsety = (int)(grid.gridsY/2)+oy;

        if(grid.gridsX<=100)grid.gridon=true; 
        }});
        add(b1);
        b1.setFocusable(false);

////////////////////////////////////////////

        Button b2 = new Button("decrease box size");
        b2.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
        grid.bs--;
        if(grid.bs==0)grid.bs++;
        int ox = grid.offsetx-(int)(grid.gridsX/2);
        int oy = grid.offsety-(int)(grid.gridsY/2);
        
        block.width = grid.bs;
        block.height = grid.bs;

        grid.gridsX = (int)(getWidth()/block.width);
        grid.gridsY = (int)(getHeight()/block.height);    
        if(grid.gridsX<=100){
grid.gridon=true; 
}else{grid.gridon=false;}        
        grid.offsetx = (int)(grid.gridsX/2)+ox;
        grid.offsety = (int)(grid.gridsY/2)+oy;


        }});
        add(b2);
        b2.setFocusable(false);

///////////////////////////////////////////////////////////

Button b3 = new Button("change fps");
        b3.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
        
        Scanner scan = new Scanner(System.in);
        System.out.println("EINGABE GESCHWINDIGKEIT(fps): ");
        b3.setLabel("shau terminal");        
        pause=true;
        fps = scan.nextInt();
        pause=false;
        b3.setLabel("change fps");        
        }});
        add(b3);
        b3.setFocusable(false);

    

///////////////////////////////////////////////////////////

Button b4 = new Button("restart");
        b4.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
            restart(m);
        }});
        add(b4);
        b4.setFocusable(false);



///////////////////////////////////////////////////////////

Button b5 = new Button("pause");
        b5.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){

            pause = !pause;    
            if(pause){
                b5.setLabel("resume");
            }else{
                b5.setLabel("pause");
            }
        }});
        add(b5);
        b5.setFocusable(false);

///////////////////////////////////////////////////////////

Button b6 = new Button("change next direction");
        b6.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
        
        Scanner scan = new Scanner(System.in);
        System.out.println("EINGABE nächste anfangsrichtung(fps): ");
        b6.setLabel("shau terminal");        
        pause=true;
        ant.startDir = scan.nextInt();
        pause=false;
        b6.setLabel("change next direction");      
        restart(m);
        }});
        add(b6);
        b6.setFocusable(false);
    
///////////////////////////////////////////////////////////


Button b7 = new Button("change next eule");
        b7.addActionListener(new ActionListener(){
        @Override
        public void actionPerformed(ActionEvent e){
        
        Scanner scan = new Scanner(System.in);
        System.out.println("EINGABE nächste regel(0-6): ");
        b7.setLabel("shau terminal");        
        pause=true;
        ant.startRule = scan.nextInt();
        pause=false;
        b7.setLabel("change next rule");      
        restart(m);
        }});
        add(b7);
        b7.setFocusable(false);
    
///////////////////////////////////////////////////////////

}
public void restart(Main m){
ant = new Ant(new Point(0,0),m);
            grid = new Grid(ant,m); 
            grid.gridInit();
}
}




