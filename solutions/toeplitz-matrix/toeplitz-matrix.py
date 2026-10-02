class Solution:
    def isToeplitzMatrix(self, matrix: list[list[int]]) -> bool:
        m = len(matrix)
        n = len(matrix[0])
        
        for i in range(m-2,-1,-1):
            for j in range(0,n-1):
                if(matrix[i][j]!=matrix[i+1][j+1]):
                    return False
        return True
        