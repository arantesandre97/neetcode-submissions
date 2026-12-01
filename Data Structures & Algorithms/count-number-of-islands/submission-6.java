/** 
(a) constraints:
grid boundaries: row and columns from 1 to 100
values: 1 for land and 0 for water

(b) edge cases 
(input -> expected output), one per category:
size: 1x1 grid | input = [["1"]] output = 1
values: water flooded grid, only zeroes | input = [["0","0"],["0","0"]] output = 0
structure: checkerboard, many isolated island | input = [["1","0","1"],["0","1","0"],["1","0","1"]] output = 5
semantics: diagonal line of lands | input = [["1","0","0"],["0","1","0"],["0","0","1"]] output = 3
termination: one "circle" land | input = [["1","1","1"],["1","0","1"],["1","1","1"]] output = 1

(c) brute force and its Big O: 
BFS or DFS, both will have same time complexity here, because we need to visit all tiles of the grid
the main different is how they manage the space. In BFS the worscase is a wide connected island, while
DFS is a long flattened land. The time complexity will be O(m*n) where m is the number of rows and n number of columns
there we'll check at most once. And space complexity is also O(m*n) for a entirely landed grid for both cases.

(d) pattern and why (BFS or DFS, your choice, and the reason): 
I'll choose DFS as it is more intuitive as a human drawing island boundaries approach. We go draw each island bound until
we connect all of them. The main point there is there we need to establish a way to prevent revisiting the same land twice
and increment our island counter erroneously

As our grid can hava 10_000 elements, isn't safe to implement our DFS algorithm using a recursive approach. I gonna follow
with the stack one.

start island counter
define directions vector
for each tile keep tracking for lands
when a land is find add it to the stack
while our stack isn't empty keep drawing (marking if the current counter + 2) the land boundaries
pop out the top of the pile
loop for four direction
while we have a land keep stacking it otherwise skip
when finished drawing our island, increase the counter
when passed through all lands, we can return
return the counter

(e) invariant: "I guarantee for every found island the counter will only increase if a non adjancent land was found.
Because I'll change the number of visited land preventing it to be counted again as a non visited island"
*/
class Solution {
    public int numIslands(char[][] grid) {
        int islandsCounter = 0;
        int[][] dirs = new int [][] {{1,0},{-1,0},{0,1},{0,-1}};
        Deque<int[]> island = new ArrayDeque<>();

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[r].length; c++) {
                if(grid[r][c] != '1') continue;

                grid[r][c] = (char) (islandsCounter + '2');
                island.push(new int[]{r,c});

                while(!island.isEmpty()) {
                    int[] land = island.pop();
                    
                    for(int[] d : dirs) {
                        int row = land[0] + d[0];
                        int col = land[1] + d[1];

                        if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length || grid[row][col] != '1')
                            continue;
                            
                        grid[row][col] = (char) (islandsCounter + '2');
                        island.push(new int[]{row, col});
                    }
                }

                islandsCounter++;
            }
        }

        return islandsCounter;      
    }
}
