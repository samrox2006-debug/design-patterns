package Singleton;

// ============================================
// 1. SINGLETON PATTERN
// ============================================

// Garante que uma classe tenha apenas uma instância e fornece um ponto global de acesso a ela

class DatabaseConnection {
    // Instância única da classe (static)
    private static DatabaseConnection instance;
    
    // Construtor privado impede instanciação direta
    private DatabaseConnection() {
        System.out.println("Conectando ao banco de dados...");
    }
    
    // Método público para obter a única instância
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public void query(String sql) {
        System.out.println("Executando: " + sql);
    }
}