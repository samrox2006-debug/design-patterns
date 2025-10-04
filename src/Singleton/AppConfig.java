package Singleton;

// ============================================================
// EXEMPLO PRÁTICO: Sistema de Configuração Completo
// ============================================================
/**
 * Exemplo real de uso: Gerenciador de configurações da aplicação
 */
enum AppConfig {
    INSTANCE;
    
    private String databaseUrl;
    private String apiKey;
    private int maxConnections;
    private boolean debugMode;
    
    AppConfig() {
        // Simula carregamento de arquivo de configuração
        System.out.println("Carregando configuracos do arquivo...");
        this.databaseUrl = "jdbc:mysql://localhost:3306/app";
        this.apiKey = "abc123xyz789";
        this.maxConnections = 10;
        this.debugMode = true;
    }
    
    // Getters
    public String getDatabaseUrl() {
        return databaseUrl;
    }
    
    public String getApiKey() {
        return apiKey;
    }
    
    public int getMaxConnections() {
        return maxConnections;
    }
    
    public boolean isDebugMode() {
        return debugMode;
    }
    
    // Método para exibir todas as configurações
    public void exibirConfiguracoes() {
        System.out.println("\n===== CONFIGURACOES =====");
        System.out.println("Database: " + databaseUrl);
        System.out.println("API Key: " + apiKey);
        System.out.println("Max Connections: " + maxConnections);
        System.out.println("Debug Mode: " + debugMode);
        System.out.println("========================\n");
    }
}
