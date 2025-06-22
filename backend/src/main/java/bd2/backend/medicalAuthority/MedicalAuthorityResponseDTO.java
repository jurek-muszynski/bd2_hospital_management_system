package bd2.backend.medicalAuthority;

/**
 * DTO used for returning medical authority data.
 * Contains essential information about the medical authority and its related entities.
 */
public class MedicalAuthorityResponseDTO {
    private Long id;
    private PatientRef patient;
    private AuthorityRef authority;

    public MedicalAuthorityResponseDTO() {
    }

    public MedicalAuthorityResponseDTO(Long id, PatientRef patient, AuthorityRef authority) {
        this.id = id;
        this.patient = patient;
        this.authority = authority;
    }

    // Getters only
    public Long getId() {
        return id;
    }

    public PatientRef getPatient() {
        return patient;
    }

    public AuthorityRef getAuthority() {
        return authority;
    }

    public static class PatientRef {
        private Long id;

        public PatientRef() {
        }

        public PatientRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }

    public static class AuthorityRef {
        private Long id;

        public AuthorityRef() {
        }

        public AuthorityRef(Long id) {
            this.id = id;
        }

        public Long getId() {
            return id;
        }
    }
}