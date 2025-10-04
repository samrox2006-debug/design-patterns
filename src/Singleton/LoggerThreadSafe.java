package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 3: THREAD-SAFE (Sincronizado)
// ============================================================
/**
 * Versão thread-safe usando synchronized.
 * Seguro para ambientes multi-thread, mas tem impacto na performance.
 */

class LoggerThreadSafe {
    private static LoggerThreadSafe instance;
    
    private LoggerThreadSafe() {
        System.out.println("Inicializando sistema de logs...");
    }
    
    // Método sincronizado - apenas uma thread por vez
    public static synchronized LoggerThreadSafe getInstance() {
        if (instance == null) {
            instance = new LoggerThreadSafe();
        }
        return instance;
    }
    
    public void log(String mensagem) {
        System.out.println("[LOG] " + mensagem);
    }
}