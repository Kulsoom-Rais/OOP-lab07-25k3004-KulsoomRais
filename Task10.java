class Course{
    public double calculateGrade(int assignments, int exams){
        return 0.0;
    }
}
class ProgrammingCourse extends Course{
    @Override
    public double calculateGrade(int assignments, int exams){
        return ((assignments*0.4)+(exams*0.6));
    }
}
class MathematicsCourse extends Course{
    @Override
    public double calculateGrade(int assignments, int exams){
        return ((assignments*0.35)+(exams*0.65));
    }
}
class DesignCourse extends Course{
    @Override
    public double calculateGrade(int assignments, int exams){
        return ((assignments*0.5)+(exams*0.5));
    }
}

public class Task10 {
    public static void main(String[] args){
        Course course;

        course = new ProgrammingCourse();
        System.out.println("Programming grade: "+ course.calculateGrade(80, 90));

        course = new MathematicsCourse();
        System.out.println("Mathematics grade: "+ course.calculateGrade(85, 92));

        course = new DesignCourse();
        System.out.println("Programming grade: "+ course.calculateGrade(87, 89));


    }
}
