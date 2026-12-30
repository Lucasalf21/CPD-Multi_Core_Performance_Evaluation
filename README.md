# Multicore Matrix Multiplication Benchmarks

An experimental study of matrix multiplication in C++ and Java, developed for Parallel and Distributed Computing (CPD) at FEUP in 2024/25. It investigates how memory access patterns, cache locality and OpenMP parallelisation affect execution time for dense square matrices.

## Experiments

- **Standard multiplication:** conventional `i-j-k` loop order.
- **Row-oriented multiplication:** `i-k-j` loop order to improve spatial locality.
- **Blocked multiplication:** evaluates block sizes of 128, 256 and 512.
- **OpenMP:** compares parallelisation of the outer and innermost loops in the C++ row-oriented algorithm.
- **Measurements:** execution time, floating-point throughput (MFLOPS), speedup, efficiency and PAPI L1/L2 data-cache misses. The Java measurements record time.

The standard tests cover matrix dimensions from 600 to 3,000; row-oriented and blocked tests also include 4,096, 6,144, 8,192 and 10,240, as applicable.

## Selected recorded results

The original experiments were run on Linux with an Intel Core i5-1135G7 and C++ compiled using `-O2`. The following are reported timings from the repository, not newly reproduced measurements.

| C++ row-oriented variant | 3,000 × 3,000 | 10,240 × 10,240 |
| --- | ---: | ---: |
| Serial | 15.484 s | 656.109 s |
| Outer-loop OpenMP | 5.008 s | 255.927 s |
| Inner-loop OpenMP | 11.919 s | 316.731 s |

Outer-loop parallelisation gave approximately **3.76× maximum speedup** over the serial row-oriented variant at dimension 1,400 in the recorded runs.

See the [course report](doc/t04g18.pdf), [CSV and raw results](src/results/), and [performance plots](src/results/graphs/) for the full experimental analysis.

![Recorded performance comparison of parallel multiplication variants](src/results/graphs/time/timeParal.png)

**Limitations:** these are coursework benchmark measurements, not production performance or correctness guarantees. The C++ row-oriented variants accumulate into buffers without explicitly initialising them, and the serial and OpenMP variants use different timing APIs. PAPI measurements are host-dependent. Treat the results as an exploration of performance trade-offs rather than a controlled cross-platform comparison.

## Run locally

**Prerequisites:** a JDK for Java and a C++ compiler with OpenMP and PAPI development headers/libraries.

From the repository root, compile and try a small block-multiplication example in Java and standard multiplication in C++:

```bash
cd src
javac MatrixProduct.java
printf '3\n8\n4\n0\n' | java MatrixProduct

g++ -O2 -fopenmp matrixproduct.cpp -o fileout -lpapi
printf '1\n16\n0\n' | ./fileout
```

Both programs read an algorithm number followed by the matrix dimension. For blocked multiplication, provide a positive block size that exactly divides the dimension. Enter `0` to exit.

| Option | Algorithm |
| --- | --- |
| 1 | Standard |
| 2 | Row-oriented |
| 3 | Blocked |
| 4 | Outer-loop parallel (C++ only) |
| 5 | Inner-loop parallel (C++ only) |

The original benchmark suites can be rerun with `bash scriptCpp.sh` and `bash scriptJava.sh` inside `src/`. They overwrite the supplied result files and the largest matrices require substantial memory and execution time; use a separate working copy to preserve the recorded data.

## Project files

- [matrixproduct.cpp](src/matrixproduct.cpp) and [MatrixProduct.java](src/MatrixProduct.java): benchmark implementations.
- [scriptCpp.sh](src/scriptCpp.sh) and [scriptJava.sh](src/scriptJava.sh): experiment runners.
- [results](src/results/): raw measurements, CSV summaries and graphs.
- [CPD_lab1.pdf](doc/CPD_lab1.pdf): assignment specification.

## Authors

Lucas Alfonsi and Rodrigo Tsou · FEUP, CPD 2024/25.
