package com.google.android.libraries.navigation.internal.ro;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class bv implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f34370a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZipFile f34372c;

    public bv(String str, ZipFile zipFile, InputStream inputStream) throws IOException {
        this.f34371b = str;
        this.f34372c = zipFile;
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        try {
            b(inputStreamReader);
            inputStreamReader.close();
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    public static bv a(File file) throws Throwable {
        ZipFile zipFile;
        InputStream fileInputStream;
        File parentFile = file.getParentFile();
        InputStream inputStream = null;
        ZipFile zipFile2 = null;
        try {
            try {
                if (file.getName().endsWith(".zip")) {
                    zipFile = new ZipFile(file, 1);
                    try {
                        ZipEntry entry = zipFile.getEntry("messages.xml");
                        if (entry == null) {
                            throw new IOException("Canned message bundle did not contain index file: " + file.getName());
                        }
                        fileInputStream = zipFile.getInputStream(entry);
                    } catch (IOException e7) {
                        e = e7;
                        zipFile2 = zipFile;
                        if (zipFile2 != null) {
                            try {
                                try {
                                    zipFile2.close();
                                } catch (IOException unused) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1369)).p("Failed to close bundle zip file.");
                                }
                            } catch (Throwable th) {
                                th = th;
                                inputStream = null;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        }
                        throw e;
                    }
                } else {
                    zipFile = null;
                    fileInputStream = new FileInputStream(file);
                }
                if (fileInputStream != null) {
                    bv bvVar = new bv(parentFile != null ? parentFile.getPath() : "", zipFile, fileInputStream);
                    fileInputStream.close();
                    return bvVar;
                }
                throw new IOException("Error getting input steam for bundle: " + file.getName());
            } catch (IOException e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    private final void b(Reader reader) throws IOException {
        byte b7;
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            xmlPullParserFactoryNewInstance.setNamespaceAware(false);
            XmlPullParser xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
            xmlPullParserNewPullParser.setInput(reader);
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType == 2) {
                    String name = xmlPullParserNewPullParser.getName();
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1512558702) {
                        if (iHashCode == 305394053 && name.equals("canned_message")) {
                            b7 = 0;
                        } else {
                            b7 = -1;
                        }
                    } else if (name.equals("voice_instructions")) {
                        b7 = 1;
                    } else {
                        b7 = -1;
                    }
                    if (b7 == 0) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "id");
                        if (attributeValue == null) {
                            throw new IOException("Canned message entry did not contain an id value.");
                        }
                        Integer numDecode = Integer.decode(attributeValue);
                        int iIntValue = numDecode.intValue();
                        String strNextText = xmlPullParserNewPullParser.nextText();
                        if (this.f34370a.containsKey(numDecode)) {
                            throw new IOException(com.google.android.libraries.navigation.internal.b.b.b(iIntValue, "Duplicated canned message: "));
                        }
                        if (!com.google.android.libraries.navigation.internal.ya.aq.c(strNextText)) {
                            this.f34370a.put(numDecode, strNextText);
                        }
                    } else if (b7 != 1) {
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next == 1 || (next == 3 && xmlPullParserNewPullParser.getDepth() == depth)) {
                                break;
                                break;
                            }
                        }
                    }
                }
            }
        } catch (FileNotFoundException e7) {
            e = e7;
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1373)).p("Unable to parse messages.xml");
            throw new IOException(e.getMessage());
        } catch (XmlPullParserException e8) {
            e = e8;
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1373)).p("Unable to parse messages.xml");
            throw new IOException(e.getMessage());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ZipFile zipFile = this.f34372c;
        if (zipFile == null) {
            return;
        }
        zipFile.close();
    }
}
