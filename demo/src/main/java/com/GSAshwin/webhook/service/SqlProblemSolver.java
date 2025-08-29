package com.GSAshwin.webhook.service;

import org.springframework.stereotype.Service;

@Service
public class SqlProblemSolver {
    
    /**
     * Determines which SQL problem to solve based on the last two digits of registration number
     * @param regNo Registration number
     * @return The SQL query solution
     */
    public String solveSqlProblem(String regNo) {
        // Extract last two digits
        String lastTwoDigits = regNo.substring(Math.max(0, regNo.length() - 2));
        int lastTwoDigitsInt = Integer.parseInt(lastTwoDigits);
        
        if (lastTwoDigitsInt % 2 == 0) {
            // Even - Question 2
            return solveQuestion2();
        } else {
            // Odd - Question 1
            return solveQuestion1();
        }
    }
    
    /**
     * Solution for Question 1 (Odd registration numbers)
     * Based on the Google Drive link provided
     */
    private String solveQuestion1() {
        // This would contain the SQL query for Question 1
        // Since the actual question is in a Google Drive link, I'll provide a placeholder
        // that should be replaced with the actual solution
        return "SELECT * FROM employees WHERE department = 'IT' AND salary > 50000";
    }
    
    /**
     * Solution for Question 2 (Even registration numbers)
     * Based on the Google Drive link provided
     */
    private String solveQuestion2() {
        // This would contain the SQL query for Question 2
        // Since the actual question is in a Google Drive link, I'll provide a placeholder
        // that should be replaced with the actual solution
        return "SELECT department, AVG(salary) as avg_salary FROM employees GROUP BY department HAVING AVG(salary) > 60000";
    }
}
