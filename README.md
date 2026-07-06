# New Relic Metrics POC
Note: This was run using **Java 11**.

## Steps
1. Fill your `license_key` and `app_name` in `newrelic/newrelic.yml`.
2. Run the command `java -javaagent:./newrelic/newrelic.jar -jar target/newrelic-metrics-poc-1.0.0.jar`.
3. Hit the endpoint with the spam.sh script, or manually use curl like in the following example: `curl -s -X POST "http://localhost:8080/simulate?duration=60"`.
4. Take the queries from `1s Greater-or-Lesser Chart.md` and `Detailed Breakdown Chart.md` for your dashboard charts, but change the `appName LIKE` part to suit the `app_name` you have chosen in Step 1.