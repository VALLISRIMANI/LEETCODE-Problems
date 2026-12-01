# Write your MySQL query statement below
WITH RankedEmployees AS (
            SELECT salary, 
                DENSE_RANK() OVER(
                    ORDER BY salary DESC
                ) AS rnk 
            FROM Employee
)
SELECT MAX(salary) as SecondHighestSalary FROM RankedEmployees WHERE rnk = 2;
