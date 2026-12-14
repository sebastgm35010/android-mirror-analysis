package h6;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f47892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClassLoader f47894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f47895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f47896e;

    class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f47897a;

        a(String str) {
            this.f47897a = str;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InputStream run() {
            return h.this.f47894c != null ? h.this.f47894c.getResourceAsStream(this.f47897a) : ClassLoader.getSystemResourceAsStream(this.f47897a);
        }
    }

    public h(String str) {
        this(str, null, false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x001a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:27), block:B:9:0x001a */
    private DateTimeZone b(String str) throws Throwable {
        InputStream inputStreamD;
        InputStream inputStream;
        InputStream inputStream2 = null;
        try {
            try {
                inputStreamD = d(str);
                try {
                    DateTimeZone dateTimeZoneB = b.b(inputStreamD, str);
                    this.f47895d.put(str, new SoftReference(dateTimeZoneB));
                    if (inputStreamD != null) {
                        try {
                            inputStreamD.close();
                        } catch (IOException unused) {
                        }
                    }
                    return dateTimeZoneB;
                } catch (IOException e7) {
                    e = e7;
                    f(e);
                    this.f47895d.remove(str);
                    if (inputStreamD != null) {
                        try {
                            inputStreamD.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            inputStreamD = null;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    private static Map c(InputStream inputStream) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            e(dataInputStream, concurrentHashMap);
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
            concurrentHashMap.put("UTC", new SoftReference(DateTimeZone.UTC));
            return concurrentHashMap;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    private InputStream d(String str) throws IOException {
        if (this.f47892a != null) {
            return new FileInputStream(new File(this.f47892a, str));
        }
        String strConcat = this.f47893b.concat(str);
        InputStream inputStream = (InputStream) AccessController.doPrivileged(new a(strConcat));
        if (inputStream != null) {
            return inputStream;
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Resource not found: \"");
        sb.append(strConcat);
        sb.append("\" ClassLoader: ");
        ClassLoader classLoader = this.f47894c;
        sb.append(classLoader != null ? classLoader.toString() : "system");
        throw new IOException(sb.toString());
    }

    private static void e(DataInputStream dataInputStream, Map map) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        String[] strArr = new String[unsignedShort];
        for (int i7 = 0; i7 < unsignedShort; i7++) {
            strArr[i7] = dataInputStream.readUTF().intern();
        }
        int unsignedShort2 = dataInputStream.readUnsignedShort();
        for (int i8 = 0; i8 < unsignedShort2; i8++) {
            try {
                map.put(strArr[dataInputStream.readUnsignedShort()], strArr[dataInputStream.readUnsignedShort()]);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Corrupt zone info map");
            }
        }
    }

    protected void f(Exception exc) {
        exc.printStackTrace();
    }

    @Override // h6.f
    public Set getAvailableIDs() {
        return this.f47896e;
    }

    @Override // h6.f
    public DateTimeZone getZone(String str) {
        Object obj;
        if (str == null || (obj = this.f47895d.get(str)) == null) {
            return null;
        }
        if (!(obj instanceof SoftReference)) {
            return str.equals(obj) ? b(str) : getZone((String) obj);
        }
        DateTimeZone dateTimeZone = (DateTimeZone) ((SoftReference) obj).get();
        return dateTimeZone != null ? dateTimeZone : b(str);
    }

    public h(File file) throws IOException {
        if (file != null) {
            if (file.exists()) {
                if (file.isDirectory()) {
                    this.f47892a = file;
                    this.f47893b = null;
                    this.f47894c = null;
                    Map mapC = c(d("ZoneInfoMap"));
                    this.f47895d = mapC;
                    this.f47896e = Collections.unmodifiableSortedSet(new TreeSet(mapC.keySet()));
                    return;
                }
                throw new IOException("File doesn't refer to a directory: " + file);
            }
            throw new IOException("File directory doesn't exist: " + file);
        }
        throw new IllegalArgumentException("No file directory provided");
    }

    private h(String str, ClassLoader classLoader, boolean z6) {
        if (str != null) {
            if (!str.endsWith("/")) {
                str = str + '/';
            }
            this.f47892a = null;
            this.f47893b = str;
            if (classLoader == null && !z6) {
                classLoader = getClass().getClassLoader();
            }
            this.f47894c = classLoader;
            Map mapC = c(d("ZoneInfoMap"));
            this.f47895d = mapC;
            this.f47896e = Collections.unmodifiableSortedSet(new TreeSet(mapC.keySet()));
            return;
        }
        throw new IllegalArgumentException("No resource path provided");
    }
}
