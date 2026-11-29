package ru.nsu.sshadrin2.marklist;

import java.util.ArrayList;

public class MarkList {
    private final String studentName;
    private ArrayList<Semester> semesters;
    private int currentSemesterNumber = 1;
    private boolean honorsDegreePossibility = true;

    public MarkList(String studentName) {
        this.studentName = studentName;
        semesters = new ArrayList<>();
    }

    public String getStudentName() {
        return studentName;
    }

    public void addSemester(Semester semester) {
        semesters.add(semester);
        if (semester.getNumber() > currentSemesterNumber) {
            currentSemesterNumber = semester.getNumber();
        }
    }
}
