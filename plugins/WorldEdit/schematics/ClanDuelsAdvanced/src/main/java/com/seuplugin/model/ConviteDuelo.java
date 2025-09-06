
package com.seuplugin.model;

public class ConviteDuelo {
    private final String origem;
    private final String alvo;
    private final String enviadoPor;

    public ConviteDuelo(String origem, String alvo, String enviadoPor) {
        this.origem = origem;
        this.alvo = alvo;
        this.enviadoPor = enviadoPor;
    }

    public String getOrigem() { return origem; }
    public String getAlvo() { return alvo; }
    public String getEnviadoPor() { return enviadoPor; }
}
