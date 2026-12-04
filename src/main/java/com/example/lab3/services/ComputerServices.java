package com.example.lab3.services;

import com.example.lab3.computer.Computer;
import com.example.lab3.repository.ComputerRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ComputerServices
{
  @Inject
  private ComputerRepository computerRepository;

  public List<Computer> findAll()
  {
    return computerRepository.findAll();
  }

  public void add(Computer computer)
  {
    computerRepository.save(computer);
  }

  public List<Computer> findByModel(String model)
  {
    return computerRepository.findByComputerModel(model);
  }

  public void delete(Integer id)
  {
    computerRepository.deleteById(id);
  }

  public void update(List<Computer> computers)
  {
    for (Computer computer : computers)
    {
      computerRepository.save(computer);
    }
  }
}
