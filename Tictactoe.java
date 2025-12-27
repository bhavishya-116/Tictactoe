import java.util.Scanner;
public class Tictactoe {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        char p1='1',p2='2',p3='3',p4='4',p5='5',p6='6',p7='7',p8='8',p9='9';
        char player='X';
        for(int i=0;i<9;i++){
            System.out.println("board");
            System.out.println("-----------");
            System.out.println(p1+" | "+p2+" | "+p3+" | ");
            System.out.println("-----------");
            System.out.println(p4+" | "+p5+" | "+p6+" | ");
            System.out.println("-----------");
            System.out.println(p7+" | "+p8+" | "+p9+" | ");
            System.out.println("-----------");
            System.out.println("player "+player+",enter position 1 to 9:");
            int pos=sc.nextInt();
            if(pos==1)
             System.out.println(p1=player);
            else if(pos==2)
             System.out.println(p1=player);
            else if(pos==3)
             System.out.println(p3=player);
            else if(pos==4)
             System.out.println(p4=player);
            else if(pos==5)
             System.out.println(p5=player);
            else if(pos==6)
             System.out.println(p6=player);
            else if(pos==7)
             System.out.println(p7=player);
            else if(pos==8)
             System.out.println(p8=player);
            else if(pos==9)
             System.out.println(p9=player);
             if(
                (p1==p2 && p2==p3) ||
                (p4==p5 && p5==p6) ||
                (p7==p8 && p8==p9) ||
                (p1==p4 && p4==p7) ||  //condition checkings
                (p2==p5 && p5==p8) ||
                (p3==p6 && p6==p9) ||
                (p1==p5 && p5==p9) ||
                (p3==p5 && p5==p7) 
             )
             {
                System.out.println("player "+player+" wins!!");
                break;
             }
             player=(player=='X')?'O':'X'; //ternary operator
        }
    }
    
}
