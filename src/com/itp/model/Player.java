
package com.itp.model;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class Player// implements InitializingBean,DisposableBean
{
	private int jno;
	private String pname;
	private int mp;
	
	public Player() {
		System.out.println("No Args Constructor of Player called");
	}
	public Player(int jno, String pname, int mp) {
		this.jno = jno;
		this.pname = pname;
		this.mp = mp;
	}
	public int getJno() {
		return jno;
	}
	public void setJno(int jno) {
		this.jno = jno;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getMp() {
		return mp;
	}
	public void setMp(int mp) {
		this.mp = mp;
	}
	
	@Override
	public String toString() {
		return "Player [jno=" + jno + ", pname=" + pname + ", mp=" + mp + "]";
	}
//	@Override
//	public void destroy() throws Exception {
//		System.out.println("Before Object Destruction");
//		
//	}
//	@Override
//	public void afterPropertiesSet() throws Exception {
//		System.out.println("Immediately After constructor call");
//		
//	}
	
	@PostConstruct
	public void opener()
	{
		System.out.println("Immediately After constructor call");
	}
	
	@PreDestroy
	public void tailender()
	{
		System.out.println("Before Object Destruction");
	}
	
	public void test()
	{
		System.out.println("India wins Asia cup 2025");
	}
	
	
}
