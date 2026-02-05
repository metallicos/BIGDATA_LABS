package edu.supmti.hadoop.mapreduce;

import java.io.IOException;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class WordCount {
    public static void main(String[] args) throws Exception {
        // Time to set up our word count job
        Configuration conf = new Configuration();
        Job job = Job.getInstance(conf, "word count");

        // Set the main class for this job
        job.setJarByClass(WordCount.class);

        // Assign the mapper class
        job.setMapperClass(TokenizerMapper.class);

        // Set up the combiner and reducer for shuffling and reducing
        job.setCombinerClass(IntSumReducer.class);
        job.setReducerClass(IntSumReducer.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        // Specify the input file path
        FileInputFormat.addInputPath(job, new Path(args[0]));

        // Specify the output file path for results
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
