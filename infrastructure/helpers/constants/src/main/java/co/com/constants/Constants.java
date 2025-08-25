package co.com.constants;

public final class Constants {
    private Constants() {}

    public static final class Messages {
        private Messages() {}
        public static final String VALIDATION_ERROR = "Error de validación";
        public static final String INTERNAL_ERROR = "Ocurrió un error inesperado.";
        public static final String CREATED_SUCCESS = "Creado correctamente";
        public static final String AMOUNT_REQUIRED = "El campo 'amount' es obligatorio y debe ser mayor que 0.";
        public static final String TERM_REQUIRED = "El campo 'term' es obligatorio y debe ser mayor que 0.";
        public static final String CLIENT_DOCUMENT_REQUIRED = "El campo 'clientDocument' es obligatorio.";
        public static final String LOANTYPE_INVALID = "El tipo de préstamo seleccionado no es válido.";
    }

    public static final class ErrorCodes {
        private ErrorCodes() {}
        public static final String VALIDATION = "VALIDATION_ERROR";
        public static final String NOT_FOUND = "NOT_FOUND";
        public static final String INTERNAL = "INTERNAL_ERROR";
    }

    public static final class LoanTypes {
        private LoanTypes() {}
        public static final String FREE_INVESTMENT = "LIBRE INVERSION";
        public static final String VEHICLE = "VEHICULAR";
        public static final String MORTGAGE = "HIPOTECARIO";
        public static final String STUDY = "ESTUDIO";
    }
}
