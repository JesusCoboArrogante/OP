package org.example.onepiece.database;

import org.example.onepiece.config.Config;
import org.example.onepiece.dao.PersonajeDao;
import org.jdbi.v3.core.Jdbi;

import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class JdbiManager {
    private static JdbiManager instance;
    private final Jdbi jdbi;
    private final Logger logger = (Logger) LoggerFactory.getLogger(JdbiManager.class);

    public JdbiManager() throws IOException {
        logger.info("Creando instancia de JdbiManager y configurando el JDBI");
        String url = Config.getInstance().getDatabaseUrl();
        boolean initTables = Config.getInstance().isDataInitTables();


        this.jdbi = Jdbi.create(url);

        jdbi.installPlugin(new SqlObjectPlugin());

        if (initTables){
            logger.info("Inicializando tablas en la base de datos");
            executesSqlScriptFromResources("tables.sql");
        }
    }

    static synchronized void resetForTests(){
        instance = null;
    }
    public static synchronized JdbiManager getInstance() throws IOException {
        if (instance == null){
            instance = new JdbiManager();
        }
        return instance;
    }

    public PersonajeDao getPersonajeDao(){
        logger.info("Obtener el DAO de los Personajes");
        return  jdbi.onDemand(PersonajeDao.class);
    }

    private void executesSqlScriptFromResources (String resourcePath) throws IOException {
        logger.debug("Cargando el script desde recursos: " + resourcePath);
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath); BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String script = reader.lines().collect(Collectors.joining("\n"));
            jdbi.useHandle(handle -> handle.createScript(script).execute());
        } catch (Exception e){
            logger.error("Error al ejecutar el script SQL desde recursos: {}", resourcePath, e);
            logger.error("Error: {}", e.getMessage());
        }
    }
}
