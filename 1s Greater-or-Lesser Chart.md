SELECT count(newrelic.timeslice.value)  AS 'Transactions'
FROM Metric 
WHERE metricTimesliceName LIKE 'Custom/TransactionDuration/%' AND appName LIKE '%POC%'
FACET cases(
    WHERE metricTimesliceName IN (
        'Custom/TransactionDuration/<=100ms', 
        'Custom/TransactionDuration/100-200ms', 
        'Custom/TransactionDuration/200-300ms', 
        'Custom/TransactionDuration/300-400ms', 
        'Custom/TransactionDuration/400-500ms', 
        'Custom/TransactionDuration/500ms-1s'
    ) AS '<= 1s',
    WHERE metricTimesliceName NOT IN (
        'Custom/TransactionDuration/<=100ms', 
        'Custom/TransactionDuration/100-200ms', 
        'Custom/TransactionDuration/200-300ms', 
        'Custom/TransactionDuration/300-400ms', 
        'Custom/TransactionDuration/400-500ms', 
        'Custom/TransactionDuration/500ms-1s'
    ) AS '> 1s'
)