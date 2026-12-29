package main;

import validation.ValidatorDroneProgram;

import java.util.List;

// USED ONLY FOR TESTING PURPOSES -- will be deleted afterwards
public class Main {
    public static void main(String[] args) {
        String filePath="lprog/us346/drone_test_semantic_wrong.txt";
        //String filePath="lprog/us346/drone_test_incorrect.txt";
        //String filePath="lprog/us346/drone_test_correct.txt";
        /*
        ValidatorDroneProgram valid=new ValidatorDroneProgram();
        List<String> allErrors=valid.validateDroneProgram(filePath);

        if (!allErrors.isEmpty()) {
            for (String message : allErrors) {
                System.out.println(message);
            }
        } else {
            System.out.println("No errors found!");
        }
         */
    }
}
