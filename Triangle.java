import java.util.Scanner;

/**
 * Makes triangle instances, and enables the user to customize their triangle 
 * in several ways
 * 1. Makes 3 separate triangle instances, with the third opting the user in to enter input (2 of these triangle outputs are printed out)
 * 2. Scanner object is made, asks the user for input on the name, base and height
 * 3. Third triangle output is printed out
 *
 * @author Thomas Dang
 * @version 1.0
 * @since 10/6/2025
 */
public class Triangle
{
    private String name;
    private double base, height;
    
    //No constructors
    public Triangle(){
        name = "Unknown";
        base = 0;
        height = 0;
    }
/**   
 *  @param name
 *  @param base
 *  @param height
 */
    public Triangle (String inName, double inBase, double inHeight){
        name = inName;
        base = inBase;
        height = inHeight;
    }
/**   
 *  @return void
 */
    public void writeOutput(){
        System.out.println("Triangle name is: " + name);
        System.out.printf("Triangle base is: %.1f \n", base);
        System.out.printf("Triangle height is: %.1f \n", height);
        System.out.printf("Triangle area is: %.1f \n", getArea());
    }
/**   
 *  @return computes the area of a triangle
 */
    private double getArea(){
        return 0.5 * base * height;
    }
    
/**   
 *  @param String name
 *  @return void
 */
    public void setName(String newName){
        name = newName;
    }
/**   
 *  @param String base
 *  @return void
 */
    public void setBase(double newBase){
        base = newBase;
    }
/**   
 *  @param String height
 *  @return void
 */
    public void setHeight(double newHeight){
        height = newHeight;
    }
/**   
 *  @return void
 */
    public void readInput(){
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter the triangle's name: ");
        name = keyboard.nextLine();
        System.out.println("Enter the triangle's base: ");
        base = keyboard.nextDouble();     
        System.out.println("Enter the triangle's height: ");
        height = keyboard.nextDouble();            
    }
    
    
}