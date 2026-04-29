import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Calendar;
import java.util.HashMap;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import java.text.ParseException;

public class DemographicMapper extends Mapper<LongWritable, Text, Text, IntWritable> {

    private Text locationKey = new Text();
    private IntWritable one = new IntWritable(1);

    @Override
    protected void map(LongWritable key, Text value, Context context) throws IOException, InterruptedException {
        // Example: "0,Evangeline,Taylor,3396 Rogers Street,Loveland,Ohio,45140,US,Unfue1996,1/24/1996"
        String[] userFields = value.toString().split(",");
        if (userFields.length >= 10) {
            String city = userFields[4];   // City
            String state = userFields[5];  // State
            String dob = userFields[9];    // Date of Birth (MM/DD/YYYY)

            // Calculate age based on Date of Birth
            int age = calculateAge(dob);

            // Create an age group
            String ageGroup = getAgeGroup(age);

            // Key is a combination of age group and location (City, State)
            locationKey.set(ageGroup + "," + city + "," + state);
            context.write(locationKey, one);
        }
    }

    private int calculateAge(String dob) {
        try {
            SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");
            Date birthDate = format.parse(dob);
            Calendar dobCalendar = Calendar.getInstance();
            dobCalendar.setTime(birthDate);
            int birthYear = dobCalendar.get(Calendar.YEAR);

            // Get current year
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            return currentYear - birthYear;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private String getAgeGroup(int age) {
        if (age >= 18 && age <= 24) {
            return "18-24";
        } else if (age >= 25 && age <= 34) {
            return "25-34";
        } else if (age >= 35 && age <= 44) {
            return "35-44";
        } else if (age >= 45 && age <= 54) {
            return "45-54";
        } else {
            return "55+";
        }
    }
}

