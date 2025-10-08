public class Student {
    private String name;
    private String id;
    private String group;
    private String email;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * comment.
     */
    public Student() {
        this.name = "Student";
        this.id = "000";
        this.group = "K62CB";
        this.email = "uet@vnu.edu.vn";
    }

    /**
     * comment.
     */
    public Student(String name, String id, String email) {
        this.name = name;
        this.id = id;
        this.group = "K62CB";
        this.email = email;
    }

    /**
     * comment.
     */
    public Student(Student s) {
        this.name = s.getName();
        this.id = s.getId();
        this.group = s.getGroup();
        this.email = s.getEmail();
    }

    /**
     * comment.
     */
    public String getInfo() {
        String res = name + " - " + id + " - " + group + " - " + email;
        return res;
    }

}
public class StudentManagement {
    Student[] students = new Student[100];
    int studentsNum = 0;

    /**
     * comment.
     */
    public static boolean sameGroup(Student s1, Student s2) {
        return (s1.getGroup().equals(s2.getGroup()));
    }

    /**
     * comment.
     */
    public void addStudent(Student newStudent) {
        for (int i = 0; i < studentsNum; i++) {
            if (students[i].getInfo().equals(newStudent.getInfo())) {
                return;
            }
        }

        students[studentsNum] = newStudent;
        studentsNum++;
    }

    /**
     * comment.
     */
    public String studentsByGroup() {
        String res = "";
        boolean[] checked = new boolean[studentsNum];
        for (int i = 1; i < studentsNum; i++) {
            checked[i] = false;
        }

        for (int i = 0; i < studentsNum; i++) {
            if (!checked[i]) {
                res += students[i].getGroup() + "\n";
                res += students[i].getInfo() + "\n";
                checked[i] = true;
                for (int j = i + 1; j < studentsNum; j++) {
                    if (sameGroup(students[i], students[j])) {
                        res += students[j].getInfo() + "\n";
                        checked[j] = true;
                    }
                }
            }
        }

        return res;
    }

    /**
     * comment.
     */
    public void removeStudent(String id) {
        int pos = -1;
        for (int i = 0; i < studentsNum; i++) {
            if (students[i].getId().equals(id)) {
                pos = i;
                break;
            }
        }
        if (pos == -1) {
            return;
        }

        System.arraycopy(students, pos + 1, students, pos, studentsNum - pos - 1);
        students[studentsNum - 1] = null;
        studentsNum--;
    }

}
