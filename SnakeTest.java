import java.util.*;

public class SnakeTest{
    
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);
        
        Game game = new Game();
        
        boolean playAgain = true;
        
        while (playAgain){
            game.Initialize();
            
            while(!game.isGameOver()){
                game.displayGrid();
                System.out.print("Select Direction(WASD):");
                String input = scanner.nextLine().trim();
                
                if(!input.isEmpty()){
                    game.ControlSnake(input);
                }
                game.DirectSnake();
            }
            
            System.out.println("Game Over!");
            System.out.print("Play Again? (Y/N): ");
            String response = scanner.nextLine().trim().toUpperCase();
            playAgain = response.equals("Y"); 
        }
        scanner.close();
    }
}
