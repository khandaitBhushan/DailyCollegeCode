package ClassAssignments.Assignments_06;

import java.util.*;

class Patient{
    int id;
    int priority;
    String name;

    public Patient(int id, int priority, String name) {
        this.id = id;
        this.priority = priority;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", priority=" + priority +
                ", name='" + name + '\'' +
                '}';
    }
}
public class HospitalManagementSystem {
    public static void main(String[] args) {
        List<Patient> patientList = new ArrayList<>();
        patientList.add(new Patient(1,1,"John"));
        patientList.add(new Patient(2,3,"Paul"));
        patientList.add(new Patient(3,2,"Mack"));

        Set<Integer>uniqueAdhar = new HashSet<>();
        uniqueAdhar.add(220100);
        uniqueAdhar.add(220200);
        uniqueAdhar.add(220100);

        Set<Patient>recentVisit = new LinkedHashSet<>();
        recentVisit.add(patientList.get(2));
        recentVisit.add(patientList.get(1));

        Queue<Patient>emergency = new PriorityQueue<>((a,b)->Integer.compare(a.priority,b.priority));
        emergency.addAll(patientList);

        Deque<String>undoRedo = new ArrayDeque<>();
        undoRedo.add("Register Ravi");
        undoRedo.add("Register Ayesha");

        System.out.println("Undo : "+undoRedo.pop());

        HashMap<Integer,String>record = new HashMap<>();
        record.put(1,"Fever");
        record.put(2,"accident");

        Map<String,String>appointment = new HashMap<>();
        appointment.put("2025-09-11","Ravi");
        appointment.put("2025-09-12","Arav");

        System.out.println("Removing Discharge patient");
        Iterator<Patient> iterator = patientList.iterator();
        while (iterator.hasNext()){
            String name = iterator.next().name;
            if(name.equals("Ravi")) {
                iterator.remove();
                System.out.println(name+" is removed");
            }
        }

        System.out.println("Patient : "+patientList.toString());

        ListIterator<Patient> litr = patientList.listIterator();
        while (litr.hasNext()) {
            if (litr.next().name.equals("Ravi")) {
                litr.set(new Patient(1, 2,"Ravi Kumar"));
            }
        }

        System.out.println("Patients: " + patientList);
        System.out.println("Emergency Case: " +
                emergency.poll());
        System.out.println("Recent Visits: " + recentVisit);
        System.out.println("Records: " + record);
        System.out.println("Appointments: " +
                appointment);


    }
}
