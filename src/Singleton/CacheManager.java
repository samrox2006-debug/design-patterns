package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 4: DOUBLE-CHECKED LOCKING (Recomendado)
// ============================================================
/**
 * Otimização do thread-safe. Verifica duas vezes antes de sincronizar.
 * Melhor performance que sincronização completa.
 * volatile garante visibilidade entre threads.
 */

class CacheManager {
    // volatile garante que mudanças sejam visíveis para todas as threads
    private static volatile CacheManager instance;
    private int itemsEmCache = 0;
    
    private CacheManager() {
        System.out.println("Inicializando cache...");
    }
    
    public static CacheManager getInstance() {
        // Primeira verificação (sem lock) - performance
        if (instance == null) {
            // Bloco sincronizado apenas se necessário
            synchronized (CacheManager.class) {
                // Segunda verificação (com lock) - segurança
                if (instance == null) {
                    instance = new CacheManager();
                }
            }
        }
        return instance;
    }
    
    public void adicionarItem(String chave, Object valor) {
        itemsEmCache++;
        System.out.println("Item adicionado ao cache. Total: " + itemsEmCache);
    }
}


