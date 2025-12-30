import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    // size of the grid
    private int size;

    // double array keeping track of whether a site is open
    private boolean[][] free;

    // int keeping track of the number of open sites
    private int opensites;

    // a UF object that works for percolates()
    private WeightedQuickUnionUF sets;

    // a UF object that works for isFull()
    private WeightedQuickUnionUF fullsets;

    // index of the virtual top
    private int vtop;

    // index of the virtual bottom
    private int vbottom;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        // check if n is valid
        if (n <= 0) throw new IllegalArgumentException("size must be positive");

        size = n;
        int numOfSites = size * size;

        // include two extra columns and rows to reduce the number of if-statements
        // in open() (the boundary sites are always closed)
        free = new boolean[size + 2][size + 2];

        // size * size entries for actual sites, 2 for virtual top/bottom
        sets = new WeightedQuickUnionUF(numOfSites + 2);

        // for the second UF, there is only a virtual top
        fullsets = new WeightedQuickUnionUF(numOfSites + 1);

        vtop = numOfSites; // first extra site is the virtual top
        vbottom = numOfSites + 1; // second is the virtual bottom
        opensites = 0;
    }

    // helper method to convert 2D coordinates to 1D
    private int converter(int row, int col) {
        return row * size + col;
    }

    // helper method to check if the entry is valid
    private void validation(int row, int col) {
        if (row < 0 || row > size - 1 || col < 0 || col > size - 1)
            throw new IllegalArgumentException("index out of bounds");
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validation(row, col);

        // if already open, return
        if (available(row, col)) return;

        int index = converter(row, col);
        opensites++;

        // note that, including boundary sites, the actual array coordinates become
        // (row + 1, col + 1), for referential purposes we still use the old
        // coordinates, the conversion work is done here.
        free[row + 1][col + 1] = true;

        // if in the first row, add to the virtual top
        if (row == 0) {
            sets.union(vtop, index);
            fullsets.union(vtop, index);
        }

        // if in the last row, add to the virtual bottom
        if (row == size - 1) sets.union(vbottom, index);

        // form union with all open neighbors
        if (available(row - 1, col)) {
            sets.union(converter(row - 1, col), index);
            fullsets.union(converter(row - 1, col), index);
        }
        if (available(row + 1, col)) {
            sets.union(converter(row + 1, col), index);
            fullsets.union(converter(row + 1, col), index);
        }
        if (available(row, col - 1)) {
            sets.union(converter(row, col - 1), index);
            fullsets.union(converter(row, col - 1), index);
        }
        if (available(row, col + 1)) {
            sets.union(converter(row, col + 1), index);
            fullsets.union(converter(row, col + 1), index);
        }
    }

    // is the site (row, col) open? (takes care of the coordinates shift)
    public boolean isOpen(int row, int col) {
        validation(row, col);
        return free[row + 1][col + 1];
    }

    // almost the same as isOpen, but allows row/col to be -1 and size to accommodate
    // the closed boundary sites in the double array, no validation, used in open()
    private boolean available(int row, int col) {
        return free[row + 1][col + 1];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validation(row, col);

        // if a site is not open, it can't be full (validation is already done,
        // so I used available to save one step)
        if (!available(row, col)) return false;

        int top = fullsets.find(vtop);
        int current = fullsets.find(converter(row, col));
        return current == top;
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return opensites;
    }

    // does the system percolate?
    public boolean percolates() {
        // simply compare the leaders of the virtual top and bottom, did not use
        // isFull because the virtual sites are out of the grid and would result
        // in an illegal argument exception
        int bottom = sets.find(vbottom);
        int top = sets.find(vtop);
        return bottom == top;
    }

    // deterministic unit testing (n = 2)
    public static void main(String[] args) {
        Percolation test1 = new Percolation(2);
        test1.open(0, 1);
        test1.open(1, 1);
        StdOut.println("Test 1 Percolation(), open(), percolates()---should be true");
        StdOut.println("Test 1 Percolation(), open(), percolates()---prints    " +
                               test1.percolates());
        StdOut.println();
        StdOut.println("Test 2 isOpen()---should be false");
        StdOut.println("Test 2 isOpen()---prints    " + test1.isOpen(1, 0));
        StdOut.println();
        StdOut.println("Test 3 isFull()---should be true");
        StdOut.println("Test 3 ifFull()---prints    " + test1.isFull(1, 1));
        StdOut.println();
        StdOut.println("Test 4 numberOfOpenSites()---should print 2");
        StdOut.println("Test 4 numberOfOpenSites()---prints       " +
                               test1.numberOfOpenSites());
    }
}
