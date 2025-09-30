package org.cibertec.controlador;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

import org.cibertec.model.Producto;
import org.cibertec.model.Proveedor;

public class ProveedorJpaController implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private EntityManager em;
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("LPII_Sesion04_MV_GIT");

	public ProveedorJpaController(EntityManagerFactory emf) {
		super();
		this.emf = emf;
	}

	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	public ProveedorJpaController() {

	}

	public List<Proveedor> findAllProveedor() {
		em = getEntityManager();
		em.getTransaction().begin();
		TypedQuery<Proveedor> p = em.createQuery("select p from Proveedor p", Proveedor.class);
		List<Proveedor> res = p.getResultList();
		em.getTransaction().commit();
		em.close();
		return res;
	}

	public void registrar(Proveedor data) throws Exception {
		em = getEntityManager();
		em.getTransaction().begin();
		em.persist(data);
		em.getTransaction().commit();
		em.close();
	}

	public Proveedor buscarById(int codigo) {
		em = getEntityManager();
		em.getTransaction().begin();
		Proveedor prod = em.find(Proveedor.class, codigo);
		em.getTransaction().commit();
		em.close();
		return prod;
	}
}
