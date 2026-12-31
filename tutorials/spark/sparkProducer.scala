/**
 * Write to a Kafka-enabled Event Hub
 */

//Import login module
import org.apache.kafka.common.security.plain.PlainLoginModule

//Update values as needed
val TOPIC = "spark-test"
val BOOTSTRAP_SERVERS = "<NAMESPACE-HOST>:9093"
val EH_SASL = "org.apache.kafka.common.security.plain.PlainLoginModule required username=\"$ConnectionString\" password=\"<NAMESPACE-CONNECTION-STRING>\";"

//Define dataframe
df = /**Dataframe**/

//Write df to EventHubs using Spark's Kafka connector
df.writeStream
    .format("kafka")
    .option("topic", TOPIC)
    .option("kafka.bootstrap.servers", BOOTSTRAP_SERVERS)
    .option("kafka.sasl.mechanism", "PLAIN")
    .option("kafka.security.protocol", "SASL_SSL")
    .option("kafka.sasl.jaas.config", EH_SASL)
    .option("checkpointLocation", "./checkpoint")
    .start()
