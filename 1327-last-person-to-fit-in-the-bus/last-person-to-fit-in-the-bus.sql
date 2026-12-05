# Write your MySQL query statement below
WITH FilteredData AS(
    SELECT person_name, weight, turn,
        SUM(weight) OVER (
            ORDER BY turn
        ) AS running_total
    FROM Queue
)
SELECT person_name
FROM FilteredData
WHERE running_total <= 1000
ORDER BY turn DESC
LIMIT 1;