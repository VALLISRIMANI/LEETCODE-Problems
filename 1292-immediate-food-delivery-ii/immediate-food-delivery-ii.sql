# Write your MySQL query statement below
WITH FilteredData AS(
    SELECT 
        customer_id,
        order_date,
        customer_pref_delivery_date,
        ROW_NUMBER() OVER (
            PARTITION BY customer_id
            ORDER BY order_date
        ) as rnk
    FROM Delivery
)

SELECT ROUND((
        SUM(CASE WHEN order_date = customer_pref_delivery_date THEN 1 ELSE 0 END) /
        COUNT(*)
    ) * 100, 2) AS immediate_percentage 
FROM FilteredData
WHERE rnk = 1;