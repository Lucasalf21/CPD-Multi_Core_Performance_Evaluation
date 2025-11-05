import java.util.Scanner;

class MatrixProduct {
    public static void onMult(int m_ar, int m_br){
        double[][] pha = new double[m_ar][m_ar];
        double[][] phb = new double[m_br][m_br];
        double[] phc = new double[m_ar * m_br];

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_ar; j++){
                pha[i][j] = 1.0;
            }
        }

        for (int i = 0; i < m_br; i++){
            for (int j = 0; j < m_br; j++){
                phb[i][j] = i + 1;
            }
        }

        long startTime = System.nanoTime();

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_br; j++){
                double temp = 0;
                for (int k = 0; k < m_ar; k++){
                    temp += pha[i][k] * phb[k][j];
                }
                phc[i * m_ar + j] = temp;
            }
        }

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1e9;

        System.out.println(executionTime);
        System.out.println();

        System.out.println("Result matrix:");
        for (int i = 0; i < Math.min(10, m_br); i++){
            System.out.print(phc[i] + " ");
        }
        System.out.println();
    }

    public static void onMultLine(int m_ar, int m_br){
        double[][] pha = new double[m_ar][m_ar];
        double[][] phb = new double[m_br][m_br];
        double[] phc = new double[m_ar * m_br];

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_br; j++){
                pha[i][j] = 1.0;
            }
        }

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_br; j++){
                phb[i][j] = i + 1;
            }
        }

        long startTime = System.nanoTime();

        for (int i = 0; i < m_ar; i++){
            for (int k = 0; k < m_ar; k++){
                for (int j = 0; j < m_br; j++){
                    phc[i * m_br + j] += pha[i][k] * phb[k][j];
                }
            }
        }

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1e9;

        System.out.println(executionTime);
        System.out.println();

        System.out.println("Result matrix:");
        for (int i = 0; i < Math.min(10, m_ar); i++){
            System.out.print(phc[i] + " ");
        }
        System.out.println();
    }

    public static void onMultBlock(int m_ar, int m_br, int bkSize){
        double[][] pha = new double[m_ar][m_ar];
        double[][] phb = new double[m_br][m_br];
        double[] phc = new double[m_ar * m_br];

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_br; j++){
                pha[i][j] = 1.0;
            }
        }

        for (int i = 0; i < m_ar; i++){
            for (int j = 0; j < m_br; j++){
                phb[i][j] = i + 1;
            }
        }

        long startTime = System.nanoTime();

        for (int ii = 0; ii < m_ar; ii += bkSize){
            for (int kk = 0; kk < m_ar; kk += bkSize){
                for (int jj = 0; jj < m_br; jj += bkSize){
                    for (int i = ii; i < ii + bkSize; i++){
                        for (int k = kk; k < kk + bkSize; k++){
                            for (int j = jj; j < jj + bkSize; j++){
                                phc[i * m_ar + j] += pha[i][k] * phb[k][j];
                            }
                        }
                    }
                }
            }
        }

        long endTime = System.nanoTime();

        double executionTime = (endTime - startTime) / 1e9;

        System.out.println(executionTime);
        System.out.println();

        System.out.println("Result matrix:");
        for (int i = 0; i < Math.min(10, m_ar); i++){
            System.out.print(phc[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int option = 1;
        int size = 0;

        while (option != 0){
            option = scanner.nextInt();

            if (option == 0){
                break;
            }

            size = scanner.nextInt();

            switch (option) {
                case 1:
                    onMult(size, size);
                    break;

                case 2:
                    onMultLine(size, size);
                    break;
            
                case 3:
                    int blockSize;
                    blockSize = scanner.nextInt();
                    onMultBlock(size, size, blockSize);
                    break;

                default:
                    break;
            }
        }
        scanner.close();
    }
}