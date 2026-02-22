package corewar.test.testcontrol;

import corewar.controler.control.MathParser;

public class TestMathParser {
    public static void test() {
     
        int result = MathParser.expressionParser("2 + 3");
        assert result == 5 : "Expected 5, got " + result;

       
        result = MathParser.expressionParser("10 - 3");
        assert result == 7 : "Expected 7, got " + result;

     
        result = MathParser.expressionParser("3 * 3");
        assert result == 9 : "Expected 9, got " + result;

        result = MathParser.expressionParser("9 / 3");
        assert result == 3 : "Expected 3, got " + result;

   
        result = MathParser.expressionParser("2 + 3 * 3");
        assert result == 11 : "Expected 11, got " + result;

     
        result = MathParser.expressionParser("(2 + 3) * 3");
        assert result == 15 : "Expected 15, got " + result;

       
        result = MathParser.expressionParser("2 + 3 * (2 + 3)");
        assert result == 17 : "Expected 17, got " + result;

        System.out.println("TestMathParser passed.");
    }

 
}

