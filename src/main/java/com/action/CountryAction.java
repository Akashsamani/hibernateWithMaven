package com.action;

import java.util.List;
import org.hibernate.Session;
import com.model.Country;
import com.opensymphony.xwork2.ActionSupport;
import com.Util.HibernateUtil;

public class CountryAction extends ActionSupport {
    private List<Country> countries;

    public String execute() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        countries = session.createQuery("from Country", Country.class).list();
        System.out.println("Countries loaded: " + countries.size());
        for (Country c : countries) {
            System.out.println(c.getId() + " - " + c.getName());
        }
        session.close();
        return SUCCESS;
    }


    public List<Country> getCountries() {
        return countries;
    }
}
