package healthcare;

public class Main {
    public static void main(String[] args) {
        Patient patient1 = new Patient("Alice", 30, "Flu");
        Patient patient2 = new Patient("Bob", 45, "Diabetes");
        MedicalProfessional doctor = new MedicalProfessional("Dr. Smith", "Therapist");
        Hospital hospital = new Hospital("City Hospital", "Astana");
        System.out.println(patient1);
        System.out.println(patient2);
        System.out.println(doctor);
        System.out.println(hospital);
        System.out.println("Are patients the same age? " +
                (patient1.getAge() == patient2.getAge()));
    }
}
