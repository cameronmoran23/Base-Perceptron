# Perceptron Neural Network

This project implements a simple Perceptron neural network from scratch in Java. No libraries or frameworks are used that significantly simplify the overall structure of the code. The Perceptron is trained using the perceptron learning rule and can classify linearly separable patterns.

## Features

- **Training Mode**: Train the perceptron on custom datasets with configurable parameters
- **Testing Mode**: Test trained models on new data to evaluate performance
- **Flexible Initialization**: Choose between zero initialization or random weight initialization (-0.5 to 0.5)
- **Convergence Detection**: Automatically stops training when weight changes fall below a threshold
- **Configurable Hyperparameters**: Customize learning rate, activation threshold, and weight threshold
- **Model Persistence**: Save and load trained weights for reuse

## Project Structure

```
Perceptron/
├── Main.java                    # Main file with CLI menu
├── Perceptron.java              # Core implementation
├── Perceptron_Tester.java       # Testing functionality
├── Sample Training Dataset.txt   # Example training data
├── Sample Testing Dataset-1.txt  # Example test data
├── HNITest.txt                  # Test dataset high noise
├── LNITest.txt                  # Test dataset low noise
├── MNITest.txt                  # Test dataset medium noise
└── README.md                    # This file
```

## Compilation

Compile all Java files:

```bash
javac Main.java Perceptron.java Perceptron_Tester.java
```

## Usage

### Running the Program

```bash
java Main
```