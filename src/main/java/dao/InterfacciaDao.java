package dao;

import java.util.List;

public interface InterfacciaDao <T, ID>{

	
	public List<T> findAll();

	
	public T findOne(ID id);

	 
	public void insertMany(List<T> tipo);


	public void delete(ID id);

}