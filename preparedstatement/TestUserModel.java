package com.rays.jdbc.preparedstatement;

import java.sql.SQLXML;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;

public class TestUserModel {
	public static void main(String[] args) throws Exception {
		//testAdd();
		 testUpdate();
		// testDelete();
		// TestFindByPK();
		// testFindByLogin();
		// testSearch();
	}

	public static void testAdd() throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
        
		bean.setFirstName("harshit");
		bean.setLastName("khort");
		bean.setLoginName("harshitlogin@gmail.com");
		bean.setPassword("harshit1234");
		bean.setDob(sdf.parse("2024-3-12"));
		model.add(bean);

	} 

	public static void testUpdate() throws ParseException {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean.setId(12);
		bean.setFirstName("sita");
		bean.setLastName("soni");
		bean.setLoginName("sita@gmail.com");
		bean.setPassword("sita1234");
		bean.setDob(sdf.parse("2006-24-5"));
		model.update(bean);

	}

	public static void testDelete() {
		UserModel model = new UserModel();
		model.delete(19);

	}

	public static void TestFindByPK() throws Exception {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByPk(12);
		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getLoginName());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());
		} else {
			System.out.println("user not found ");
		}
	}

	public static void testFindByLogin() throws Exception {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();

		bean = model.findByLogin("harshita@gimail.com");
		System.out.println(bean.getId());
		System.out.println(bean.getFirstName());
		System.out.println(bean.getLastName());
		System.out.println(bean.getPassword());
		System.out.println(bean.getLoginName());
		System.out.println(bean.getDob());
	}

	public static void testSearch() {
		UserModel model = new UserModel();
		UserBean bean = new UserBean();
		List list = model.search(bean, 1, 2);
		Iterator it = list.iterator();
		while (it.hasNext()) {
			bean = (UserBean) it.next();
			System.out.println(bean.getId());
			System.out.println(bean.getFirstName());
			System.out.println(bean.getLastName());
			System.out.println(bean.getPassword());
			System.out.println(bean.getLoginName());
			System.out.println(bean.getDob());
			System.out.println("-----------------");
		}
	}
}
