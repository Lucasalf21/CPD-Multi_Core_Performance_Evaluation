#!/bin/bash

# Compile the Java code
javac MatrixProduct.java

# Create output directories if they don't exist
mkdir -p results/java/standard_mult
mkdir -p results/java/line_mult
mkdir -p results/java/block_mult

echo "Compiled matrix multiplication program"
echo "Starting benchmarks..."

# Part 1: Standard matrix multiplication (600x600 to 3000x3000 with increments of 400)
echo "Running standard matrix multiplication tests..."
for size in $(seq 600 400 3000); do
    echo "Testing matrix size ${size}x${size}"
    output_file="results/java/standard_mult/size_${size}.txt"
    echo -e "1\n${size}\n0" | java MatrixProduct > "$output_file"
    echo "Results saved to $output_file"
done

# Part 2: Line-oriented matrix multiplication (600x600 to 3000x3000 with increments of 400)
echo "Running line-oriented matrix multiplication tests..."
for size in $(seq 600 400 3000); do
    echo "Testing matrix size ${size}x${size}"
    output_file="results/java/line_mult/size_${size}.txt"
    echo -e "2\n${size}\n0" | java MatrixProduct > "$output_file"
    echo "Results saved to $output_file"
done

# Additional line-oriented multiplication tests (4096x4096 to 10240x10240 with increments of 2048)
echo "Running additional line-oriented tests for larger matrices..."
for size in 4096 6144 8192 10240; do
    echo "Testing matrix size ${size}x${size}"
    output_file="results/java/line_mult/size_${size}.txt"
    echo -e "2\n${size}\n0" | java MatrixProduct > "$output_file"
    echo "Results saved to $output_file"
done

# Part 3: Block-oriented matrix multiplication (4096x4096 to 10240x10240 with different block sizes)
echo "Running block-oriented matrix multiplication tests..."
block_sizes=(128 256 512)

for size in 4096 6144 8192 10240; do
    for block_size in "${block_sizes[@]}"; do
        echo "Testing matrix size ${size}x${size} with block size ${block_size}"
        output_file="results/java/block_mult/size_${size}_block_${block_size}.txt"
        echo -e "3\n${size}\n${block_size}\n0" | java MatrixProduct > "$output_file"
        echo "Results saved to $output_file"
    done
done

# Create summary files
echo "Creating summary files..."

# Summary for standard multiplication
echo "Matrix Size,Time (s)" > results/java/standard_mult_summary.csv
for size in $(seq 600 400 3000); do
    file="results/java/standard_mult/size_${size}.txt"
    if [ -f "$file" ]; then
        time=$(head -n 1 "$file")
        l1_dcm=$(head -n 2 "$file" | tail -n 1)
        l2_dcm=$(head -n 3 "$file" | tail -n 1)
        echo "${size},${time},${l1_dcm},${l2_dcm}" >> results/java/standard_mult_summary.csv
    fi
done

# Summary for line multiplication
echo "Matrix Size,Time (s)" > results/java/line_mult_summary.csv
for size in $(seq 600 400 3000) 4096 6144 8192 10240; do
    file="results/java/line_mult/size_${size}.txt"
    if [ -f "$file" ]; then
        time=$(head -n 1 "$file")
        l1_dcm=$(head -n 2 "$file" | tail -n 1)
        l2_dcm=$(head -n 3 "$file" | tail -n 1)
        echo "${size},${time},${l1_dcm},${l2_dcm}" >> results/java/line_mult_summary.csv
    fi
done

# Summary for block multiplication
echo "Matrix Size,Block Size,Time (s)" > results/java/block_mult_summary.csv
for size in 4096 6144 8192 10240; do
    for block_size in "${block_sizes[@]}"; do
        file="results/java/block_mult/size_${size}_block_${block_size}.txt"
        if [ -f "$file" ]; then
            time=$(head -n 1 "$file")
            l1_dcm=$(head -n 2 "$file" | tail -n 1)
            l2_dcm=$(head -n 3 "$file" | tail -n 1)
            echo "${size},${block_size},${time},${l1_dcm},${l2_dcm}" >> results/java/block_mult_summary.csv
        fi
    done
done

echo "Benchmarking complete. Results are stored in the 'results' directory."
echo "Summary files have been created as CSV files for easy analysis."