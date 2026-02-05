package edu.supmti.hadoop;

import java.io.IOException;
import org.apache.hadoop.conf.*;
import org.apache.hadoop.fs.*;

public class HDFSWrite {
    public static void main(String[] args) throws IOException {
        // Check if we have the right number of arguments
        if (args.length < 1) {
            System.out.println("Usage: HDFSWrite <hdfs-path> [text]");
            System.exit(1);
        }

        Configuration conf = new Configuration();
        FileSystem fs = null;
        FSDataOutputStream outStream = null;
        try {
            fs = FileSystem.get(conf);
            Path nomcomplet = new Path(args[0]);
            // Only write if the file doesn't already exist
            if (!fs.exists(nomcomplet)) {
                outStream = fs.create(nomcomplet);
                outStream.writeUTF("Bonjour tout le monde !");
                // If there's extra text provided, write that too
                if (args.length >= 2) {
                    outStream.writeUTF(args[1]);
                }
                outStream.close();
            } else {
                System.out.println("File already exists: " + args[0]);
            }
        } finally {
            // Always clean up our resources
            try { if (outStream != null) outStream.close(); } catch (IOException e) { /* ignore */ }
            try { if (fs != null) fs.close(); } catch (IOException e) { /* ignore */ }
        }
    }
}
