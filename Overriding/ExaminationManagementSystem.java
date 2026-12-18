class Examination {

    public void calculateResult() {
        System.out.println("General Examination Result");
    }
}

// Theory Examination
class TheoryExamination extends Examination {

    double written, internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    @Override
    public void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);
        System.out.println("Theory Result: " + result);
    }
}

// Practical Examination
class PracticalExamination extends Examination {

    double practical, viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

    @Override
    public void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);
        System.out.println("Practical Result: " + result);
    }
}

// Project Examination
class ProjectExamination extends Examination {

    double project, presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

    @Override
    public void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);
        System.out.println("Project Result: " + result);
    }
}

public class ExaminationManagementSystem {

    public static void main(String[] args) {

        Examination[] exams = {
            new TheoryExamination(80, 90),
            new PracticalExamination(85, 95),
            new ProjectExamination(90, 80)
        };

        for (Examination e : exams) {
            e.calculateResult();
        }
    }
}
