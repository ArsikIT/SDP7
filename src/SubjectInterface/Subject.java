package SubjectInterface;

import ObserverInterface.Observer;

public interface Subject {  // interface of the observed object (Subject)
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObserver();
}
