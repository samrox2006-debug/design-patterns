package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 5: ENUM SINGLETON (MELHOR ABORDAGEM)
// ============================================================
/**
 * A forma MAIS RECOMENDADA de implementar Singleton em Java.
 * 
 * VANTAGENS:
 * ✅ Thread-safe automaticamente
 * ✅ Proteção contra reflexão
 * ✅ Proteção contra serialização
 * ✅ Código mais simples e limpo
 * ✅ Garantia da JVM de instância única
 */
enum DatabaseConnectionEnum {
    // A única instância - criada automaticamente pela JVM
    INSTANCE;
    
    private String connectionUrl;
    private boolean isConnected;
    
    // Construtor executado apenas uma vez
    DatabaseConnectionEnum() {
        System.out.println("Inicializando conexao (ENUM)...");
        this.connectionUrl = "jdbc:postgresql://localhost:5432/app";
        this.isConnected = true;
    }
    
    public void connect() {
        if (!isConnected) {
            System.out.println("Conectando...");
            isConnected = true;
        } else {
            System.out.println("Ja conectado!");
        }
    }
    
    public void disconnect() {
        System.out.println("Desconectando...");
        isConnected = false;
    }
    
    public void executeQuery(String sql) {
        if (isConnected) {
            System.out.println("Executando: " + sql);
        } else {
            System.out.println("Nao conectado!");
        }
    }
}