package com.example.lab3.repository;

import com.example.lab3.computer.Computer;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ComputerRepository
{
  @PersistenceContext(unitName = "default")
  private EntityManager em;

  public List<Computer> findAll()
  {
    return em.createQuery("SELECT c FROM Computer c ORDER BY c.id ASC", Computer.class)
             .getResultList();
  }

  public Computer save(Computer computer)
  {
    if (computer.getId() == null)
    {
      em.persist(computer);
      return computer;
    }
    return em.merge(computer);
  }

  public List<Computer> findByComputerModel(String computerModel)
  {
    return em.createQuery(
        "SELECT c FROM Computer c WHERE LOWER(c.computerModel) LIKE LOWER(:model) ORDER BY c.id ASC",
        Computer.class)
        .setParameter("model", "%" + computerModel.trim() + "%")
        .getResultList();
  }

  public void deleteById(Integer id)
  {
    Computer computer = em.find(Computer.class, id);
    if (computer != null)
    {
      em.remove(computer);
    }
  }
}
