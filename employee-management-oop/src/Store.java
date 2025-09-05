import java.util.*;

public class Store {
    private final List<Employee> data = new ArrayList<>();
    public void add(Employee e) { data.add(e); }
    public boolean update(int id, String name, String dept, double salary) {
        Employee e = find(id);
        if (e==null) return false;
        e.setName(name); e.setDepartment(dept); e.setSalary(salary);
        return true;
    }
    public boolean delete(int id) {
        Employee e = find(id);
        if (e==null) return false;
        return data.remove(e);
    }
    public List<Employee> all() { return new ArrayList<>(data); }
    public Employee find(int id) {
        for (Employee e : data) if (e.getId()==id) return e;
        return null;
    }
}