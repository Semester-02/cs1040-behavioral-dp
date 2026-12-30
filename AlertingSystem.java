// Interface allowing behaviour-specific state objects
interface AlertState {
    public void alert(AlertStateContext asc);
}

// Context whose alert() behaviour changes with its current AlertState
class AlertStateContext {
    private AlertState currentState;
    private String contextData;

    public AlertStateContext(String contextData) {
        currentState = null;
        this.contextData = contextData;
    }

    public void setState(AlertState state) {
        currentState = state;
    }

    public String getContextData() {
        return contextData;
    }

    public void alert() {
        if (currentState != null) {
            currentState.alert(this);
        } else {
            System.out.println(contextData + "requires configuring an alert mechanism");
        }
    }
}

// Concrete behaviour-specific state objects
class Vibration implements AlertState {
    public void alert(AlertStateContext asc) {
        System.out.println(asc.getContextData() + "Vibrating alert");
    }
}

class Audible implements AlertState {
    public void alert(AlertStateContext asc) {
        System.out.println(asc.getContextData() + "Audible alert");
    }
}

class Visual implements AlertState {
    public void alert(AlertStateContext asc) {
        System.out.println(asc.getContextData() + "Visual alert");
    }
}

// Sample application class
public class AlertingSystem {
    public static void main(String[] args) {
        AlertStateContext stateContext = new AlertStateContext("iPhone7: ");
        stateContext.alert();
        stateContext.setState(new Vibration());
        stateContext.alert();
        stateContext.alert();
        stateContext.setState(new Audible());
        stateContext.alert();
        stateContext.setState(new Visual());
        stateContext.alert();
        stateContext.alert();
    }
}
