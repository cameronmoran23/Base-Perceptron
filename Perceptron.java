import java.io.*;

public class Perceptron { 
    /*
     * Description: Perceptron class that is trained based on an input training file.
     */
    String filename;
    int weights;
    int num_epochs;
    String save_filename;
    double learning_rate;
    double threshold_theta; 
    double weight_threshold;
    BufferedReader file;
    BufferedWriter save_file;
    int num_rows;
    int num_cols;
    int num_outputs;
    int num_pairs;
    int[] signals;
    int[] expected;
    double[][] weights_matrix;
    double[] bias;
    double[] y_in;
    double[] y_out;
    String curr_sample;
    boolean converged = false;
    int epoch = 0;
    double max_weight_change = 0;


    public Perceptron(String filename, int weights, int num_epochs, String save_filename, double learning_rate, double threshold_theta, double weight_threshold) {
        /*
         * Description: Constructor for the Perceptron class.
         * Parameters: String filename, int weights, int num_epochs, String save_filename, double learning_rate, double threshold_theta, double weight_threshold
         * Returns: None
         */
        this.filename = filename;
        this.weights = weights;
        this.num_epochs = num_epochs;
        this.save_filename = save_filename;
        this.learning_rate = learning_rate;
        this.threshold_theta = threshold_theta;
        this.weight_threshold = weight_threshold;
    }

    public void run() {
        /*
         * Description: Runs the perceptron training.
         * Parameters: None
         * Returns: None
         */
        try {
            setup_file();
            parse_file();
            initial_write();
            initialize_weights();
            set_bias();
            while (epoch < num_epochs && !converged) {
                train();
                file = new BufferedReader(new FileReader(filename));
                parse_file();
            }
            save_results();
            save_file.close();
            System.out.println("\nTraining converged after " + epoch + " epochs.\n");
        } 
        catch (IOException e) {
            System.out.println("Error: IOException in the Perceptron.run() method.");
        }
    }
    
    final void setup_file() throws IOException {
        /*
         * Description: Sets up the file for reading and writing.
         * Parameters: None
         * Returns: None
         */
        file = new BufferedReader(new FileReader(filename));
        save_file = new BufferedWriter(new FileWriter(save_filename));
    }

    final void parse_file() throws IOException {
        /*
         * Description: Parses the input file.
         * Parameters: None
         * Returns: None
         */
        String line = file.readLine(); 
        String[] vals = line.split("//"); 
        num_rows = Integer.parseInt(vals[0].trim()); 

        line = file.readLine();
        vals = line.split("//");
        num_cols = Integer.parseInt(vals[0].trim());

        line = file.readLine();
        vals = line.split("//");
        num_outputs = Integer.parseInt(vals[0].trim());

        line = file.readLine();
        vals = line.split("//");
        num_pairs = Integer.parseInt(vals[0].trim());
        signals = new int[num_cols*num_rows];
    }

    final void initial_write() throws IOException{
        /*
         * Description: Writes the initial values to the save file.
         * Parameters: None
         * Returns: None
         */
        save_file.write(num_rows + "\n");
        save_file.write(num_cols + "\n");
        save_file.write(num_outputs + "\n");
        save_file.write(num_pairs + "\n");
        save_file.write(threshold_theta + "\n\n");
    }

    final void train() throws IOException {
        /*
         * Description: Trains the perceptron.
         * Parameters: None
         * Returns: None
         */
        epoch++;
        max_weight_change = 0;
        for (int i = 0; i < num_pairs; i++) { 
            file.readLine(); // skip empty line
            train_sample();
        }
        if (max_weight_change < weight_threshold) {
            converged = true;
        }
        file.close();
    }

    final void train_sample() throws IOException {
        /*
         * Description: Trains a single sample.
         * Parameters: None
         * Returns: None
         */
        String[] vals = {};
        int count = 0;
        for (int i = 0; i < num_rows; i++) { 
            vals = file.readLine().trim().split("\\s+"); // split by 1 or more spaces
            for (int j = 0; j < num_cols; j++) {
                signals[count] = Integer.parseInt(vals[j].trim());
                count++;
            }
        }

        file.readLine(); // skip empty line
        // parse expected values
        vals = file.readLine().trim().split("\\s+");
        expected = new int[num_outputs];
        for (int i = 0; i < num_outputs; i++) {
            expected[i] = Integer.parseInt(vals[i].trim());
        }

        curr_sample = file.readLine(); 

        y_in = new double[num_outputs];
        y_out = new double[num_outputs];

        for (int i = 0; i < num_outputs; i++) {
            y_in[i] = bias[i];
            for (int j = 0; j < num_cols * num_rows; j++) {
                // calculate y_in array
                y_in[i] += signals[j] * weights_matrix[j][i];
            }
            // calculate y_out array
            if (y_in[i] > threshold_theta) {
                y_out[i] = 1;
            }
            else if (y_in[i] < -threshold_theta) {
                y_out[i] = -1;
            }
            else {
                y_out[i] = 0;
            }
            // update if y_out is not equal to expected
            if (y_out[i] != expected[i]) {
                for (int j = 0; j < num_cols * num_rows; j++) {
                    weights_matrix[j][i] += learning_rate * expected[i]  * signals[j];
                    // keep track of max weight change to compare to weight threshold provided by user
                    max_weight_change = Math.max(max_weight_change, Math.abs(learning_rate * expected[i] * signals[j]));
                }
                bias[i] += learning_rate * expected[i];
                max_weight_change = Math.max(max_weight_change, Math.abs(learning_rate * expected[i]));
            }
        }
    }

    final void save_results() throws IOException {
        /*
         * Description: Saves the results of the training.
         * Parameters: None
         * Returns: None
         */
        for (int i = 0; i < num_outputs; i++) {
            for (int j = 0; j < num_cols * num_rows; j++) {
                save_file.write(weights_matrix[j][i] + " ");
            }
            save_file.write("\n");
            save_file.write(bias[i] + "\n");
        }
    }

    final void set_bias() {
        /*
         * Description: Sets the bias values.
         * Parameters: None
         * Returns: None
         */
        bias = new double[num_outputs];
        for (int i = 0; i < num_outputs; i++) {
            bias[i] = 0;
        }
    }

    final void initialize_weights() {
        /*
         * Description: Initializes the weights.
         * Parameters: None
         * Returns: None
         */
        weights_matrix = new double[num_cols*num_rows][num_outputs];
        if (weights == 0) {
            for (int i = 0; i < num_cols*num_rows; i++) {
                for (int j = 0; j < num_outputs; j++) {
                    weights_matrix[i][j] = 0;
                }
            }
        }
        else {
            for (int i = 0; i < num_cols*num_rows; i++) {
                for (int j = 0; j < num_outputs; j++) {
                    // if weights is 1, initialize weights to random values between -0.5 and 0.5
                    weights_matrix[i][j] = (Math.random() - 0.5);
                }
            }
        }
        
    }
}
