package newnewclass;

public class Customer {
    int id;
    int arrivalTime;
    int serviceTime;
    int startServiceTime;
    int endServiceTime;
    int waitTime;

    public Customer(int id, int arrivalTime, int serviceTime) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.serviceTime = serviceTime;
        this.startServiceTime = -1;
        this.endServiceTime = -1;
        this.waitTime = 0;
    }
}
