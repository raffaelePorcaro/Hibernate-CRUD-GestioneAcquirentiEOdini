package configuration;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import entity.Acquirente;
import entity.Ordine;
import entity.Residenza;

public class HibernateUtil {

	
	private static SessionFactory sessionFactory;
	
	
	
	public static SessionFactory getSessionFactory() {
		if (sessionFactory == null) {

			Configuration config = new Configuration();
			Properties settings = new Properties();
			
			settings.put(Environment.DRIVER, "com.mysql.jdbc.Driver");
			settings.put(Environment.URL, "jdbc:mysql://localhost:3306/scuolaMusicale");
			
			//credenziali
			settings.put(Environment.USER, "root");
			settings.put(Environment.PASS, "root");
			settings.put(Environment.DIALECT, "org.hibernate.dialect.MySQL8Dialect");
			settings.put(Environment.SHOW_SQL, "true");
			settings.put(Environment.CURRENT_SESSION_CONTEXT_CLASS, "thread");
			settings.put(Environment.HBM2DDL_AUTO, "update");
			config.setProperties(settings);
			
			//Mappare le entità
			config.addAnnotatedClass(Acquirente.class);
			config.addAnnotatedClass(Residenza.class);
			config.addAnnotatedClass(Ordine.class);

			//Creare il registro dei servizi utilizzanfo le proprietà di configurazione, è un contenitore dei servizi interni di hibernate
			ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
			
			//Creare la sessionFactory passandogli il registro dei servizi
			sessionFactory = config.buildSessionFactory(serviceRegistry);
		}
		return sessionFactory;
	}
}
