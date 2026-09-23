package org.sebsy.compta.infra;

public class Env {

    public static String Required(String variable) {
        String envVariable = System.getenv(variable);
        if (envVariable == null || envVariable.isBlank() ) {
            throw new IllegalStateException(
                    """
                    La variable "%s" doit être déclarée avant de lancer l'app
                    """.formatted(variable));
        }
        return envVariable;
    }

}

