
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.awt.event.*;
import java.util.*;
public class Grid{

    int gridsX;
    int gridsY;
    static int offsetx = 180;
    static int offsety = 60;
    static int bs = 10;
    boolean gridon = false;
    Ant ant;
    Main main;
    ArrayList<ArrayList<block>>[] grid;
    public Grid(Ant a,Main main){
    ant=a;
    this.main=main; 
    grid = new ArrayList[4];
   }
    public void gridInit(){
        block.width = bs;
        block.height = bs;

        gridsX = (int)(main.getWidth()/block.width);
        gridsY = (int)(main.getHeight()/block.height);    
        
        offsetx = (int)(gridsX/2);
        offsety = (int)(gridsY/2);

        if(gridsX<=100){
            gridon=true;        
        }else{
            gridon=false;
        }
        for (int i = 0;i<grid.length;i++)grid[i] = new ArrayList<>();    



        increaseGrid();
}   
public void increaseGrid(){

               try{

        if(grid[ant.isIn].size()<=ant.pos.x){
            //System.out.println("increasing y");
            grid[ant.isIn].add(new ArrayList<>());
            increaseGrid();
        }
        else if(grid[ant.isIn].get(ant.pos.x).size()<=ant.pos.y){
            grid[ant.isIn].get(ant.pos.x).add(new block());
            increaseGrid();
        }
    
                }catch(IndexOutOfBoundsException e){System.out.println("BBBBBBBBBBBBBBBBBBBB");}
    }
public void increaseGrid(Point pos, int aisIn){

               try{

        if(grid[aisIn].size()<=pos.x){
            //System.out.println("increasing y");
            grid[aisIn].add(new ArrayList<>());
            increaseGrid(pos,aisIn);
        }
        else if(grid[aisIn].get(pos.x).size()<=pos.y){
            grid[aisIn].get(pos.x).add(new block());
            increaseGrid(pos,aisIn);
        }
    
                }catch(IndexOutOfBoundsException e){System.out.println("BBBBBBBBBBBBBBBBBBBB");}
    }

public void gridpaint(Graphics g){



         for (int x = 0;x>grid[1].size()*-1;x--){         
            for (int y = 0;y<grid[1].get(x*-1).size();y++){
                    try{


                        g.setColor(block.colors[grid[1].get(x*-1).get(y).state]);
                            g.fillRect((int)(x*block.width)+offsetx*block.width,(int)(y*block.height)+offsety*block.height,block.width,block.height);

  
                        
                    }catch(IndexOutOfBoundsException e){break;}
                }      
            }


         for (int x = 0;x>grid[2].size()*-1;x--){         
            for (int y = 0;y>grid[2].get(x*-1).size()*-1;y--){
                    try{


                        g.setColor(block.colors[grid[2].get(x*-1).get(y*-1).state]);
                            g.fillRect((int)(x*block.width)+offsetx*block.width,(int)(y*block.height)+offsety*block.height,block.width,block.height);


                        
                    }catch(IndexOutOfBoundsException e){break;}
                }      
            }

         for (int x = 0;x<grid[3].size();x++){         
            for (int y = 0;y>grid[3].get(x).size()*-1;y--){
                    try{

        
                            g.setColor(block.colors[grid[3].get(x).get(y*-1).state]);
                            g.fillRect((int)(x*block.width)+offsetx*block.width,(int)(y*block.height)+offsety*block.height,block.width,block.height);
        
                        
                        
                    }catch(IndexOutOfBoundsException e){break;}
                }      
            }
for (int x = 0;x<grid[0].size();x++){     
            for (int y = 0;y<grid[0].get(x).size();y++){   
                        try{
                        
                            g.setColor(block.colors[grid[0].get(x).get(y).state]);
                            g.fillRect((int)(x*block.width)+offsetx*block.width,(int)(y*block.height)+offsety*block.height,block.width,block.height);

                        
                    }catch(IndexOutOfBoundsException e){break;}
                
            }
}
}

}
