package com.klu;

import org.springframework.stereotype.Component;

@Component
public class Course {

    private String code = "24SDCS02";
    private String course = "Full Stack";
    private String dateOfCompletion = "24-04-2026";

    @Override
    public String toString() {
        return "[Source code = " + code +
               " , Course Name = " + course +
               " , Date Of Completion = " + dateOfCompletion + "]";
    }
}