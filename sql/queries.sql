-- 7.i
SELECT ename, job, sal/2 AS half_salary FROM emp;
-- 7.ii
SELECT empno, ename, job, hiredate, mgr, sal, comm, deptno, sal*12 + 2000 AS annual_with_bonus FROM emp;
-- 7.iii
SELECT ename, sal*1.10 AS salary_with_hike FROM emp;
-- 7.iv
SELECT ename, sal*0.75 AS salary_after_deduction FROM emp;

-- 8.i
SELECT ename, hiredate FROM emp WHERE YEAR(hiredate)=1982;
-- 8.ii
SELECT ename FROM emp WHERE comm IS NOT NULL AND comm>0;

-- 9.i
SELECT deptno, AVG(sal) AS avg_salary FROM emp WHERE deptno<>20 GROUP BY deptno;
-- 9.ii
SELECT job, COUNT(*) AS cnt FROM emp WHERE ename LIKE '%A%' GROUP BY job;
-- 9.iii
SELECT deptno, MAX(sal) AS max_salary FROM emp GROUP BY deptno;
-- 9.iv
SELECT ename, job FROM emp WHERE job=(SELECT job FROM emp WHERE ename='JAMES');
-- 9.v
SELECT ename, hiredate FROM emp WHERE ename LIKE '%S' AND hiredate>(SELECT hiredate FROM emp WHERE ename='JAMES');

-- Additional
SELECT ename FROM emp WHERE ename LIKE '_A%';
