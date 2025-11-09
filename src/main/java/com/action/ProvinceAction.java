package com.action;

import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts2.ServletActionContext;
import org.hibernate.Session;

import com.google.gson.Gson;
import com.model.Province;
import com.opensymphony.xwork2.ActionSupport;
import com.Util.HibernateUtil;

public class ProvinceAction extends ActionSupport {
    private int countryId;

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public String execute() throws IOException {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Province> provinces = session.createQuery("from Province where countryId=:cid", Province.class)
                .setParameter("cid", countryId).list();
        session.close();

        HttpServletResponse response = ServletActionContext.getResponse();
        response.setContentType("application/json");
        response.getWriter().write(new Gson().toJson(provinces));
        return null;
    }
}
