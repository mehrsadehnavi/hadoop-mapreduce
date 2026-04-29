import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;
import java.util.*;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

import java.io.IOException;
import java.util.*;

public class FriendRecommendationReducer extends Reducer<IntWritable, Text, IntWritable, Text> {

    @Override
        protected void reduce(IntWritable key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
            Set<Integer> directFriends = new HashSet<>();
            Map<Integer, Integer> mutualFriendCounts = new HashMap<>();

            for (Text value : values) {
                String[] parts = value.toString().split(":" );
                String type = parts[0];
                int friendId = Integer.parseInt(parts[1]);

                if (type.equals("D")) {
                    directFriends.add(friendId);
                } else if (type.equals("M")) {
                    mutualFriendCounts.put(friendId, mutualFriendCounts.getOrDefault(friendId, 0) + 1);
                }
            }

            // Filter out direct friends from mutual friends
            for (int directFriend : directFriends) {
                mutualFriendCounts.remove(directFriend);
            }

            // Find the maximum mutual friend count
            int maxCount = 0;
            List<Integer> suggestions = new ArrayList<>();
            for (Map.Entry<Integer, Integer> entry : mutualFriendCounts.entrySet()) {
                int friendId = entry.getKey();
                int count = entry.getValue();

                if (count > maxCount) {
                    maxCount = count;
                    suggestions.clear();
                    suggestions.add(friendId);
                } else if (count == maxCount) {
                    suggestions.add(friendId);
                }
            }

            // Emit the results
            if (!suggestions.isEmpty()) {
                context.write(key, new Text(suggestions + " " + maxCount));
            }
        }
}

