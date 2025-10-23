public class JavaRoll
{
 public String getRandomDice()
 {
   int face_value = (int)(Math.random() * 6);
   String dice_face = "";
   if (face_value == 0)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "|     | \n"+
                  "|  0  | \n"+
                  "|     | \n"+
                  " _____ \n";
   }
   else if (face_value == 1)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "|     | \n"+
                  "| 0 0 | \n"+
                  "|     | \n"+
                  " _____ \n";
   }
   else if (face_value == 2)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "|     | \n"+
                  "| 0 0 | \n"+
                  "|  0  | \n"+
                  " _____ \n";
   }
   else if (face_value == 3)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "|  0  | \n"+
                  "| 0 0 | \n"+
                  "|  0  | \n"+
                  " _____ \n";
   }   
   else if (face_value == 4)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "| 0 0 | \n"+
                  "| 0 0 | \n"+
                  "|  0  | \n"+
                  " _____ \n";
   } 
   else if (face_value == 5)
   {
       dice_face = " _____ \n"+
                    "      \n"+
                  "| 0 0 | \n"+
                  "| 0 0 | \n"+
                  "| 0 0 | \n"+
                  " _____ \n";
   }
   return dice_face;
}

 public String rollDice(String statement)
 {
    String dice = "";        
    dice = getRandomDice();     
    return dice;
 }

public static void main(String[] args)
  {
      JavaRoll dice = new JavaRoll();
      System.out.println(dice.rollDice(""));
      System.out.println(dice.rollDice(""));
    }
}
