package java20.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java20.entity.*;
import org.hibernate.HibernateException;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import java.util.Properties;

public class HibernateConfig {

    private static EntityManagerFactory entityManagerFactory;

    public static EntityManagerFactory getEntityManagerFactory() {
        if (entityManagerFactory == null) {
            try {
                Properties properties = new Properties();
                properties.put(Environment.JAKARTA_JDBC_DRIVER,"org.postgresql.Driver");
                properties.put(Environment.JAKARTA_JDBC_URL,"jdbc:postgresql://localhost:5432/postgres");
                properties.put(Environment.JAKARTA_JDBC_USER,"postgres");
                properties.put(Environment.JAKARTA_JDBC_PASSWORD,"1234");
                properties.put(Environment.HBM2DDL_AUTO,"update");
                properties.put(Environment.DIALECT,"org.hibernate.dialect.PostgreSQLDialect");
                properties.put(Environment.SHOW_SQL,"true");

                Configuration configuration = new Configuration();
                configuration.addProperties(properties);
                configuration.addAnnotatedClass(Agency.class);
                configuration.addAnnotatedClass(Address.class);
                configuration.addAnnotatedClass(House.class);
                configuration.addAnnotatedClass(Customer.class);
                configuration.addAnnotatedClass(Owner.class);
                configuration.addAnnotatedClass(RentInfo.class);


                entityManagerFactory =
                        configuration.buildSessionFactory()
                                .unwrap(EntityManagerFactory.class);

            } catch (HibernateException e) {
                throw new RuntimeException(e);
            }
        }
        return entityManagerFactory;
    }  }

