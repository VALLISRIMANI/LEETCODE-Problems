# Write your MySQL query statement below
WITH FilteredData AS (
    SELECT 
        player_id,
        event_date AS first_date,
        ROW_NUMBER() OVER(
            PARTITION BY player_id
            ORDER BY event_date
        ) AS rnk
    FROM Activity
)

SELECT ROUND(
        COUNT(DISTINCT a.player_id) / COUNT(DISTINCT f.player_id), 2
    ) AS fraction
FROM FilteredData f
LEFT JOIN Activity a
ON a.player_id = f.player_id AND DATEDIFF(a.event_date, f.first_date) = 1
WHERE rnk = 1;