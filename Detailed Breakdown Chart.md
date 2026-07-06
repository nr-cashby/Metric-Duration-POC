SELECT count(newrelic.timeslice.value) AS 'Transactions'
FROM Metric 
WHERE metricTimesliceName LIKE 'Custom/TransactionDuration/%'
AND appName LIKE '%POC%'
FACET CASES (
    WHERE metricTimesliceName = 'Custom/TransactionDuration/<=100ms' AS '<=100ms',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/100-200ms' AS '100-200ms',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/200-300ms' AS '200-300ms',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/300-400ms' AS '300-400ms',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/400-500ms' AS '400-500ms',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/500ms-1s' AS '500ms-1s',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/1s-2s' AS '1s-2s',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/2s-3s' AS '2s-3s',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/3s-4s' AS '3s-4s',
    WHERE metricTimesliceName = 'Custom/TransactionDuration/>4s' AS '>4s'
)