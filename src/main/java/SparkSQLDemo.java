;
import org.apache.spark.sql.AnalysisException;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.SparkSession;
import static org.apache.spark.sql.functions.col;

public class SparkSQLDemo {

    public static void main(String[] args) throws AnalysisException {
        //initiate spark session
        SparkSession sparkSession = SparkSession.builder()
                .appName("SparkSQLApp")
                .master("local[*]")
                .getOrCreate();

        //Dataset creation
        Dataset<Row> df1 = sparkSession.read()
                .option("inferSchema", true)
                .option("header", "true")
                .csv("rentals.csv");

        Dataset<Row>  df_na = df1.na().drop();
        df_na.createTempView("rentals");
        df_na.printSchema();
        //view rentals table
        df_na.show();

        //get all the rentals duration grouped by gender
        sparkSession.sql("select gender,  sum(duration_minutes) as totalDuration from rentals group by gender").show();


    }
}
