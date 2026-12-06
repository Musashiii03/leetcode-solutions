# Write your MySQL query statement below

SELECT employee_id, name, r.reports_count, r.average_age
FROM Employees 
JOIN (
    SELECT reports_to, COUNT(*) as reports_count, ROUND(AVG(age)) as average_age 
    FROM Employees
    WHERE reports_to IS NOT NULL
    GROUP BY reports_to
) r
ON Employees.employee_id = r.reports_to
ORDER BY Employees.employee_id;