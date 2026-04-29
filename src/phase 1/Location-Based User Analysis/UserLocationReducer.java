import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;
import java.io.IOException;

public class UserLocationReducer extends Reducer<Text, Text, Text, Text> {
    
    private Text userCount = new Text();
    
    public void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        int count = 0;
        
        for (Text val : values) {
            count++;  // Count the number of users for each city
        }
        
        userCount.set(String.valueOf(count));  // Set the user count
        context.write(key, userCount);  // Output: City -> UserCount
    }
}

