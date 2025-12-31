import java.util.*;

class Main {
    /*
     * Description: Main class that takes in user input and then trains or tests the perceptron.
     */
    public static void main(String[] args) {
        /*
         * Description: Main method that starts the main loop and initializes the Scanner object
         * Parameters: String[] args
         * Returns: None
         */
        Scanner kb = new Scanner(System.in);
        while (true) {
            main_loop(kb);
        }
    }

    public static void main_loop(Scanner kb) {
        /*
         * Description: Main loop that takes in user input.
         * Parameters: Scanner kb
         * Returns: None
         */
        int user_input = 0;
        while (user_input != 1 && user_input != 2 && user_input != 3) {
            System.out.println("Welcome to our first neural network - A Perceptron Net!");
            System.out.println("1) Enter 1 to train the net on a data file");
            System.out.println("2) Enter 2 to test the net on a data file");
            System.out.println("3) Enter 3 to quit");
            try {
                user_input = kb.nextInt();
            } 
            catch (Exception e) {
                kb.next(); // clear the input
            }
        } 

        if (user_input == 1) {
            kb.nextLine(); // clear the input
            train(kb);
        } else if (user_input == 2) {
            kb.nextLine(); // clear the input
            test(kb);
        } else {
            // 3 was selected so exit the program
            kb.close();
            System.exit(1);
        }
    }

    public static void train(Scanner kb) {
        /*
         * Description: Takes in user input to train the perceptron.
         * Parameters: Scanner kb
         * Returns: None
         */
        String filename = "";
        int weights = 0;
        int num_epochs = 0;
        String save_filename = "";
        double learning_rate = 0;
        double threshold_theta = 0;
        double weight_threshold = 0;


        System.out.println("Enter the training data file name:");
        filename = kb.nextLine();
        System.out.println("Enter 0 to initialize weights to 0, enter 1 to initialize weights to random values between -0.5 and 0.5:");
        try {
            weights = kb.nextInt();
        } 
        catch (Exception e) {
            kb.next(); // clear the input
        }
        System.out.println("Enter the maximum number of training epochs:");
        try {
            num_epochs = kb.nextInt();
        } 
        catch (Exception e) {
            kb.next(); // clear the input
        }
        kb.nextLine(); // clear input
        System.out.println("Enter a file name to save the trained weight values:");
        save_filename = kb.nextLine();
        System.out.println("Enter the learning rate alpha from 0 to 1 but not including 0:");
        try {
            learning_rate = kb.nextDouble();
            if (learning_rate == 0) {
                System.out.println("Learning rate cannot be 0. Please enter a value between 0 and 1.");
                learning_rate = kb.nextDouble();
            }
            else if (learning_rate < 0 || learning_rate > 1) {
                System.out.println("Learning rate must be between 0 and 1. Please enter a value between 0 and 1.");
                learning_rate = kb.nextDouble();
            }
        } 
        catch (Exception e) {
            kb.next(); // clear the input
        }
        System.out.println("Enter the threshold theta:");
        try {
            threshold_theta = kb.nextDouble();
        } 
        catch (Exception e) {
            kb.next(); // clear the input
        }
        System.out.println("Enter the threshold to be used for measuring weight changes:");
        try {
            weight_threshold = kb.nextDouble();
        } 
        catch (Exception e) {
            kb.next(); // clear the input
        }
        Perceptron perceptron = new Perceptron(filename, weights, num_epochs, save_filename, learning_rate, threshold_theta, weight_threshold);
        perceptron.run();
    }

    public static void test(Scanner kb) {
        /*
         * Description: Takes in user input to test the perceptron.
         * Parameters: Scanner kb
         * Returns: None
         */
        String weights_filename = "";
        String test_filename = "";
        String save_filename = "";
        System.out.println("Enter trained net weight file name:");
        weights_filename = kb.nextLine();
        System.out.println("Enter the testing/deploying dataset file name:");
        test_filename = kb.nextLine();
        System.out.println("Enter a file name to save the testing/deploying results:");
        save_filename = kb.nextLine();
        Perceptron_Tester tester = new Perceptron_Tester(weights_filename, test_filename, save_filename);      
        try {
            tester.run();  
        }
        catch (Exception e) {
            System.exit(-2);
        }
    }
}