/**
 * @description: Lop mo ta quan ly danh sach khoa hoc
 * @author: Truong Quoc Bao
 * @version: 1.0
 * @created: Sep 1, 2025 9:08:40 PM
 */
package iuh.fit.se;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class CourseList {
    private Course[] courses;
    private int count;

    public CourseList(int initialSize) {
        if (initialSize <= 0) {
            throw new IllegalArgumentException("Kich thuoc mang phai lon hon 0.");
        }
        this.courses = new Course[initialSize];
        this.count = 0;
    }
    public boolean addCourse(Course course) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(course.getId())) {
                System.err.printf("Ma khoa hoc %s da ton tai.\n", course.getId());
                return false;
            }
        }
        if (count < courses.length) {
            courses[count++] = course;
            return true;
        } else {
            System.err.println("Danh sach khoa hoc da day.");
            return false;
        }
    }
    public Course[] getCourses() {
        return Arrays.copyOf(courses, count);
    }
    public boolean removeCourse(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[--count] = null;
                System.out.printf("Da xoa khoa hoc voi ID %s\n", id);
                return true;
            }
        }
        System.err.printf("Khong tim thay khoa hoc voi ID %s\n", id);
        return false;
    }

    public Course searchCourseById(String id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId().equalsIgnoreCase(id)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course[] searchCourseByTitle(String title) {
        Course[] result = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTitle().toLowerCase().contains(title.toLowerCase())) {
                result[foundCount++] = courses[i];
            }
        }
        return foundCount > 0 ? Arrays.copyOf(result, foundCount) : null;
    }

    public Course[] searchCourseByDepartment(String department) {
        Course[] result = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getDepartment().equalsIgnoreCase(department)) {
                result[foundCount++] = courses[i];
            }
        }
        return foundCount > 0 ? Arrays.copyOf(result, foundCount) : null;
    }

    public Course[] sortCourses() {
        Course[] sortedCourses = Arrays.copyOf(courses, count);
        Arrays.sort(sortedCourses, Comparator.comparing(Course::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sortedCourses;
    }

    public Course[] findMaxCreditCourses() {
        if (count == 0) return null;

        int maxCredit = Arrays.stream(courses, 0, count)
                              .mapToInt(Course::getCredit)
                              .max()
                              .orElse(0);

        Course[] result = new Course[count];
        int foundCount = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredit() == maxCredit) {
                result[foundCount++] = courses[i];
            }
        }
        return foundCount > 0 ? Arrays.copyOf(result, foundCount) : null;
    }

    public String findDepartmentWithMostCourses() {
        if (count == 0) return null;

        Map<String, Integer> deptCount = new HashMap<>();
        for (int i = 0; i < count; i++) {
            String dept = courses[i].getDepartment();
            deptCount.put(dept, deptCount.getOrDefault(dept, 0) + 1);
        }

        String mostCoursesDept = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : deptCount.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostCoursesDept = entry.getKey();
            }
        }
        return mostCoursesDept;
    }
}
