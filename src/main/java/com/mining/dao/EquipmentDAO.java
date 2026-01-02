package com.mining.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.Equipment;
import com.mining.util.HibernateUtil;

public class EquipmentDAO {

    public void save(Equipment equipment) {
        Session session = HibernateUtil.getSession().getSession();
        Transaction tx = session.beginTransaction();

        session.save(equipment);

        tx.commit();
        session.close();
    }

    public Equipment getById(int equipmentId) {
        Session session = HibernateUtil.getSession().getSession();
        Equipment eq = session.get(Equipment.class, equipmentId);
        session.close();
        return eq;
    }

    public void update(Equipment equipment) {
        Session session = HibernateUtil.getSession().getSession();
        Transaction tx = session.beginTransaction();

        session.update(equipment);

        tx.commit();
        session.close();
    }
}