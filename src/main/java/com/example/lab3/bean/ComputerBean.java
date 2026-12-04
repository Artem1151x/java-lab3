package com.example.lab3.bean;

import com.example.lab3.computer.Computer;
import com.example.lab3.services.ComputerServices;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.*;

import java.io.Serializable;
import java.util.List;

@Named("computerBean")
@ViewScoped
public class ComputerBean implements Serializable
{
  private List<Computer> computers;
  
  private Computer computer = new Computer();
  
  private String searchQuery;
  
  @Inject
  private ComputerServices computerServices;
  
  @PostConstruct
  public void init()
  {
    this.computers = computerServices.findAll();
  }
  
  public void delete(Computer computer)
  {
    computerServices.delete(computer.getId());
    this.computers.remove(computer);
    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Computer deleted"));
  }
  
  public void add()
  {
    computerServices.add(computer);
    this.computers = computerServices.findAll();
    this.computer = new Computer();
    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Computer added"));
  }
  
  public void update()
  {
    computerServices.update(computers);
    FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Update successful"));
  }
  
  public void search()
  {
    if (searchQuery == null || searchQuery.trim().isEmpty())
    {
      this.computers = computerServices.findAll();
    }
    else
    {
      this.computers = computerServices.findByModel(searchQuery);
    }
  }
  
  public List<Computer> getComputers()
  {
    return computers;
  }
  
  public void setComputers(List<Computer> computers)
  {
    this.computers = computers;
  }
  
  public Computer getComputer()
  {
    return computer;
  }
  
  public void setComputer(Computer computer)
  {
    this.computer = computer;
  }
  
  public String getSearchQuery()
  {
    return searchQuery;
  }
  
  public void setSearchQuery(String searchQuery)
  {
    this.searchQuery = searchQuery;
  }
}
