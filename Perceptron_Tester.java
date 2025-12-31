import java.io.*;

public class Perceptron_Tester {
    /*
     * Description: This class is used to test the perceptron based on the weights from the training file.
     */
    BufferedReader weights_file;
    BufferedReader test_file;
    BufferedWriter save_file;
    String weights_filename;
    String test_filename;
    String save_filename;
    double[][] weights;
    double[] bias;
    int num_rows;
    int num_cols;
    int num_outputs;
    int num_pairs;
    String curr_sample;
    int[] signals;
    double threshold_theta;
    int[] expected;
    String curr_expected_letter;
    String curr_predicted_letter;
    int[] y_out;
    int num_correct = 0;

    public Perceptron_Tester(String weights_filename, String test_filename, String save_filename) {
        /*
         * Description: This constructor initializes the weights_filename, test_filename, and save_filename.
         * Parameters: String weights_filename, String test_filename, String save_filename
         * Returns: None
         */
        this.weights_filename = weights_filename;
        this.test_filename = test_filename;
        try {
            // set up files
            weights_file = new BufferedReader(new FileReader(weights_filename));
            test_file = new BufferedReader(new FileReader(test_filename));
            save_file = new BufferedWriter(new FileWriter(save_filename));
            initial_parse();
        } 
        catch (IOException e) {
            System.out.println("Error: IOException in the Perceptron Tester constructor\n");
            System.exit(-1);
        }
    }

    public void run() throws IOException{
        /*
         * Description: Runs the perceptron testing.
         * Parameters: None
         * Returns: None
         */
        parse_sample_weights();
        for (int i = 0; i < num_pairs; i++) {
            parse_sample_test();
            test();
            write();
        }
        save_file.write("Classification Accuracy: " + (double)num_correct/num_pairs * 100 + "%\n");
        weights_file.close();
        test_file.close();
        save_file.close();
    }

    final void initial_parse() throws IOException {
        /*
         * Description: This method parses the weights file and test file.
         * Parameters: None
         * Returns: None
         * Throws: IOException
         */

         // parse weights file
        String line = weights_file.readLine();
        num_rows = Integer.parseInt(line.trim());
        line = weights_file.readLine();
        num_cols = Integer.parseInt(line.trim());
        line = weights_file.readLine();
        num_outputs = Integer.parseInt(line.trim());
        line = weights_file.readLine();
        num_pairs = Integer.parseInt(line.trim());
        threshold_theta = Double.parseDouble(weights_file.readLine().trim());
        weights_file.readLine(); // skip empty line

        // parse test file
        test_file.readLine(); // skip uneeded lines
        test_file.readLine(); 
        test_file.readLine(); 
        test_file.readLine(); 
        test_file.readLine();
    }

    final void test() {
        /*
         * Description: This method tests the perceptron using the weights from the weights file.
         * Parameters: None
         * Returns: None
         */
        double[] y_in = new double[num_outputs];
        y_out = new int[num_outputs];
        // loop through each output and calculate the y_in for it and y_out
        for (int i = 0; i < num_outputs; i++) {
            y_in[i] = bias[i];
            for (int j = 0; j < num_cols * num_rows; j++) {
                y_in[i] += signals[j] * weights[j][i];
            }
            if (y_in[i] > threshold_theta) {
                y_out[i] = 1;
            }
            else if (y_in[i] < -threshold_theta) {
                y_out[i] = -1;
            }
            else {
                y_out[i] = 0;
            }
        }
    }

    final void write() throws IOException {
        /*
         * Description: This method writes to the save_file in an organized format.
         * Parameters: None
         * Returns: None
         */
        save_file.write("Actual Output:\n");
        save_file.write(curr_expected_letter.substring(0,1) + "\n");
        for (int i = 0; i < num_outputs; i++) {
            save_file.write(expected[i] + " ");
        }
        save_file.write("\n");
        save_file.write("Classified Output:\n");
        calculate_letter();
        save_file.write(curr_predicted_letter + "\n");
        for (int i = 0; i < num_outputs; i++) {
            save_file.write(y_out[i] + " ");
        }
        save_file.write("\n\n");
        if (curr_expected_letter.substring(0,1).equals(curr_predicted_letter)) {
            num_correct++;
        }
    }

    final void calculate_letter() {
        /*
         * Description: Calculates the letter based on the y_out values.
         * Parameters: None
         * Returns: None
         */
        int count = 0;
        int index = -1;
        for (int i = 0; i < num_outputs; i++) {
            if (y_out[i] == 1) {
                count++;
                index = i;
            }
        }
        if (count == 1) {
            curr_predicted_letter = calculate_letter(index);
        }
        else {
            curr_predicted_letter = "Undecided";
        }
    }

    final String calculate_letter(int index) {
        /*
         * Description: Calculates the letter based on the index. (Overloaded method)
         * Parameters: int index
         * Returns: String
         */
        if (index == 0) {
            return "A";
        }
        else if (index == 1) {
            return "B";
        }
        else if (index == 2) {
            return "C";
        }
        else if (index == 3) {
            return "D";
        }
        else if (index == 4) {
            return "E";
        }
        // test/sample data skip FGHI for some reason
        else if (index == 5) {
            return "J";
        }
        else if (index == 6) {
            return "K";
        }
        else {
            return "Undecided";
        }
    }

    final void parse_sample_test() throws IOException {
        /*
         * Description: Parses the test file
         * Parameters: None
         * Returns: None
         */
        String[] vals = {};
        int count = 0;
        signals = new int[num_cols*num_rows];
        for (int i = 0; i < num_rows; i++) { 
            vals = test_file.readLine().trim().split("\\s+"); // split by 1 or more spaces
            for (int j = 0; j < num_cols; j++) {
                signals[count] = Integer.parseInt(vals[j].trim());
                count++;
            }
        }
        expected = new int[num_outputs];
        test_file.readLine(); // skip empty line
        vals = test_file.readLine().trim().split("\\s+");
        for (int i = 0; i < num_outputs; i++) {
            expected[i] = Integer.parseInt(vals[i].trim());
        }
        curr_expected_letter = test_file.readLine(); // skip empty line
        test_file.readLine(); // skip empty line
    }

    final void parse_sample_weights() throws IOException {
        /*
         * Description: Parses the weights file
         * Parameters: None
         * Returns: None
         */
        String line;
        weights = new double[num_rows * num_cols][num_outputs];
        bias = new double[num_outputs];
        for (int i = 0; i < num_outputs; i++) {
            line = weights_file.readLine();
            String[] vals = line.split(" ");
            for (int j = 0; j < num_rows * num_cols; j++) {
                weights[j][i] = Double.parseDouble(vals[j]);
            }
            line = weights_file.readLine();
            bias[i] = Double.parseDouble(line.trim());
        }
    }
}
