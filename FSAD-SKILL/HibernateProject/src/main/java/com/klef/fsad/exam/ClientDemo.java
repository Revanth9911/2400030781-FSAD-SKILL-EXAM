package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.time.LocalDate;
import java.util.List;

/**
 * ClientDemo Class
 * Demonstrates Hibernate CRUD operations on the Course entity.
 *
 * Operations:
 *   I.  Insert a new Course record into the database.
 *   II. View (retrieve) a Course record by ID.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 */
public class ClientDemo {

    // ─── Hibernate SessionFactory (shared across operations) ──────────────────
    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
            System.out.println("✔  SessionFactory initialised successfully.");
        } catch (Exception e) {
            System.err.println("✘  SessionFactory initialisation failed: " + e.getMessage());
            throw new ExceptionInInitializerError(e);
        }
    }

    // =========================================================================
    //  OPERATION I – Insert a new Course record
    // =========================================================================
    public static int insertCourse(Course course) {
        Session     session     = null;
        Transaction transaction = null;
        int generatedId         = -1;

        try {
            session     = sessionFactory.openSession();
            transaction = session.beginTransaction();

            generatedId = (int) session.save(course);   // persist & get auto-generated ID
            transaction.commit();

            System.out.println("\n✔  Course inserted successfully!");
            System.out.println("   Auto-Generated Course ID : " + generatedId);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("✘  Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
        return generatedId;
    }

    // =========================================================================
    //  OPERATION II – View a Course record by ID
    // =========================================================================
    public static Course viewCourseById(int courseId) {
        Session session = null;
        Course  course  = null;

        try {
            session = sessionFactory.openSession();
            course  = session.get(Course.class, courseId);   // fetch by primary key

            if (course != null) {
                System.out.println("\n✔  Course found!" + course);
            } else {
                System.out.println("\n⚠  No course found with ID: " + courseId);
            }

        } catch (Exception e) {
            System.err.println("✘  View failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
        return course;
    }

    // =========================================================================
    //  OPERATION III – View ALL Course records from database
    // =========================================================================
    public static void viewAllCourses() {
        Session session = null;

        try {
            session = sessionFactory.openSession();
            Query<Course> query = session.createQuery("FROM Course", Course.class);
            List<Course> courses = query.list();

            if (courses == null || courses.isEmpty()) {
                System.out.println("\n⚠  No courses found in the database.");
            } else {
                System.out.println("\n✔  Total Courses Found: " + courses.size());
                for (Course c : courses) {
                    System.out.println(c);
                }
            }

        } catch (Exception e) {
            System.err.println("✘  View All failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (session != null) session.close();
        }
    }

    // =========================================================================
    //  MAIN – Entry point
    // =========================================================================
    public static void main(String[] args) {

        System.out.println("═══════════════════════════════════════════════");
        System.out.println("   KLEF FSAD EXAM – Hibernate Course Manager   ");
        System.out.println("   Database : fsadexam                         ");
        System.out.println("═══════════════════════════════════════════════");

        // ── I. Insert a new Course ──────────────────────────────────────────
        System.out.println("\n[ OPERATION I ] Inserting a new Course record...");

        Course newCourse = new Course(
                "Full Stack Application Development",          // name
                "Covers Java, Spring Boot, React & MySQL",     // description
                LocalDate.of(2025, 6, 15),                     // date
                "Active",                                      // status
                16,                                            // durationWeeks
                "Dr. A. Kumar",                                // instructorName
                60,                                            // maxStudents
                15000.00                                       // fee
        );

        int savedId = insertCourse(newCourse);

        // ── Insert a second course ──────────────────────────────────────────
        Course secondCourse = new Course(
                "Cloud Computing Fundamentals",
                "AWS, Azure and GCP essentials for developers",
                LocalDate.of(2025, 7, 1),
                "Upcoming",
                12,
                "Prof. B. Sharma",
                45,
                12000.00
        );
        insertCourse(secondCourse);

        // ── II. View Course by ID ──────────────────────────────────────────
        System.out.println("\n[ OPERATION II ] Retrieving Course by ID...");

        if (savedId != -1) {
            viewCourseById(savedId);       // view the first inserted course
        }

        // Attempt to retrieve an ID that may not exist
        System.out.println("\n[ OPERATION II ] Attempting to retrieve Course with ID = 999...");
        viewCourseById(999);

        // ── III. View ALL Courses from Database ────────────────────────────
        System.out.println("\n[ OPERATION III ] Fetching ALL courses from database...");
        viewAllCourses();

        // ── Cleanup ────────────────────────────────────────────────────────
        if (sessionFactory != null) sessionFactory.close();
        System.out.println("\n═══════════════════════════════════════════════");
        System.out.println("   All operations completed. Session closed.   ");
        System.out.println("═══════════════════════════════════════════════");
    }
}
