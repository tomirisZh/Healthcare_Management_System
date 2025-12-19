package healthcare;

public class MedicalProfessional {
    private String name;
    private String specialization;
    public MedicalProfessional(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }
    public String getName() {
        return name;
    }
    public String getSpecialization() {
        return specialization;
    }
    @Override
    public String toString() {
        return "MedicalProfessional{name='" + name + "', specialization='" + specialization + "'}";
    }
}
