# Multicore Matrix Multiplication Benchmarks

A performance study of square matrix multiplication in C++ and Java. The experiments isolate how loop order, blocking, and parallel execution change memory access and throughput.

**Team** · Lucas Alfonsi and Rodrigo Tsou.

## Key Features

- **Three multiplication strategies** compare standard, row-oriented, and blocked implementations in both languages.
- **OpenMP experiments** compare inner- and outer-loop parallelisation in C++.
- **Performance measurements** use execution time, throughput, and PAPI cache-miss counters. The [course report](doc/t04g18.pdf) explains the original machine and test configuration. [CSV results and graph](src/results/)

## Run locally

From the repository root, enter `src/`. Use the compiler and runtime from the same JDK for the Java version and GCC with OpenMP and the PAPI development library for C++.

```bash
cd src
javac MatrixProduct.java
printf '3\n8\n4\n0\n' | java MatrixProduct
g++ -O2 -fopenmp matrixproduct.cpp -o fileout -lpapi
printf '2\n16\n0\n' | ./fileout
```

The first input line selects the algorithm. Options `1`, `2`, and `3` run standard, row-oriented, and blocked multiplication. C++ also offers two parallel variants. Enter the matrix size next. For option `3`, enter a block size that divides the matrix size. Enter `0` to quit. PAPI counters depend on the available hardware events and host permissions.

Run [scriptCpp.sh](src/scriptCpp.sh) or [scriptJava.sh](src/scriptJava.sh) from `src/` to repeat the benchmark suites. Use a separate working copy if you want to keep the included result files.
