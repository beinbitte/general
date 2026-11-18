
import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.awt.event.*;
import java.util.*;
public class Ant{
    
    Point pos;
    boolean antNegX;
    boolean antNegY;
    int dir;
    int isIn;
    static int startDir=0;
    static int startRule=0;
    Main main;    
    
    public Ant(Point p,Main main){
        pos = p;
        this.main = main;
        dir=startDir;
        isIn=0;
        antNegX=false;
        antNegY=false;
    }

public void antmove() {
        //dir == 0 == up
        //dir == 1 == right
        //dir == 2 == down
        //dir == 3 == left
        
        switch(startRule){
            case 0:
                RL();
                break;
            case 1:
                RLR();
                break;
            case 2:
                LLRR();
                break;
            case 3:
                RLLR();
                break;
            case 4:
                LRRRRRLLR();
                break;
            case 5:
                LLRRRLRLRLLR();
                break;
            case 6:
                RRLLLRLLLRRR();
                break;
        }

        if(dir == 0){
            pos.y--;
        }else if (dir == 1){
            pos.x++;
        } else if (dir == 2) {
            pos.y++;
        }else {
            pos.x--;
        }

        checkneg();
        checkin();

        negatePos();
        main.grid.increaseGrid();
        negatePos();

    }
        public void checkneg(){
        if(pos.x<0){antNegX=true;
        }else{antNegX=false;}
        if(pos.y<0){antNegY=true;
        }else{antNegY=false;}

        }
        public void RL(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==0){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==1){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==2)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }
    public void negatePos(){
        if(antNegX){pos.x*=-1;}
        if(antNegY){pos.y*=-1;}
    }
    public void checkin(){
    checkneg();
    if(pos.x<0&&pos.y>0){
        isIn = 1;
    }else if(pos.x<=0&&pos.y<=0){
        isIn = 2;    
    }else if(pos.x>0&&pos.y<0){
        isIn = 3;    
    }else if(pos.x>=0&&pos.y>=0){
        isIn = 0;    
    }
    if(pos.x==0&&pos.y==0)isIn=0;
    }
    public void antpaint(Graphics g){
            g.setColor(Color.green);
        g.fillRect((int) (pos.x*block.width)+main.grid.offsetx*block.width, (int) (pos.y*block.height)+main.grid.offsety*block.height, (int) block.width, (int) block.height);
    }









public void RLR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==0||s==2){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==1){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==3)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }
        public void LLRR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==2||s==3){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==0||s==1){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==4)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }
public void RLLR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==0||s==3){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==2||s==1){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==4)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }
public void LRRRRRLLR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==1||s==2||s==3||s==4||s==5||s==8){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==0||s==6||s==7){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==9)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }

public void LLRRRLRLRLLR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==2||s==3||s==4||s==6||s==8||s==11){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==0||s==1||s==5||s==7||s==9||s==10){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==12)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }
public void RRLLLRLLLRRR(){
        checkin();
        checkneg();
        negatePos();
        int s = main.grid.grid[isIn].get(pos.x).get(pos.y).state;
            if(s==0||s==1||s==5||s==9||s==10||s==11){
            if(dir==3){
                dir=0;
            }else {
                dir++;
            }

        }else if(s==2||s==3||s==4||s==6||s==7||s==8){
            if(dir==0){
                dir=3;
            }else {
                dir--;
            }
        }

        main.grid.grid[isIn].get(pos.x).get(pos.y).state+=1;
        if(main.grid.grid[isIn].get(pos.x).get(pos.y).state==12)main.grid.grid[isIn].get(pos.x).get(pos.y).state=0;

        negatePos();
    }

}
