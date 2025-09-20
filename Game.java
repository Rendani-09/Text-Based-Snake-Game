import java.util.*;
import java.awt.Point;

public class Game{
    
    private MyArrayListHM<Point> snake;
    private int GridSize = 10;
    private Point SnakeFood;
    private int PlayerScore;
    private String SnakeDirection;
    private boolean GameOver;
    private Random random;
    private Scanner scanner;
    
    public Game(){
        
        snake = new MyArrayListHM<>();
        
        random = new Random();
        
        scanner = new Scanner(System.in);
        
        GameOver = false;
        
    }
    
    //Create a 10x10 game grid.
    public void displayGrid(){
        char[][] Grid = new char[GridSize][GridSize];
        
        //Show empty cells as . . 
        
        for(int i = 0; i < GridSize; i++){
            for(int j = 0; j < GridSize; j++){
                Grid[i][j] = '.';
            }
        }
        //Show food as *.
        Grid[SnakeFood.y][SnakeFood.x] = '*';
        
        Point SnakeHead = snake.get(0);
        
        //Show snake head as H, body as b.
        Grid[SnakeHead.y][SnakeHead.x] = 'H';
        
        for(int i = 1; i < snake.getSize(); i++){
            Point SnakeBody = snake.get(i);
            Grid[SnakeBody.y][SnakeBody.x] = 'b';
        }
        
        for(int i = 0; i < GridSize; i++){
            for(int j = 0; j < GridSize;j++){
                System.out.print(Grid[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Score: "+ PlayerScore);
    }
 
    //Initialize the snake:
    public void Initialize(){
        
        snake.clear();//Removing all the elements
        
        snake.add(0, new Point(GridSize/2,GridSize/2));
        
        SnakeDirection = "Left";
        
        PlayerScore = 0;
        
        SpawnSnakeFood();
        
        GameOver = false;
        
    }
    
    private void SpawnSnakeFood(){
        Point p;
        do{
            p = new Point(random.nextInt(GridSize), random.nextInt(GridSize));
        }
        while(snake.contains(p));
        SnakeFood = p;
    }
    
    //Allow the user to control the snake’s direction: 
    public void ControlSnake(String input){
        switch(input.toUpperCase()){
            case "W": SnakeDirection = "UP"; break;
            case "S": SnakeDirection = "DOWN"; break;
            case "A": SnakeDirection = "LEFT"; break;
            case "D": SnakeDirection = "RIGHT"; break;
        }
    }
    
    public void DirectSnake(){
        
        Point SnakeHead = snake.get(0);
        Point newSnakeHead = new Point(SnakeHead.x, SnakeHead.y);
        
        switch(SnakeDirection){
            case "UP": newSnakeHead.y--; break;
            case "DOWN": newSnakeHead.y++; break;
            case "LEFT": newSnakeHead.x--; break;
            case "RIGHT": newSnakeHead.x++; break;
        }
        
        //Game Over Condition: Snake runs into the walls (grid boundaries)
        if(newSnakeHead.x < 0){
            newSnakeHead.x = GridSize - 1;
        }
        else if (newSnakeHead.x >= GridSize){
            newSnakeHead.x = 0;
        }
        if(newSnakeHead.y < 0){
            newSnakeHead.y = GridSize - 1;
        }
        else if (newSnakeHead.y >= GridSize){
            newSnakeHead.y = 0;
        }
            
        //Game Over Condition: Snake runs into itself.
        for(int i = 0; i < snake.getSize(); i++){
           if(newSnakeHead.equals(snake.get(i))){
               GameOver = true;
               return;
           }
        }
        
        snake.add(0, newSnakeHead);
        
        if(newSnakeHead.equals(SnakeFood)){
            PlayerScore++;
            SpawnSnakeFood();
        }
        else{
            snake.remove(snake.getSize() - 1);
        }
    }

    public boolean isGameOver(){
        return GameOver;
    }   
}
