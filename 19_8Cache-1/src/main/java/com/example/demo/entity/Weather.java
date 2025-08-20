package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Weathers")
public class Weather {
	@Id
private int id;
private String name;
private int tem;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getTem() {
	return tem;
}
public void setTem(int tem) {
	this.tem = tem;
}

}
