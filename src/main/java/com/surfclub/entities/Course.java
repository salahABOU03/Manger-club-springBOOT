    package com.surfclub.entities;

    import java.time.LocalDateTime;

    import javax.persistence.Entity;
    import javax.persistence.EnumType;
    import javax.persistence.Enumerated;
    import javax.persistence.GeneratedValue;
    import javax.persistence.GenerationType;
    import javax.persistence.Id;
    import javax.persistence.ManyToOne;

    @Entity
    public class Course {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDateTime date;

        @ManyToOne
        private User moniteur;

        @ManyToOne
        private User client;

        @Enumerated(EnumType.STRING)
        private Status status;

        @Enumerated(EnumType.STRING)
        private Activity activity;

        public enum Status {
           ACCEPTE , EN_ATTENTE, CONFIRME, ANNULE , REFUSE
        }

        public enum Activity {
            SURF, WINDSURF, KITESURF, WINGFOIL
        }

        // Getters & Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public LocalDateTime getDate() {
            return date;
        }

        public void setDate(LocalDateTime date) {
            this.date = date;
        }

        public User getMoniteur() {
            return moniteur;
        }

        public void setMoniteur(User moniteur) {
            this.moniteur = moniteur;
        }

        public User getClient() {
            return client;
        }

        public void setClient(User client) {
            this.client = client;
        }

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }

        public Activity getActivity() {
            return activity;
        }

        public void setActivity(Activity activity) {
            this.activity = activity;
        }
    }
