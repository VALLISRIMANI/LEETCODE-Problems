# Write your MySQL query statement below
WITH FilteredData AS (
    SELECT 
        product_id,
        year AS first_year,
        quantity,
        price,
        RANK() OVER(
            PARTITION BY product_id
            ORDER BY year
        ) AS rnk
    FROM Sales
)

SELECT 
    product_id, 
    first_year, 
    quantity,
    price
FROM FilteredData
WHERE rnk = 1;