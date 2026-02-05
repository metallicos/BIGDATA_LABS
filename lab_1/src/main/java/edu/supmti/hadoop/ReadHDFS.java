package edu.supmti.hadoop;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;

public class ReadHDFS {
    public static void main(String[] args) {
        // Make sure we have a file path to read
        if (args.length < 1) {
            System.out.println("Usage: ReadHDFS <hdfs-path>");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        FileSystem fs = null;
        FSDataInputStream inStream = null;
        BufferedReader br = null;
        try {
            fs = FileSystem.get(conf);
            Path nomcomplet = new Path(args[0]);

            // Check if the file actually exists
            if (!fs.exists(nomcomplet)) {
                System.err.println("File does not exist: " + args[0]);
                System.exit(1);
            }

            inStream = fs.open(nomcomplet);
            br = new BufferedReader(new InputStreamReader(inStream));
            String line;
            // Read and print each line
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Clean up our streams
            try { if (br != null) br.close(); } catch (IOException e) { /* ignore */ }
            try { if (inStream != null) inStream.close(); } catch (IOException e) { /* ignore */ }
            try { if (fs != null) fs.close(); } catch (IOException e) { /* ignore */ }
        }
    }
}
