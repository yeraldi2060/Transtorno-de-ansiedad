package diagnosticoansiedad;

public class DiagnosticoGlobal {

    private static String diagnostico;

    public static void setDiagnostico(String d) {
        diagnostico = d;
    }

    public static String getDiagnostico() {
        return diagnostico;
    }
}

