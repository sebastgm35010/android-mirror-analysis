package org.apache.ftpserver.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class IoUtils {
    private static final Random RANDOM_GEN = new Random(System.currentTimeMillis());

    public static final void close(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public static final void copy(Reader reader, Writer writer, int i7) throws IOException {
        char[] cArr = new char[i7];
        while (true) {
            int i8 = reader.read(cArr);
            if (i8 == -1) {
                return;
            } else {
                writer.write(cArr, 0, i8);
            }
        }
    }

    public static final void delete(File file) throws IOException {
        if (file.isDirectory()) {
            deleteDir(file);
        } else {
            deleteFile(file);
        }
    }

    private static final void deleteDir(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            delete(file2);
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Failed to delete directory: " + file);
    }

    private static final void deleteFile(File file) throws IOException {
        if (file.delete()) {
            return;
        }
        if (OS.isFamilyWindows()) {
            System.gc();
        }
        try {
            Thread.sleep(10L);
        } catch (InterruptedException unused) {
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Failed to delete file: " + file);
    }

    public static final BufferedInputStream getBufferedInputStream(InputStream inputStream) {
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream);
    }

    public static final BufferedOutputStream getBufferedOutputStream(OutputStream outputStream) {
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream);
    }

    public static final BufferedReader getBufferedReader(Reader reader) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
    }

    public static final BufferedWriter getBufferedWriter(Writer writer) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer);
    }

    public static final String getStackTrace(Throwable th) {
        if (th != null) {
            try {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.close();
                stringWriter.close();
                return stringWriter.toString();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return "";
    }

    public static final File getUniqueFile(File file) {
        File file2 = file;
        while (file2.exists()) {
            file2 = new File(file.getAbsolutePath() + '.' + Math.abs(RANDOM_GEN.nextLong()));
        }
        return file2;
    }

    public static final String readFully(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        copy(reader, stringWriter, 1024);
        return stringWriter.toString();
    }

    public static final void close(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    public static final void close(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (Exception unused) {
            }
        }
    }

    public static final void close(Writer writer) {
        if (writer != null) {
            try {
                writer.close();
            } catch (Exception unused) {
            }
        }
    }

    public static final void copy(InputStream inputStream, OutputStream outputStream, int i7) throws IOException {
        byte[] bArr = new byte[i7];
        while (true) {
            int i8 = inputStream.read(bArr);
            if (i8 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i8);
            }
        }
    }

    public static final String readFully(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        copy(new InputStreamReader(inputStream), stringWriter, 1024);
        return stringWriter.toString();
    }
}
