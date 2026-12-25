package ru.nsu.sshadrin2.marklist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Semester {
    public static class Record {
        private final String discipline;
        private final AssessmentType assessmentType;
        private final Grade grade;

        public Record(String discipline, AssessmentType assessmentType, Grade grade) {
            this.discipline = discipline;
            this.assessmentType = assessmentType;
            this.grade = grade;
        }

        /**
         * Get discipline name.
         *
         * @return discipline name
         */
        public String getDiscipline() {
            return discipline;
        }


        public AssessmentType getControlType() {
            return assessmentType;
        }

        public Grade getGrade() {
            return grade;
        }
    }


    private final int number;
    private ArrayList<Record> records;

    public Semester(int number) {
        if (number < 1 || number > 8) {
            throw new IllegalArgumentException(
                    "Semester number must be in range from 1 to 8, got: " + number);
        }
        this.number = number;
        records = new ArrayList<>();
    }

    public int getNumber() {
        return number;
    }

    public void addRecord(Record record) {
        if (record == null) {
            throw new IllegalArgumentException("record must not be null");
        }
        records.add(record);
    }

    public List<Record> getRecords() {
        return Collections.unmodifiableList(records);
    }
}
