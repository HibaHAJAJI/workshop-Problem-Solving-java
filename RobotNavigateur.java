import java.util.Scanner;

public class RobotNavigateur {
public  static void main(String args[]){
    Scanner num=new Scanner(System.in);
   System.out.println("entrer le nombre nom de l'unite \n UP:1 \n DOWN:2 \n LEFT:3 \n RIGHT:4 \n ENTER :");
   int n=num.nextInt();
   int x=0;
   int y=0;
 for(int i=0;i<=n;i--) {
         switch (n) {
             case 1:
                 x++;
                 break;
             case 2:
                 x--;
                 break;
             case 3:
                 y++;
                 break;
             case 4:
                 y--;
                 break;

         }
     }
    if (x == 0 && y == 0)
   System.out.println(x+" "+y);
}
}
