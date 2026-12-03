# Write your MySQL query statement below
WITH FilteredData AS (
    SELECT 
        departmentId,
        name,
        salary,
        DENSE_RANK() OVER (
            PARTITION BY departmentId
            ORDER BY salary DESC
        ) AS rnk
    FROM Employee
)

SELECT d.name AS Department, fd.name AS Employee, fd.salary AS Salary 
FROM FilteredData fd
JOIN Department d
ON d.id = fd.departmentId
WHERE fd.rnk <= 3;