# Write your MySQL query statement below
SELECT emp.name, uni.unique_id
FROM Employees As emp LEFT JOIN EmployeeUNI AS uni
ON uni.id = emp.id;