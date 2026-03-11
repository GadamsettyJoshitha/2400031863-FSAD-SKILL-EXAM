package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory factory = new Configuration()
                .configure()
                .buildSessionFactory();

        Session session = factory.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Project");
        System.out.println("2. View Project by ID");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            Project p = new Project();

            System.out.println("Enter Name:");
            p.setName(sc.next());

            System.out.println("Enter Description:");
            p.setDescription(sc.next());

            System.out.println("Enter Status:");
            p.setStatus(sc.next());

            p.setDate(new Date());

            session.beginTransaction();
            session.save(p);
            session.getTransaction().commit();

            System.out.println("Project Inserted Successfully");
        }

        else if(choice == 2)
        {
            System.out.println("Enter Project ID:");
            int id = sc.nextInt();

            Project p = session.get(Project.class,id);

            if(p != null)
            {
                System.out.println("Name: "+p.getName());
                System.out.println("Description: "+p.getDescription());
                System.out.println("Status: "+p.getStatus());
                System.out.println("Date: "+p.getDate());
            }
            else
            {
                System.out.println("Project Not Found");
            }
        }

        session.close();
        factory.close();
    }
}