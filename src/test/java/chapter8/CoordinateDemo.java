/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chapter8;

/**
 *
 * @author heinpyaesone
 */
 class TwoD{
    int x,y;
    public TwoD(int x,int y)
    {
        this.x=x;
        this.y=y;
        System.out.println("TwoD constructer");
        
    }
   
            }
 class ThreeD extends TwoD{
        int z;
        public ThreeD(int x,int y,int z){
            super (x,y);
            this.z=z;
            System.out.println("Three D constructor");
        }
    

}
public class CoordinateDemo {
    public static void main(String[] args) {
        ThreeD obj=new ThreeD(2,5,19);
        System.out.println("x"+obj.x+"y"+obj.y+"z"+obj.z);
    }
    
}
