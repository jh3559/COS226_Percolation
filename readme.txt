/* *****************************************************************************
 *  Put each response on the same line as the question, after the colon.
 *
 *  Operating system: macOS Ventura 13.0
 *
 *  Compiler: Eclipse Compiler that comes with IntelliJ
 *
 *  Text editor / IDE: IntelliJ 2023.2.1
 *
 *  Have you taken (part of) this course before: no
 *
 *  Have you taken (part of) the Coursera course Algorithms, Part I or II: no
 *
 *  Hours to complete assignment (optional): 5
 *
 **************************************************************************** */

Programming Assignment 1: Percolation


/* *****************************************************************************
 *  Describe the data structures (i.e., instance variables) you used to
 *  implement the Percolation API.
 **************************************************************************** */

Instance variables:
1. int size: storing of the dimension
2. boolean[][] free: keeping track of whether a site is open. The array actually
includes two extra boundary rows/columns to prevent illegal argument exceptions
when checking the neighbors of a border site
3. WeightedQuickUnionUF sets: utilizes a virtual bottom and a virtual top, used
for percolates()
4. WeightedQuickUnionUF fullsets: only has a virtual top, used for ifFull() to solve
the problem of backwash
5. int vtop: storing the index of the virtual top
6. int vbottom: storing the index of the virtual bottom
7. int opensites: keeping track of the number of opensites

/* *****************************************************************************
 *  Briefly describe the algorithms you used to implement each method in
 *  the Percolation API.
 **************************************************************************** */

open(): validate indices -> halt and return if already open -> update 2D array and
opensites -> add to virtual top/bottom if applicable -> union with open neighbors

isOpen(): validate indices -> read from 2D array (there is a coordinate shift due to
the "boundary rows/columns" structure

isFull(): validate indices -> read the leaders of the virtual top and the site in
fullsets -> compare

numberOfOpenSites(): return instance variable opensites

percolates(): read the leaders of the virtual top and bottom in sets -> compare

/* *****************************************************************************
 *  First, implement Percolation using QuickFindUF.
 *  What is the largest value of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running times. Use at least 5 different values of n.
 **************************************************************************** */

 T = 100

 n          time (seconds)
--------------------------
2           0.002
4           0.002
8           0.004
16          0.009
32          0.047
64          0.475
128         6.93
256         104.03

largest n is 223

/* *****************************************************************************
 *  Describe the strategy you used for selecting the values of n.
 **************************************************************************** */

exponent = log2(104.03 / 6.93) = 3.908 ~4
coefficient = 104.03 / (256)^4 = 2.422E-8
t = 2.422E-8 n^4
when t = 60, n is 223.09
The integer n should theoretically be 223

Experimentally, n = 223 results in elapsed time of 60.363 seconds
n = 222 results in 59.907 seconds.

Therefore, the largest n is 222.

/* *****************************************************************************
 *  Next, implement Percolation using WeightedQuickUnionUF.
 *  What is the largest value of n that PercolationStats can handle in
 *  less than one minute on your computer when performing T = 100 trials?
 *
 *  Fill in the table below to show the values of n that you used and the
 *  corresponding running times. Use at least 5 different values of n.
 **************************************************************************** */

 T = 100

 n          time (seconds)
--------------------------
125         0.081
250         0.268
500         1.121
1000        6.876
2000        54.522

exponent = log2(54.522 / 6.876) = 2.987 ~3
coefficient = 54.522 / (2000)^3 = 6.815E-9
t = 6.815E-9 n^3
when t = 60, n is 2064.86
largest n should theorectially be 2064

experimentally, n = 2064 results in an elapsed time of 61.747 seconds
n = 2064 results in 62.876 seconds
n = 2062 results in 62.816 seconds
n = 2061 results in 58.855 seconds

the largest n is 2061

/* *****************************************************************************
 *  Known bugs / limitations.
 **************************************************************************** */

To handle the problem of backwash, I implemented another WeightedQuickUnionUF to
keep track of whether a site is full. There must exist a more efficient algorithm
that uses less space. (I just have not figured it out yet)

In the 2D array, I chose to add extra columns/rows to simplify my code in open().
The function checks all neighbors of a site, but for those that are on the edge,
it will result in an "array index out of bounds" error. I used these always closed
boundary sites to solve this problem. This problem can be solved using more
conditionals, but I think the readability of my code is more important than the
extra memo usage.

/* *****************************************************************************
 *  Describe any serious problems you encountered.
 **************************************************************************** */
NA



/* *****************************************************************************
 *  List any other comments here. Feel free to provide any feedback
 *  on how much you learned from doing the assignment, and whether
 *  you enjoyed doing it.
 **************************************************************************** */
NA
