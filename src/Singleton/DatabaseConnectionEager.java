package Singleton;

// ============================================================
// IMPLEMENTAÇÃO 1: EAGER INITIALIZATION (Inicialização Antecipada)
// ============================================================
/**
 * Cria a instância no momento do carregamento da classe.
 * Thread-safe por padrão, mas pode desperdiçar recursos se nunca for usada.
 */
class DatabaseConnectionEager {
    // Instância criada imediatamente quando a classe é carregada
    private static final DatabaseConnectionEager INSTANCE = new DatabaseConnectionEager();
    
    private String connectionUrl;
    
    // Construtor privado - impede criação de novas instâncias
    private DatabaseConnectionEager() {
        System.out.println("Conectando ao banco de dados...");
        this.connectionUrl = "jdbc:mysql://localhost:3306/meudb";
    }
    
    // Método público para obter a instância única
    public static DatabaseConnectionEager getInstance() {
        return INSTANCE;
    }
    
    public void executeQuery(String sql) {
        System.out.println("Executando query: " + sql);
    }
}

