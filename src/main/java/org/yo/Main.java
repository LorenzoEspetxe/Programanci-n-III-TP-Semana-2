package org.yo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        // Carga la configuración de Hibernate desde el archivo hibernate.cfg.xml
        SessionFactory sessionFactory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = null;
        try {
            // Abre una sesión
            session = sessionFactory.openSession();

            // Si llegas hasta aquí sin errores, significa que la conexión
            // y el mapeo funcionaron. Hibernate habrá creado las tablas
            // en la base de datos "clinica"
            System.out.println("¡Conexión exitosa! Las tablas han sido creadas.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (session != null) {
                session.close();
            }
            sessionFactory.close();
        }
    }
}