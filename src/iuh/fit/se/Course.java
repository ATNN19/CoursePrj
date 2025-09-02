 /**
 * @description: Lớp mô tả 1 khóa học
 * @author: Truong Quoc Bao
 * @version: 1.0
 * @created: Sep 1, 2025 9:08:25 PM
 */
package iuh.fit.se;

public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;
    
    
    public Course() {
		
	}

	public Course(String id, String title, int credit, String department) {
        setId(id);
        setTitle(title);
        setCredit(credit);
        setDepartment(department);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.length() < 3) {
            throw new IllegalArgumentException("ID phai lon hon 3");
        }
        for (char c : id.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                throw new IllegalArgumentException("ID chi chua chu cai va chu so");
            }
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma lop hoc khong duoc rong");
        }
        this.title = title.trim();
    }

    public int getCredit() {
        return credit;
    }

    public void setCredit(int credit) {
        if (credit <= 0) {
            throw new IllegalArgumentException("So tin chi phai lon hon 0");
        }
        this.credit = credit;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
	@Override
	public String toString() {
	    return String.format("%-10s %-30s %-10d %s",
	            id, title, credit, department);
	}
}



