package ObserverInterface;

import java.util.List;

public interface Observer {
    public void handleEvent(List<String> vacancies);  // method of notification of new changes
}
