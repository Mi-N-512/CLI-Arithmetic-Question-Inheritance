/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Contributor
 */
public class ExcecuteMethodMathQuestions {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        AdditionQuestion addQ = new AdditionQuestion("Sum of 2 random values?");
        SubtractionQuestion subQ = new SubtractionQuestion("Diffrence between 2 random values?");
        
        System.out.println(addQ.question);
        System.out.println(addQ.getAnswer());
        System.out.println(subQ.question);
        System.out.println(subQ.getAnswer());
        
        
    }
    
}
