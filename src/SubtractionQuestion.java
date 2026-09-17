/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Contributor
 */
public class SubtractionQuestion extends MathQuestions{

    public SubtractionQuestion(String question) {
        super(question);
    }

    public int getAnswer(){
        int num1 = (int)(Math.random()*100+1);
        int num2 = (int)(Math.random()*100+1);
        return num1 - num2;
    }
}
