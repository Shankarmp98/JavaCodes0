package com.shankar.jdbcLearning;

import java.sql.SQLException;

public class Demo {
    public static void main(String[] args) throws ClassNotFoundException{
        Class.forName("com.shankar.jdbcLearning.Demo1");
    }
}

class Demo1 {
        static {
            System.out.println("static block");
        }

        {
            System.out.println("non-static block");
        }
}