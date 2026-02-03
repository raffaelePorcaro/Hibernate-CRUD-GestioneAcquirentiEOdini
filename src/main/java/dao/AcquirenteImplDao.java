package dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.query.Query;

import configuration.HibernateUtil;
import entity.Acquirente;
import entity.Ordine;


public class AcquirenteImplDao implements InterfacciaDao<Acquirente,String>{

	@Override
	public List<Acquirente> findAll() {

		List<Acquirente> listaAcquirenti = new ArrayList<Acquirente>();
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			listaAcquirenti = session.createQuery("from Acquirente", Acquirente.class).list();
			session.close();

		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
		} catch (Exception e) {
			System.out.println("Eccezione generivca");
			e.printStackTrace();
		}
		return listaAcquirenti;
	}

	
	@Override
	public Acquirente findOne(String codiceFiscale) {
		Acquirente acquirente = null;
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			Query<Acquirente> query = session.createQuery("from Acquirente where codiceFiscale = :cf", Acquirente.class);
			query.setParameter("cf", codiceFiscale); 
			acquirente = query.getSingleResult(); 
			session.close();

		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
		} catch (Exception e) {
			System.out.println("Eccezione generica");
			e.printStackTrace();
		}

		return acquirente;
	}

	@Override
	public void insertMany(List<Acquirente> listaAcquirenti) {
		
		Transaction transaction = null;
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			
			for (Acquirente acquirente : listaAcquirenti) {	
				session.merge(acquirente);
			}
			transaction.commit();
			session.close();
		} catch (ConstraintViolationException e) {
			System.out.println("Eccezione per chiave primaria duplicata");
			e.printStackTrace();
			transaction.rollback();
		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
			transaction.rollback();
		} catch (Exception e) {
			System.out.println("Eccezione generivca");
			e.printStackTrace();
			transaction.rollback();
		}		
	}

	
	@Override
	public void delete(String codiceFiscale) {
		 Transaction transaction = null;
		    try {
		    		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
				Session session = sessionFactory.openSession();

		        transaction = session.beginTransaction();
		        Acquirente acquirente = session.get(Acquirente.class, codiceFiscale);

		        if (acquirente != null) {
		            Query<Ordine> query = session.createQuery("from Ordine where acquirente = :acq", Ordine.class);
		            query.setParameter("acq", acquirente);
		            List<Ordine> listaOrdini = query.getResultList();
		           
		            for (Ordine ordine : listaOrdini) {
		            		ordine.setAcquirente(null);
		                session.merge(ordine); 
		            }
		            session.remove(acquirente);
		        }
		        transaction.commit();
			} catch (ConstraintViolationException e) {
				System.out.println("Eccezione per chiave primaria duplicata");
				e.printStackTrace();
				transaction.rollback();
			} catch (HibernateException hibernateException) {
				System.out.println("Eccezione specifica di Hibernate durante la query");
				hibernateException.printStackTrace();
				transaction.rollback();
			} catch (Exception e) {
				System.out.println("Eccezione generica");
				e.printStackTrace();
				transaction.rollback();
			}
		}
	
	
	
	public void AggiornaTelefono(String codiceFiscale , int telefono) {
	
		  Transaction transaction = null;
		    try {
		        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
		        Session session = sessionFactory.openSession();
		        transaction = session.beginTransaction();
		        Query<Acquirente> query = session.createQuery("update Acquirente set telefono = :telefono where codiceFiscale = :cf", Acquirente.class);
		        	query.setParameter("telefono", telefono);
		        	query.setParameter("cf", codiceFiscale);
		        	query.executeUpdate();
		        
		        transaction.commit();
		        session.close();
		} catch (ConstraintViolationException e) {
			System.out.println("Eccezione per chiave primaria duplicata");
			e.printStackTrace();
			transaction.rollback();
		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
			transaction.rollback();
		} catch (Exception e) {
			System.out.println("Eccezione generivca");
			e.printStackTrace();
			transaction.rollback();
		}
	}
}
	


	
	
	


