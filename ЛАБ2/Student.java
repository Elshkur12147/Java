
public class Student {
    private String name;
    private int[] grades;

    public Student(String name, int[] grades) {
        this.name = name;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int[] getGrades() {
        return grades;
    }

    public void setGrades(int[] grades) {
        this.grades = grades;
    }

    @Override
    public String toString() {
        if (grades == null || grades.length == 0) {
            return name + ": []";
        }
        StringBuilder sb = new StringBuilder(name + ": [");
        for (int i = 0; i < grades.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(grades[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
