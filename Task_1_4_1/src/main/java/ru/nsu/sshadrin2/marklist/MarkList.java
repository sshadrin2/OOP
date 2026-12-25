package ru.nsu.sshadrin2.marklist;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MarkList {
    private final ArrayList<Semester> semesters;
    private int currentSemesterNumber = 1;
    private boolean RedDegreePossibility = true;
    private boolean isPaid;

    public MarkList(String studentName, boolean isPaid) {
        this.semesters = new ArrayList<>();
        this.isPaid = isPaid;
    }

    public void addSemester(Semester semester) {
        if (semester == null) {
            throw new IllegalArgumentException("semester must not be null");
        }
        boolean duplicate = semesters.stream()
                .anyMatch(s -> s.getNumber() == semester.getNumber());
        if (duplicate) {
            throw new IllegalArgumentException(
                    "Semester " + semester.getNumber() + " already exists");
        }
        semesters.add(semester);
        if (semester.getNumber() > currentSemesterNumber) {
            currentSemesterNumber = semester.getNumber();
        }
    }

    public float getAverageGrade() {
        return (float) semesters.stream()
                .flatMap(s -> s.getRecords().stream())
                .map(Semester.Record::getGrade)
                .filter(Grade::isNumeric)
                .mapToInt(Grade::getNumericValue)
                .average()
                .orElse(0.0);
    }

    public boolean canTransferToBudget() {
        List<Semester> examSemesters = getSemestersSorted().stream()
                .filter(s -> s.getRecords().stream()
                        .anyMatch(r -> r.getControlType() == AssessmentType.EXAM))
                .toList();

        int start = examSemesters.size() - 2;
        if (start < 0) {
            return false;
        }

        boolean hasBadGrade = examSemesters.subList(start, examSemesters.size()).stream()
                .flatMap(s -> s.getRecords().stream())
                .anyMatch(r -> {
                    Grade grade = r.getGrade();
                    return grade == Grade.FAIL
                            || grade == Grade.NOT_PASSED
                            || (r.getControlType() == AssessmentType.EXAM
                            && grade == Grade.SATISFACTORY);
                });

        return !hasBadGrade;
    }

    public boolean canGetRedDiploma() {
        Map<String, Semester.Record> lastRecords = getLastRecordsByDiscipline();

        boolean badThesis = lastRecords.values().stream()
                .anyMatch(r -> r.getControlType() == AssessmentType.GRADUATION_THESIS
                        && r.getGrade() != Grade.EXCELLENT);
        if (badThesis) {
            RedDegreePossibility = false;
            return false;
        }

        boolean badGrade = lastRecords.values().stream()
                .anyMatch(r -> isDiplomaGraded(r.getControlType())
                        && !isDiplomaAcceptable(r.getGrade()));
        if (badGrade) {
            RedDegreePossibility = false;
            return false;
        }

        long diplomaGrades = lastRecords.values().stream()
                .filter(r -> isDiplomaGraded(r.getControlType()))
                .count();
        long excellentGrades = lastRecords.values().stream()
                .filter(r -> isDiplomaGraded(r.getControlType())
                        && r.getGrade() == Grade.EXCELLENT)
                .count();

        boolean possible = diplomaGrades > 0
                && excellentGrades * 100 >= diplomaGrades * 75;

        RedDegreePossibility = possible;
        return possible;
    }

    private static boolean isDiplomaAcceptable(Grade grade) {
        return grade == Grade.EXCELLENT || grade == Grade.GOOD;
    }

    public boolean canGetIncreasedScholarship() {
        if (isPaid) {
            return false;
        }
        Semester currentSemester = getCurrentSemester();
        if (currentSemester == null) {
            return false;
        }

        List<Semester.Record> records = currentSemester.getRecords();
        if (records.isEmpty()) {
            return false;
        }

        boolean hasBadGrade = records.stream()
                .map(Semester.Record::getGrade)
                .anyMatch(g -> g == Grade.SATISFACTORY
                        || g == Grade.FAIL
                        || g == Grade.NOT_PASSED);
        return !hasBadGrade;
    }

    private static boolean isDiplomaGraded(AssessmentType type) {
        return type == AssessmentType.EXAM
                || type == AssessmentType.GRADED_CREDIT;
    }

    // true if grade accounts for average
    private static boolean isAccountable(AssessmentType type) {
        return isDiplomaGraded(type) || type == AssessmentType.CREDIT;
    }

    private Semester getCurrentSemester() {
        return semesters.stream()
                .filter(s -> s.getNumber() == currentSemesterNumber)
                .findFirst()
                .orElse(null);
    }

    private List<Semester> getSemestersSorted() {
        List<Semester> sorted = new ArrayList<>(semesters);
        sorted.sort(Comparator.comparingInt(Semester::getNumber));
        return sorted;
    }

    private Map<String, Semester.Record> getLastRecordsByDiscipline() {
        return getSemestersSorted().stream()
                .flatMap(s -> s.getRecords().stream())
                .collect(Collectors.toMap(
                        Semester.Record::getDiscipline,
                        r -> r,
                        (first, second) -> second,
                        LinkedHashMap::new
                ));
    }
}