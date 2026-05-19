"# -University-Examination-Management-System--assesment" 

Sql Query:

List top scorers per course

SELECT c.id AS course_id, c.name AS course_name,s.studentId, s.name AS student_name, e.result AS marksFROM Examination e
JOIN Student s ON e.studentId = s.studentId
JOIN Course c ON e.courseId = c.id
WHERE e.result = ( SELECT MAX(e2.result) FROM Examination e2 WHERE e2.courseId = e.courseId);


average pass percentage.

SELECT c.id AS course_id, c.name AS course_name, ROUND( (SUM(CASE WHEN e.result >= 40 THEN 1 ELSE 0 END) * 100.0) / COUNT(*),2) AS pass_percentage
FROM Examination e
JOIN Course c ON e.courseId = c.id GROUP BY c.id, c.name;
