package healthcare;

public class Hospital {
    private String hospitalName;
    private String city;
    public Hospital(String hospitalName, String city) {
        this.hospitalName = hospitalName;
        this.city = city;
    }
    public String getHospitalName() {
        return hospitalName;
    }
    public String getCity() {
        return city;
    }
    @Override
    public String toString() {
        return "Hospital{name='" + hospitalName + "', city='" + city + "'}";
    }
}
