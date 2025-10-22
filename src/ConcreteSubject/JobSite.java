package ConcreteSubject;

import ObserverInterface.Observer;
import SubjectInterface.Subject;

import java.util.ArrayList;
import java.util.List;

public class JobSite implements Subject {  //  stores a list of vacancies and subscribers, notifies them of changes

    private List<String> vacancies = new ArrayList<>();  // list of current vacancies
    private List<Observer> observers = new ArrayList<>();  // list of observers (subscribers)

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);

    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);

    }

    @Override
    public void notifyObserver() {
        for (Observer observer : observers) {
            observer.handleEvent(vacancies);
        }

    }

    // add a new job and notify subscribers
    public void addVacancy(String vacancy) {
        vacancies.add(vacancy);
        System.out.println("-------------------------------------------");
        System.out.println("New vacancy added: " + vacancy);
        notifyObserver();
    }
    // remove a job and notify subscribers
    public void removeVacancy(String vacancy) {
        vacancies.remove(vacancy);
        System.out.println("-------------------------------------------");
        System.out.println("Vacancy removed: " + vacancy);
        notifyObserver();
    }
}
