public class Appointment {

    private long id;
    private String patientName;
    private String doctorName;
    private String visitDate;
    private double price;
    private boolean confirmed;

    public Appointment() {
    }

    public Appointment(long id, String patientName, String doctorName) {
        this.id = id;
        this.patientName = patientName;
        this.doctorName = doctorName;
    }

    public Appointment(long id, String patientName, String doctorName,
                       String visitDate, double price, boolean confirmed) {

        this(id, patientName, doctorName);

        this.visitDate = visitDate;
        this.price = price;
        this.confirmed = confirmed;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public void setConfirmed(boolean confirmed) {
        this.confirmed = confirmed;
    }
}

