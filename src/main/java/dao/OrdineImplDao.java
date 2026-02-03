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
import entity.Ordine;



public class OrdineImplDao implements InterfacciaDao<Ordine,Integer>{

	@Override
	public List<Ordine> findAll() {
		
		List<Ordine> listaOrdini = new ArrayList<Ordine>();
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			listaOrdini= session.createQuery("from Ordine", Ordine.class).list();
			session.close();

		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
		} catch (Exception e) {
			System.out.println("Eccezione generivca");
			e.printStackTrace();
		}
		return listaOrdini;
	}

	@Override
	public Ordine findOne(Integer id) {
		
		Ordine ordine = null;
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			Query<Ordine> query = session.createQuery("from Ordine where id = :id", Ordine.class);
			query.setParameter("id", id); 
			ordine = query.getSingleResult(); 
			session.close();

		} catch (HibernateException hibernateException) {
			System.out.println("Eccezione specifica di Hibernate durante la query");
			hibernateException.printStackTrace();
		} catch (Exception e) {
			System.out.println("Eccezione generica");
			e.printStackTrace();
		}
		return ordine;
	}

	
	@Override
	public void insertMany(List<Ordine> listOrdini) {
		Transaction transaction = null;
		try {
			SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
			Session session = sessionFactory.openSession();
			transaction = session.beginTransaction();

			
			for (Ordine ordine : listOrdini) {	
				session.merge(ordine);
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
	public void delete(Integer id) {
		 Transaction transaction = null;
		    try {
		    		SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
				Session session = sessionFactory.openSession();

		        transaction = session.beginTransaction();

		        Ordine ordine = session.get(Ordine.class, id);

		        if (ordine != null) {
		            ordine.setAcquirente(null);
		            session.merge(ordine);
		            session.remove(ordine);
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
	}


	
