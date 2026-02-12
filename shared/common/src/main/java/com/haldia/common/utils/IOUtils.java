package com.haldia.common.utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class IOUtils {
  public static int copy(InputStream input, OutputStream output) throws IOException {
    long count = copyLarge(input, output);
    return count > 2147483647L ? -1 : (int)count;
  }

  public static long copyLarge(InputStream input, OutputStream output) throws IOException {
    byte[] buffer = new byte[4096];
    long count = 0L;

    for(int n = 0; -1 != (n = input.read(buffer)); count += (long)n) {
      output.write(buffer, 0, n);
    }

    return count;
  }

}
