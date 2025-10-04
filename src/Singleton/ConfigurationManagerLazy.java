package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 2: LAZY INITIALIZATION (Inicialização Preguiçosa)
// ============================================================
/**
 * Cria a instância apenas quando é solicitada pela primeira vez.
 * NÃO é thread-safe! Múltiplas threads podem criar várias instâncias.
 */

class ConfigurationManagerLazy {
    private static ConfigurationManagerLazy instance;
    private String ambiente;
    
    private ConfigurationManagerLazy() {
        System.out.println("Carregando configuracoes...");
        this.ambiente = "PRODUCAO";
    }
    
    // Cria apenas quando necessário (lazy)
    public static ConfigurationManagerLazy getInstance() {
        if (instance == null) {
            instance = new ConfigurationManagerLazy();
        }
        return instance;
    }
    
    public String getAmbiente() {
        return ambiente;
    }
}
