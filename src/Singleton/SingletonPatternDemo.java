package Singleton;

public class SingletonPatternDemo {
    
    public static void main(String[] args) {
        System.out.println("========== DEMONSTRACAO SINGLETON PATTERN ==========\n");
        
        // ===== TESTE 1: Eager Initialization =====
        System.out.println("--- TESTE 1: Eager Initialization ---");
        DatabaseConnectionEager db1 = DatabaseConnectionEager.getInstance();
        DatabaseConnectionEager db2 = DatabaseConnectionEager.getInstance();
        
        // Verifica se são a mesma instância
        System.out.println("db1 == db2? " + (db1 == db2)); // true
        db1.executeQuery("SELECT * FROM usuarios");
        System.out.println();
        
        
        // ===== TESTE 2: Lazy Initialization =====
        System.out.println("--- TESTE 2: Lazy Initialization ---");
        ConfigurationManagerLazy config1 = ConfigurationManagerLazy.getInstance();
        ConfigurationManagerLazy config2 = ConfigurationManagerLazy.getInstance();
        
        System.out.println("config1 == config2? " + (config1 == config2)); // true
        System.out.println("Ambiente: " + config1.getAmbiente());
        System.out.println();
        
        
        // ===== TESTE 3: Thread-Safe =====
        System.out.println("--- TESTE 3: Thread-Safe ---");
        LoggerThreadSafe logger = LoggerThreadSafe.getInstance();
        logger.log("Sistema iniciado");
        logger.log("Processando requisicao");
        System.out.println();
        
        
        // ===== TESTE 4: Double-Checked Locking =====
        System.out.println("--- TESTE 4: Double-Checked Locking ---");
        CacheManager cache = CacheManager.getInstance();
        cache.adicionarItem("usuario:1", "João Silva");
        cache.adicionarItem("usuario:2", "Maria Santos");
        System.out.println();
        
        
        // ===== TESTE 5: ENUM Singleton (MELHOR) =====
        System.out.println("--- TESTE 5: ENUM Singleton (Recomendado) ---");
        DatabaseConnectionEnum dbEnum1 = DatabaseConnectionEnum.INSTANCE;
        DatabaseConnectionEnum dbEnum2 = DatabaseConnectionEnum.INSTANCE;
        
        System.out.println("dbEnum1 == dbEnum2? " + (dbEnum1 == dbEnum2)); // true
        dbEnum1.connect();
        dbEnum1.executeQuery("INSERT INTO produtos VALUES (1, 'Notebook')");
        dbEnum1.disconnect();
        System.out.println();
        
        
        // ===== TESTE 6: Bill Pugh Singleton =====
        System.out.println("--- TESTE 6: Bill Pugh Singleton ---");
        ApplicationContext appContext = ApplicationContext.getInstance();
        appContext.inicializarApp();
        System.out.println();
        
        
        // ===== TESTE 7: Exemplo Prático Completo =====
        System.out.println("--- TESTE 7: Exemplo Pratico - App Config ---");
        
        // Acessa configurações em diferentes partes do código
        AppConfig config = AppConfig.INSTANCE;
        config.exibirConfiguracoes();
        
        // Em outro lugar da aplicação
        String dbUrl = AppConfig.INSTANCE.getDatabaseUrl();
        System.out.println("Conectando em: " + dbUrl);
        
        // Em mais outro lugar
        if (AppConfig.INSTANCE.isDebugMode()) {
            System.out.println("Modo Debug ativado!");
        }
        
        
        // ===== TESTE 8: Multi-threading =====
        System.out.println("\n--- TESTE 8: Testando em Multi-threading ---");
        
        // Cria múltiplas threads tentando obter a instância
        for (int i = 0; i < 5; i++) {
            final int threadNum = i + 1;
            new Thread(() -> {
                DatabaseConnectionEnum db = DatabaseConnectionEnum.INSTANCE;
                System.out.println("Thread " + threadNum + " obteve instancia: " + db.hashCode());
            }).start();
        }
        
        System.out.println("\n========== FIM DA DEMONSTRACAO ==========");
    }
}
