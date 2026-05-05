## Sample Data Used 

{
  "averageWaitTime": 2.15,
  "customers": [
    { "id": 1, "waitTime": 2.5 },
    { "id": 2, "waitTime": 1.2 },
    { "id": 3, "waitTime": 4.1 }
  ],
  "queueLengthTimeline": [
    { "time": 0, "length": 0 },
    { "time": 1, "length": 2 },
    { "time": 2, "length": 3 },
    { "time": 3, "length": 1 }
  ]
}


## Why a JSON and an HTML
- The Java program performs the discrete-event simulation and collects performance metrics.
- The results are exported as a JSON file.
- A lightweight HTML/JavaScript interface reads this file and visualizes the metrics, separating simulation logic from presentation.

- Queue.java  →  writes results.json  →  index.html reads it via fetch()