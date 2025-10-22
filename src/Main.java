import ConcreteObserver.JobSeeker;
import ConcreteSubject.JobSite;

public class Main {
    public static void main(String[] args) {
        JobSite jobSite = new JobSite();

        JobSeeker arslan = new JobSeeker("Arslan");
        JobSeeker daryn = new JobSeeker("Daryn");

        jobSite.addObserver(arslan);
        jobSite.addObserver(daryn);

        jobSite.addVacancy("Junior Java Developer");
        jobSite.addVacancy("Middle Java Developer");
        jobSite.addVacancy("Senior Java Developer");

        jobSite.removeVacancy("Senior Java Developer");


    }
}