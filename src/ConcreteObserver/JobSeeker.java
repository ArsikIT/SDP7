package ConcreteObserver;

import ObserverInterface.Observer;

import java.util.List;

public class JobSeeker implements Observer {  //  responds to job list updates by receiving them from JobSite

    private String name;  // Observer's name

    public JobSeeker(String name) {
        this.name = name;  // setting the name when creating
    }


    @Override
    public void handleEvent(List<String> vacancies) {  // when changing the list of vacancies, we display the latest information
        System.out.println("Notification for " + name + ":");
        System.out.println("Current available Java vacancies:");
        for (String vacancy : vacancies) {
            System.out.println(" - " + vacancy);
        }
        System.out.println();

    }

}
