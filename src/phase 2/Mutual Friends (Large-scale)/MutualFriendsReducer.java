import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Reducer;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;

public class MutualFriendsReducer extends Reducer<Text, Text, Text, Text> {

    private Text result = new Text();

    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context) throws IOException, InterruptedException {
        HashSet<String> set1 = null;
        HashSet<String> set2 = null;

        for (Text value : values) {
            HashSet<String> friends = new HashSet<>(Arrays.asList(value.toString().split(",")));
            if (set1 == null) {
                set1 = friends;
            } else {
                set2 = friends;
            }
        }

        if (set1 != null && set2 != null) {
            set1.retainAll(set2); // Find intersection
            result.set(set1.toString());
            context.write(key, result);
        }
    }
}
