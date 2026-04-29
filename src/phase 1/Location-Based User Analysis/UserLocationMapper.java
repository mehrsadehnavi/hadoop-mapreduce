import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import java.io.IOException;

public class UserLocationMapper extends Mapper<Object, Text, Text, Text> {
    
    private Text city = new Text();
    private Text userId = new Text();
    
    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
        String line = value.toString();
        String[] fields = line.split(",");
        
        if (fields.length >= 8) {
            String cityName = fields[4];  // Extract only the city (field 4)
            String userID = fields[0];  // User ID (field 0)
            
            city.set(cityName);
            userId.set(userID);
            
            context.write(city, userId);  // Output: City -> UserID
        }
    }
}

