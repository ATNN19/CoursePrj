/**
 * @description: Lop mo ta cach hoat dong quan ly danh sach khoa hoc
 * @author: Truong Quoc Bao
 * @version: 1.0
 * @created: Sep 1, 2025 9:08:40 PM
 */
package iuh.fit.se;

import java.util.InputMismatchException;
import java.util.Scanner;


public class TestCourse {

    private static CourseList courseList;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("--- QUAN LY DANH SACH KHOA HOC ---");
        int initialSize = 0;

        while (true) {
            System.out.print("Nhap so luong khoa hoc toi da ban muon quan ly: ");
            try {
                initialSize = scanner.nextInt();
                scanner.nextLine();
                if (initialSize > 0) {
                    courseList = new CourseList(initialSize);
                    break;
                } else {
                    System.err.println("So luong phai lon hon 0.");
                }
            } catch (InputMismatchException e) {
                System.err.println("Vui long nhap mot so nguyen.");
                scanner.next();
            }
        }
        System.out.println("Nhap thong tin cac khoa hoc ban dau:");
        for (int i = 0; i < initialSize; i++) {
            System.out.printf("=== Khoa hoc thu %d ===\n", i + 1);
            addCourseUI();
        }

        int choice;
        do {
            showMenu();
            choice = getChoice();
            switch (choice) {
                case 1:
                    addCourseUI();
                    break;
                case 2:
                    showAllCourses();
                    break;
                case 3:
                    removeCourseUI();
                    break;
                case 4:
                    searchCourseByIdUI();
                    break;
                case 5:
                    searchCourseByTitleUI();
                    break;
                case 6:
                    searchCourseByDepartmentUI();
                    break;
                case 7:
                    sortAndShowCourses();
                    break;
                case 8:
                    findAndShowMaxCreditCourses();
                    break;
                case 9:
                    findAndShowMostCoursesDepartment();
                    break;
                case 0:
                    System.out.println("Chuong trinh ket thuc.");
                    break;
                default:
                    System.err.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n===== MENU =====");
        System.out.println("1. Them mot khoa hoc moi");
        System.out.println("2. Hien thi tat ca khoa hoc");
        System.out.println("3. Xoa mot khoa hoc theo ma ID");
        System.out.println("4. Tim kiem mot khoa hoc theo ma ID");
        System.out.println("5. Tim kiem cac khoa hoc theo ten");
        System.out.println("6. Tim kiem cac khoa hoc theo khoa");
        System.out.println("7. Sap xep khoa hoc theo ten");
        System.out.println("8. Tim cac khoa hoc co so tin chi lon nhat");
        System.out.println("9. Tim khoa co nhieu khoa hoc nhat");
        System.out.println("0. Thoat");
        System.out.print("Nhap lua chon cua ban: ");
    }
    private static int getChoice() {
        int choice = -1;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (InputMismatchException e) {
            System.err.println("Vui long nhap mot so.");
            scanner.next();
        }
        return choice;
    }

    private static void addCourseUI() {
        try {
            System.out.print("Nhap ma khoa hoc: ");
            String id = scanner.nextLine();
            System.out.print("Nhap ten khoa hoc: ");
            String title = scanner.nextLine();
            System.out.print("Nhap so tin chi: ");
            int credit = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Nhap khoa phu trach: ");
            String department = scanner.nextLine();

            Course newCourse = new Course(id, title, credit, department);
            if (courseList.addCourse(newCourse)) {
                System.out.println("Them khoa hoc thanh cong!");
            }
        } catch (InputMismatchException e) {
            System.err.println("Du lieu nhap khong hop le.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.err.println("Loi: " + e.getMessage());
        }
    }

    private static void removeCourseUI() {
        System.out.print("Nhap ma ID khoa hoc can xoa: ");
        String id = scanner.nextLine();
        courseList.removeCourse(id);
    }

    private static void searchCourseByIdUI() {
        System.out.print("Nhap ma ID khoa hoc can tim: ");
        String id = scanner.nextLine();
        Course course = courseList.searchCourseById(id);
        if (course != null) {
            System.out.println("Tim thay khoa hoc:");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.printf("%-10s %-30s %-10s %s\n", "ID", "Ten Khoa Hoc", "Tin Chi", "Khoa");
            System.out.println("--------------------------------------------------------------------------------");
            System.out.println(course);
            System.out.println("--------------------------------------------------------------------------------");
        } else {
            System.err.println("Khong tim thay khoa hoc co ID: " + id);
        }
    }

    private static void searchCourseByTitleUI() {
        System.out.print("Nhap ten khoa hoc can tim (tim tuong doi): ");
        String title = scanner.nextLine();
        Course[] courses = courseList.searchCourseByTitle(title);
        showCourses(courses, "Tim thay cac khoa hoc theo ten:");
    }

    private static void searchCourseByDepartmentUI() {
        System.out.print("Nhap ten khoa phu trach can tim: ");
        String department = scanner.nextLine();
        Course[] courses = courseList.searchCourseByDepartment(department);
        showCourses(courses, "Tim thay cac khoa hoc theo khoa:");
    }

    private static void sortAndShowCourses() {
        Course[] sortedCourses = courseList.sortCourses();
        showCourses(sortedCourses, "Danh sach khoa hoc da sap xep theo ten:");
    }

    private static void findAndShowMaxCreditCourses() {
        Course[] courses = courseList.findMaxCreditCourses();
        showCourses(courses, "Cac khoa hoc co so tin chi lon nhat:");
    }

    private static void findAndShowMostCoursesDepartment() {
        String department = courseList.findDepartmentWithMostCourses();
        if (department != null) {
            System.out.println("Khoa phu trach co nhieu khoa hoc nhat: " + department);
        } else {
            System.err.println("Danh sach khoa hoc hien dang rong.");
        }
    }

    private static void showAllCourses() {
        showCourses(courseList.getCourses(), "Danh sach tat ca khoa hoc:");
    }

    private static void showCourses(Course[] courses, String header) {
        if (courses == null || courses.length == 0) {
            System.out.println("Khong tim thay khoa hoc nao hoac danh sach rong.");
            return;
        }

        System.out.println(header);
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-10s %-30s %-10s %s\n", "ID", "Ten Khoa Hoc", "Tin Chi", "Khoa");
        System.out.println("--------------------------------------------------------------------------------");
        for (Course course : courses) {
            System.out.println(course);
        }
        System.out.println("--------------------------------------------------------------------------------");
    }
}



