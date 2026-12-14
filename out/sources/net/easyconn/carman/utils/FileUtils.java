package net.easyconn.carman.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes8.dex */
public class FileUtils {
    public static final String FILE_EXTENSION_SEPARATOR = ".";
    private static final Object S_WRITE_FILE_LOCK = new Object();
    private static final String TAG = "FileUtils";

    private FileUtils() {
        throw new AssertionError();
    }

    public static boolean copyFile(@NonNull String str, String str2) {
        try {
            return writeFile(str2, new FileInputStream(str));
        } catch (FileNotFoundException e7) {
            throw new RuntimeException("FileNotFoundException occurred. ", e7);
        }
    }

    public static boolean deleteFile(@NonNull String str) {
        if (l2.f0.b(str)) {
            return true;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        if (!file.isDirectory()) {
            return false;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isFile()) {
                file2.delete();
            } else if (file2.isDirectory()) {
                deleteFile(file2.getAbsolutePath());
            }
        }
        return file.delete();
    }

    public static String getDiskCacheDir(@NonNull Context context, String str) {
        File cacheDir;
        File externalCacheDir;
        String path = (!"mounted".equals(Environment.getExternalStorageState()) || (externalCacheDir = context.getExternalCacheDir()) == null) ? null : externalCacheDir.getPath();
        if (path == null && (cacheDir = context.getCacheDir()) != null && cacheDir.exists()) {
            path = cacheDir.getPath();
        }
        return path + File.separator + str;
    }

    @NonNull
    public static String getFileExtension(@NonNull String str) {
        if (l2.f0.b(str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(FILE_EXTENSION_SEPARATOR);
        return (iLastIndexOf != -1 && str.lastIndexOf(File.separator) < iLastIndexOf) ? str.substring(iLastIndexOf + 1) : "";
    }

    public static int getFileLastModifiedDay(@NonNull String str) {
        File file = new File(str);
        if (!file.exists()) {
            return -1;
        }
        return (int) TimeUnit.DAYS.convert(new Date().getTime() - new Date(file.lastModified()).getTime(), TimeUnit.MILLISECONDS);
    }

    @NonNull
    public static String getFileName(@NonNull String str) {
        int iLastIndexOf;
        return (l2.f0.c(str) || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) ? str : str.substring(iLastIndexOf + 1);
    }

    @NonNull
    public static String getFileNameWithoutExtension(@NonNull String str) {
        if (l2.f0.c(str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(FILE_EXTENSION_SEPARATOR);
        int iLastIndexOf2 = str.lastIndexOf(File.separator);
        if (iLastIndexOf2 == -1) {
            return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
        }
        if (iLastIndexOf == -1) {
            return str.substring(iLastIndexOf2 + 1);
        }
        return iLastIndexOf2 < iLastIndexOf ? str.substring(iLastIndexOf2 + 1, iLastIndexOf) : str.substring(iLastIndexOf2 + 1);
    }

    public static long getFileSize(@NonNull String str) {
        if (l2.f0.b(str)) {
            return -1L;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.length();
        }
        return -1L;
    }

    @NonNull
    public static String getFolderName(@NonNull String str) {
        if (l2.f0.c(str)) {
            return str;
        }
        int iLastIndexOf = str.lastIndexOf(File.separator);
        return iLastIndexOf == -1 ? "" : str.substring(0, iLastIndexOf);
    }

    public static boolean isFileExist(@NonNull String str) {
        if (l2.f0.b(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isFile();
    }

    public static boolean isFolderExist(@NonNull String str) {
        if (l2.f0.b(str)) {
            return false;
        }
        File file = new File(str);
        return file.exists() && file.isDirectory();
    }

    public static boolean makeDirs(@NonNull String str) {
        String folderName = getFolderName(str);
        if (l2.f0.c(folderName)) {
            return false;
        }
        File file = new File(folderName);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return file.mkdirs();
    }

    public static boolean makeFolders(@NonNull String str) {
        return makeDirs(str);
    }

    public static void moveFile(@NonNull String str, @NonNull String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new RuntimeException("Both sourceFilePath and destFilePath cannot be null.");
        }
        moveFile(new File(str), new File(str2));
    }

    public static StringBuilder readFile(@NonNull String str, @NonNull String str2) throws Throwable {
        File file = new File(str);
        StringBuilder sb = new StringBuilder("");
        BufferedReader bufferedReader = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), str2));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            try {
                                bufferedReader2.close();
                                return sb;
                            } catch (IOException e7) {
                                throw new RuntimeException("IOException occurred. ", e7);
                            }
                        }
                        if (!sb.toString().equals("")) {
                            sb.append(HttpProxyConstants.CRLF);
                        }
                        sb.append(line);
                    } catch (IOException e8) {
                        e = e8;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e9) {
                                throw new RuntimeException("IOException occurred. ", e9);
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static List<String> readFileToList(@NonNull String str, @NonNull String str2) throws Throwable {
        File file = new File(str);
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            if (!file.isFile()) {
                return null;
            }
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), str2));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            bufferedReader2.close();
                            try {
                                bufferedReader2.close();
                                return arrayList;
                            } catch (IOException e7) {
                                throw new RuntimeException("IOException occurred. ", e7);
                            }
                        }
                        arrayList.add(line);
                    } catch (IOException e8) {
                        e = e8;
                        throw new RuntimeException("IOException occurred. ", e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e9) {
                                throw new RuntimeException("IOException occurred. ", e9);
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean writeFile(@NonNull String str, @NonNull String str2, boolean z6) throws Throwable {
        if (l2.f0.c(str2)) {
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                makeDirs(str);
                FileWriter fileWriter2 = new FileWriter(str, z6);
                try {
                    fileWriter2.write(str2);
                    try {
                        fileWriter2.close();
                        return true;
                    } catch (IOException e7) {
                        L.e(TAG, e7);
                        return true;
                    }
                } catch (IOException e8) {
                    e = e8;
                    fileWriter = fileWriter2;
                    L.e(TAG, e);
                    if (fileWriter == null) {
                        return false;
                    }
                    try {
                        fileWriter.close();
                        return false;
                    } catch (IOException e9) {
                        L.e(TAG, e9);
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException e10) {
                            L.e(TAG, e10);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056 A[Catch: all -> 0x0052, IOException -> 0x0054, TryCatch #0 {all -> 0x0052, blocks: (B:15:0x0038, B:16:0x003e, B:17:0x0043, B:24:0x005a, B:38:0x008e, B:23:0x0056, B:29:0x0078, B:34:0x0084, B:37:0x0089, B:32:0x007d), top: B:46:0x0038, outer: #7, inners: #4, #6 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0084 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized void writeLog(@NonNull File file, @Nullable Thread thread, @NonNull Throwable th) {
        String str;
        PrintWriter printWriter;
        FileWriter fileWriter;
        String name;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.getDefault());
        file.getParentFile().mkdirs();
        if (file.exists()) {
            str = simpleDateFormat.format(Calendar.getInstance().getTime());
            synchronized (S_WRITE_FILE_LOCK) {
                FileWriter fileWriter2 = null;
                fileWriter = new FileWriter(file, true);
                printWriter = new PrintWriter(fileWriter);
                PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append(" E/crashHandler ");
                if (thread == null) {
                    name = "";
                } else {
                    name = thread.getName();
                }
                printWriterAppend.append((CharSequence) name).append('\n');
                th.printStackTrace(printWriter);
                printWriter.flush();
                fileWriter.flush();
                printWriter.close();
                fileWriter.close();
            }
        } else {
            try {
                file.createNewFile();
            } catch (IOException e7) {
                L.e(TAG, e7);
            }
            str = simpleDateFormat.format(Calendar.getInstance().getTime());
            synchronized (S_WRITE_FILE_LOCK) {
                FileWriter fileWriter3 = null;
                try {
                    try {
                        fileWriter = new FileWriter(file, true);
                        try {
                            printWriter = new PrintWriter(fileWriter);
                            try {
                                PrintWriter printWriterAppend2 = printWriter.append((CharSequence) str).append(" E/crashHandler ");
                                if (thread == null) {
                                    name = "";
                                } else {
                                    name = thread.getName();
                                }
                                printWriterAppend2.append((CharSequence) name).append('\n');
                                th.printStackTrace(printWriter);
                                printWriter.flush();
                                fileWriter.flush();
                                printWriter.close();
                                fileWriter.close();
                            } catch (IOException unused) {
                                fileWriter3 = fileWriter;
                                if (fileWriter3 != null) {
                                    try {
                                        fileWriter3.close();
                                    } catch (IOException e8) {
                                        L.e(TAG, e8);
                                    }
                                    if (printWriter != null) {
                                        try {
                                            printWriter.close();
                                        } catch (Exception e9) {
                                            L.e(TAG, e9);
                                        }
                                    }
                                } else if (printWriter != null) {
                                    printWriter.close();
                                }
                                throw th;
                            }
                        } catch (IOException unused2) {
                            printWriter = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } catch (IOException unused3) {
                    printWriter = null;
                }
            }
        }
        throw th;
    }

    public static void moveFile(@NonNull File file, @NonNull File file2) {
        if (file.renameTo(file2)) {
            return;
        }
        copyFile(file.getAbsolutePath(), file2.getAbsolutePath());
        deleteFile(file.getAbsolutePath());
    }

    public static boolean writeFile(@NonNull String str, @NonNull List<String> list, boolean z6) throws Throwable {
        int i7 = 0;
        if (l2.o.a(list)) {
            return false;
        }
        FileWriter fileWriter = null;
        try {
            try {
                makeDirs(str);
                FileWriter fileWriter2 = new FileWriter(str, z6);
                try {
                    for (String str2 : list) {
                        int i8 = i7 + 1;
                        if (i7 > 0) {
                            fileWriter2.write(HttpProxyConstants.CRLF);
                        }
                        fileWriter2.write(str2);
                        i7 = i8;
                    }
                    fileWriter2.close();
                    try {
                        fileWriter2.close();
                        return true;
                    } catch (IOException e7) {
                        throw new RuntimeException("IOException occurred. ", e7);
                    }
                } catch (IOException e8) {
                    e = e8;
                    fileWriter = fileWriter2;
                    throw new RuntimeException("IOException occurred. ", e);
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException e9) {
                            throw new RuntimeException("IOException occurred. ", e9);
                        }
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean writeFile(@NonNull String str, @NonNull String str2) {
        return writeFile(str, str2, false);
    }

    public static boolean writeFile(@NonNull String str, @NonNull List<String> list) {
        return writeFile(str, list, false);
    }

    public static boolean writeFile(String str, @NonNull InputStream inputStream) {
        return writeFile(str, inputStream, false);
    }

    public static boolean writeFile(@Nullable String str, @NonNull InputStream inputStream, boolean z6) {
        if (str != null) {
            return writeFile(new File(str), inputStream, z6);
        }
        return false;
    }

    public static boolean writeFile(@NonNull File file, @NonNull InputStream inputStream) {
        return writeFile(file, inputStream, false);
    }

    public static boolean writeFile(@NonNull File file, @NonNull InputStream inputStream, boolean z6) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                makeDirs(file.getAbsolutePath());
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z6);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i7 = inputStream.read(bArr);
                        if (i7 != -1) {
                            fileOutputStream2.write(bArr, 0, i7);
                        } else {
                            fileOutputStream2.flush();
                            try {
                                fileOutputStream2.close();
                                inputStream.close();
                                return true;
                            } catch (IOException e7) {
                                throw new RuntimeException("IOException occurred. ", e7);
                            }
                        }
                    }
                } catch (FileNotFoundException e8) {
                    e = e8;
                    throw new RuntimeException("FileNotFoundException occurred. ", e);
                } catch (IOException e9) {
                    e = e9;
                    throw new RuntimeException("IOException occurred. ", e);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            inputStream.close();
                        } catch (IOException e10) {
                            throw new RuntimeException("IOException occurred. ", e10);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e11) {
            e = e11;
        } catch (IOException e12) {
            e = e12;
        }
    }
}
