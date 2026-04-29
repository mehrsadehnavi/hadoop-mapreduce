import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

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

public class FriendRecommendationMapper extends Mapper<Object, Text, IntWritable, Text> {

    @Override
        protected void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            String[] line = value.toString().split("\\t");
            if (line.length < 2) return;

            int user = Integer.parseInt(line[0]);
            String[] friends = line[1].split(",");

            Set<Integer> directFriends = new HashSet<>();
            for (String friend : friends) {
                directFriends.add(Integer.parseInt(friend));
            }

            // Emit pairs of non-direct friends with common friends
            for (int friend : directFriends) {
                // Emit direct connections to exclude in Reducer
                context.write(new IntWritable(user), new Text("D:" + friend));
                context.write(new IntWritable(friend), new Text("D:" + user));

                for (int mutualFriend : directFriends) {
                    if (friend != mutualFriend) {
                        int lower = Math.min(friend, mutualFriend);
                        int higher = Math.max(friend, mutualFriend);
                        context.write(new IntWritable(lower), new Text("M:" + higher));
                    }
                }
            }
        }
}

