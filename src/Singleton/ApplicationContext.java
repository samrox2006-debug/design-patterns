package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 6: BILL PUGH SINGLETON (Holder Pattern)
// ============================================================
/**
 * Usa uma classe interna estática para segurar a instância.
 * Thread-safe, lazy loading, sem sincronização.
 * Alternativa elegante ao Double-Checked Locking.
 */
class ApplicationContext {
    
    // Construtor privado
    private ApplicationContext() {
        System.out.println("Inicializando Application Context...");
    }
    
    // Classe interna estática - carregada apenas quando referenciada
    private static class ContextHolder {
        private static final ApplicationContext INSTANCE = new ApplicationContext();
    }
    
    public static ApplicationContext getInstance() {
        return ContextHolder.INSTANCE;
    }
    
    public void inicializarApp() {
        System.out.println("Aplicacao inicializada!");
    }
}