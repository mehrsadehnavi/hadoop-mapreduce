import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;
import java.util.Arrays;

public class MutualFriendsMapper extends Mapper<LongWritable, Text, Text, Text> {

    private Text pairKey = new Text();
    private Text friendList = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        String line = value.toString();
        String[] parts = line.split("\\t");
        if (parts.length < 2) return;

        String user = parts[0];
        String[] friends = parts[1].split(",");

        // Emit all pairs (UserA, UserB)
        for (String friend : friends) {
            String pair = (Integer.parseInt(user) < Integer.parseInt(friend)) 
                ? user + "," + friend 
                : friend + "," + user;
            pairKey.set(pair);
            friendList.set(parts[1]);
            context.write(pairKey, friendList);
        }
    }
}
