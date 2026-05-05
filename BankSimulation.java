

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class BankSimulation {

    public static void main(String[] args) {

        int totalCustomers = 10;
        int simulationTime = 60;

        Customer[] customers = new Customer[totalCustomers];
        Queue queue = new Queue();
        Random rand = new Random();

        // Generate customers
        for (int i = 0; i < totalCustomers; i++) {
            int arrivalTime = rand.nextInt(50);      // arrives between minute 0-49
            int serviceTime = rand.nextInt(6) + 1;   // service takes 1-6 minutes

            customers[i] = new Customer(i + 1, arrivalTime, serviceTime);
        }

        Customer currentCustomer = null;
        int tellerAvailableTime = 0;

        int totalWaitTime = 0;

        StringBuilder queueTimeline = new StringBuilder();
        StringBuilder customerResults = new StringBuilder();

        // Simulation loop
        for (int time = 0; time <= simulationTime; time++) {

            // Add arriving customers to queue
            for (int i = 0; i < totalCustomers; i++) {
                if (customers[i].arrivalTime == time) {
                    queue.enqueue(customers[i].id);
                    System.out.println("Time " + time + ": Customer "
                            + customers[i].id + " arrived.");
                }
            }

            // If teller is free, serve next customer
            if (currentCustomer == null && !queue.isEmpty()) {
                int nextCustomerId = queue.dequeue();
                currentCustomer = customers[nextCustomerId - 1];

                currentCustomer.startServiceTime = time;
                currentCustomer.waitTime =
                        currentCustomer.startServiceTime - currentCustomer.arrivalTime;

                currentCustomer.endServiceTime =
                        time + currentCustomer.serviceTime;

                tellerAvailableTime = currentCustomer.endServiceTime;

                totalWaitTime += currentCustomer.waitTime;

                System.out.println("Time " + time + ": Customer "
                        + currentCustomer.id + " started service.");
            }

            // Finish service
            if (currentCustomer != null && time == tellerAvailableTime) {
                System.out.println("Time " + time + ": Customer "
                        + currentCustomer.id + " finished service.");

                currentCustomer = null;
            }

            // Track queue length over time
            queueTimeline.append("{\"time\":")
                    .append(time)
                    .append(",\"length\":")
                    .append(queue.getSize())
                    .append("}");

            if (time < simulationTime) {
                queueTimeline.append(",");
            }
        }

        double averageWaitTime = (double) totalWaitTime / totalCustomers;

        // Build customer JSON results
        for (int i = 0; i < totalCustomers; i++) {
            customerResults.append("{\"id\":")
                    .append(customers[i].id)
                    .append(",\"arrivalTime\":")
                    .append(customers[i].arrivalTime)
                    .append(",\"serviceTime\":")
                    .append(customers[i].serviceTime)
                    .append(",\"waitTime\":")
                    .append(customers[i].waitTime)
                    .append("}");

            if (i < totalCustomers - 1) {
                customerResults.append(",");
            }
        }

        // Write results.json for index.html
        try {
            FileWriter writer = new FileWriter("results.json");

            writer.write("{");
            writer.write("\"averageWaitTime\":" + averageWaitTime + ",");
            writer.write("\"customers\":[" + customerResults + "],");
            writer.write("\"queueLengthTimeline\":[" + queueTimeline + "]");
            writer.write("}");

            writer.close();

            System.out.println("results.json created successfully.");

        } catch (IOException e) {
            System.out.println("Error writing results.json.");
            e.printStackTrace();
        }
    }
}