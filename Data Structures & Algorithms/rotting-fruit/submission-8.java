/**
Constraints:
does grid need to be a square? nope
the grid can be empty (0x0)? nope
the grid can be empty of bananas? yes

Input: grid = [[1,1,0],[0,1,1],[0,1,2]]
minute 0: 5 fresh bananas
minute 1: 3 fresh bananas
minute 2: 2 fresh bananas
minute 3: 1 fresh bananas
minute 4: 0 fresh bananas

Output: 4

Input: grid = [[1,0,1],[0,2,0],[1,0,1]]
minute 0: 4 fresh bananas
minute 1: 4 fresh bananas

Output: -1

Edge Cases:
1. A 1x1 grid
2. A grid empty of bananas
3. A flatten grid
4. A grid where rotten bananas doesn't have adjacent fresh bananas
5. A grid fully of fresh bananas

Brute force: well in worst case it can took r * c (rows times columns) minutes to all bananas get rotten, considered a straight line.
so I'm thinking about looping it from 0 to r * c and check for rotten bananas every loop, if I found rotten banana I gonna save it adjacent fresh
bananas position in a array, so when I finish my grid traversal I gonna make those bananas rotten. If all fresh bananas got rotten, I stop it
and return the current loop counter or if the current number of bananas wasn't affect I stop it and return -1. But to start I'll need to check for
the quantity of fresh bananas, and if there aren't any fresh bananas available I can already return 0.

So this is give me a O((r*c)*(r*c)*R) which simplifies to O((r*c)**2) time complexity. For space complexity I gonna use an extra space for bananas to be rotten
in worst case all adjacents neighboors will be rotted, so this gives me O(4) in worst case. Which simplifies to O(1)

Pattern Choice:
But let's take a look in a better solution
For that case using a BFS is a greater approach as we need to check how many bananas gets rotten by minute. DFS is not ideal here, as it gonna make a banana
specific path rotten, than other and so on, difficulting our minute tracking.

The idea of BFS is to first check for fresh bananas and rotten bananas, rotten bananas will be enqueued and will we keep rotting bananas every round
when we find adjancent fresh bananas, we rot it then subtract from the fresh ones. When our queue is empty and there're not any fresh bananas available
we return the minutes count, otherwise -1. The main point is that every round/minute we must only process the quantity of bananas that were rotten.

Invariant: I can guarantee that every minute only bananas which rotted last minute will be used to check for adjacent fresh bananas, by limiting the number of
bananas to be checked in the queue equals to the size of queue at the beginning of every minute. This will prevents to make all adjacent fresh bananas rotten at the very first minute.
*/
class Solution {
    public int orangesRotting(int[][] grid) {
        int freshBananas = 0;
        int minutes = 0;
        int[][] dirs = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
        Deque<int[]> rottenBananas = new ArrayDeque<>();

        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[r].length; c++) {
                if(grid[r][c] == 0) continue;

                if(grid[r][c] == 1)
                    freshBananas++;
                else
                    rottenBananas.push(new int[]{r,c});
            }
        }

        while(!rottenBananas.isEmpty() && freshBananas > 0) {
            int queueSize = rottenBananas.size();
            for(int i = 0; i < queueSize; i++) {
                int[] rottenBanana = rottenBananas.poll();

                for(int[] dir : dirs) {
                    int row = rottenBanana[0] + dir[0];
                    int col = rottenBanana[1] + dir[1];
                    
                    if(row < 0 || row >= grid.length || col < 0 || col >= grid[row].length) continue;
                    
                    if(grid[row][col] == 1) {
                        grid[row][col] = 2;
                        rottenBananas.offer(new int[]{row,col});
                        freshBananas--;
                    }
                }
            }
            minutes++;
        }

        return freshBananas == 0 ? minutes : -1;
    }
}
