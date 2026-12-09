package eventregistrationmanager;

public class Participant implements java.io.Serializable {
    

    private String participantId;
    private String fullName;
    private String email;
    private String registrationStatus;
    private java.time.LocalDateTime deletedOn;

    
    public Participant(String participantId, String fullName, String email, String registrationStatus) {
        this.participantId = participantId;
        this.fullName = fullName;
        this.email = email;
        this.registrationStatus = registrationStatus;
    }
      public String getParticipantId() {
        return participantId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getRegistrationStatus() {
        return registrationStatus;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRegistrationStatus(String registrationStatus) {
        this.registrationStatus = registrationStatus;
    }
    public java.time.LocalDateTime getDeletedOn() {
    return deletedOn;
}

    public void setDeletedOn(java.time.LocalDateTime deletedOn) {
    this.deletedOn = deletedOn;
}
    public String getParticipantDetails() {
    return "Participant ID: " + participantId + "\nName: " + fullName + "\nEmail: " + email + "\nStatus: " + registrationStatus;
}
}
