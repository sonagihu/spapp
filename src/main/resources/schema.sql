-- Create dept table
CREATE TABLE IF NOT EXISTS dept (
    deptno VARCHAR(4) PRIMARY KEY,
    deptnm VARCHAR(20) 
);

-- Create emp table
CREATE TABLE IF NOT EXISTS emp (
    id VARCHAR(4) PRIMARY KEY,
    name VARCHAR(20),
    deptno VARCHAR(4)
);

