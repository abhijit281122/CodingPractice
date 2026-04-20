package abhijit.streams.student;

import java.util.*;
import java.util.stream.Collectors;

public class StudentMain {
    public static void main(String[] args) {

        List<Student> studlist = Arrays.asList(
                new Student(1, "Rohit", "Kumar", 30, "Male", "Mechanical Engineering", 2015, "Mumbai", 122),
                new Student(2, "Pulkit", "Singh", 56, "Male", "Computer Engineering", 2018, "Delhi", 67),
                new Student(3, "Ankit", "Patil", 25, "Female", "Mechanical Engineering", 2019, "Kerala", 164),
                new Student(4, "Satish", "Malag", 30, "Male", "Mechanical Engineering", 2014, "Kerala", 26),
                new Student(5, "Roshan", "Mukd", 23, "Male", "Biotech Engineering", 2022, "Mumbai", 12),
                new Student(6, "Chetan", "Star", 24, "Male", "Mechanical Engineering", 2023, "Karnataka", 90),
                new Student(7, "Arun", "Vittal", 26, "Male", "Electronics Engineering", 2014, "Karnataka", 324),
                new Student(8, "Nam", "Dev", 31, "Male", "Computer Engineering", 2014, "Karnataka", 433),
                new Student(9, "Sonu", "Shankar", 27, "Female", "Computer Engineering", 2018, "Karnataka", 7),
                new Student(10, "Shubham", "Pandey", 26, "Male", "Instrumentation Engineering", 2017, "Mumbai", 98)
        );

        //Find Students Whose First Name Starts with 'A':
        List<String> startsWithA = studlist.stream().map(Student::getFirstName).filter(firstName -> firstName.startsWith("A")).toList();
        System.out.println(startsWithA);

        //Group Students by Department Name:
        Map<String, List<Student>> deptWise = studlist.stream().collect(Collectors.groupingBy(Student::getDepartmantName));
        System.out.println(deptWise);

        //Count the Total Number of Students:
        long countOfStudents = studlist.stream().count();
        System.out.println("Number of Students: " +countOfStudents);

        //Find the Maximum Age:
        Student maxAge = studlist.stream().max(Comparator.comparing(Student::getAge)).get();
        System.out.println(maxAge);

        //Find All Unique Department Names:
        List<String> uniqueListDept = studlist.stream().map(Student::getDepartmantName).distinct().toList();
        System.out.println(uniqueListDept);

        //Count Students in Each Department:
        Map<String, Long> countDeptWise = studlist.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting()));
        System.out.println(countDeptWise);

        //Find Students Below Age 30:
        List<String> ageLessThan30 = studlist.stream().filter(s -> s.getAge() < 30).map(Student::getFirstName).toList();
        System.out.println(ageLessThan30);

        //Find Students with Rank Between 50 and 100:
        List<String> rankBtwn50And100 = studlist.stream().filter(st -> st.getRank() > 50 && st.getRank() < 100).map(Student::getFirstName).toList();
        System.out.println(rankBtwn50And100);

        //Average Age of Male and Female Students:
        Map<String, Double> avgAge = studlist.stream().collect(Collectors.groupingBy(Student::getGender, Collectors.averagingDouble(Student::getAge)));
        System.out.println(avgAge);

        //Find Department with Maximum Number of Students:
        Map.Entry<String, Long> deptWithMaxStudents = studlist.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(deptWithMaxStudents);

        //Find Students in Delhi and Sort by Name:
        List<Student> sortingDelhi = studlist.stream().filter(st -> st.getCity().equals("Delhi")).sorted(Comparator.comparing(Student::getFirstName)).toList();
        System.out.println(sortingDelhi);

        //Average Rank in Each Department:
        Map<String, Double> avgDept = studlist.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.averagingDouble(Student::getRank)));
        System.out.println(avgDept);

        //Sort Students by Rank:
        List<Student> sortByRank = studlist.stream().sorted(Comparator.comparing(Student::getRank)).toList();
        System.out.println(sortByRank);

        //Find the Student with the Second Highest Rank:
        Student secondRank = studlist.stream().sorted(Comparator.comparing(Student::getRank)).skip(1).findFirst().get();
        System.out.println(secondRank);

        //Find the Highest Rank (Lowest Value) in Each Department:
        Map<String, Optional<Student>> lowestRankDeptWise = studlist.stream().collect(Collectors.groupingBy(Student::getDepartmantName, Collectors.maxBy(Comparator.comparing(Student::getRank))));
        System.out.println(lowestRankDeptWise);
    }

}
