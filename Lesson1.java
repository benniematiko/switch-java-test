public class Lesson1 {

  public static void main(String[] args){


    int score = 4;
   

    switch (score) {
      case 1: 
        System.out.println("You got an A");
        break;
      case 2: 
       System.out.println("You got an B");
        break;
      case 3: 
        System.out.println("You got an C");
        break;
      case 4: 
        System.out.println("You got an D");
        break;
      case 5: 
        System.out.println("You got an E");
        break;
      case 6: 
        System.out.println("You got failed");
        break;
      default: 
        System.out.println("Invalid grade");

    }


  }


}