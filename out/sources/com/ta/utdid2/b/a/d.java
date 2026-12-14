package com.ta.utdid2.b.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f45791b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f45792a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f1340a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<File, a> f1341a = new HashMap<>();

    private static final class a implements b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Object f45793c = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map f45794a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private WeakHashMap<b.InterfaceC0183b, Object> f1342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final File f45795b;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private final int f1343c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private final File f1344c;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f45796j = false;

        a(File file, int i7, Map map) {
            this.f45795b = file;
            this.f1344c = d.a(file);
            this.f1343c = i7;
            this.f45794a = map == null ? new HashMap() : map;
            this.f1342a = new WeakHashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            if (this.f45795b.exists()) {
                if (this.f1344c.exists()) {
                    this.f45795b.delete();
                } else if (!this.f45795b.renameTo(this.f1344c)) {
                    return false;
                }
            }
            try {
                FileOutputStream fileOutputStreamA = a(this.f45795b);
                if (fileOutputStreamA == null) {
                    return false;
                }
                e.a(this.f45794a, fileOutputStreamA);
                fileOutputStreamA.close();
                this.f1344c.delete();
                return true;
            } catch (Exception unused) {
                if (this.f45795b.exists()) {
                    this.f45795b.delete();
                }
                return false;
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public boolean b() {
            return this.f45795b != null && new File(this.f45795b.getAbsolutePath()).exists();
        }

        public boolean d() {
            boolean z6;
            synchronized (this) {
                z6 = this.f45796j;
            }
            return z6;
        }

        @Override // com.ta.utdid2.b.a.b
        public Map<String, ?> getAll() {
            HashMap map;
            synchronized (this) {
                map = new HashMap(this.f45794a);
            }
            return map;
        }

        @Override // com.ta.utdid2.b.a.b
        public long getLong(String str, long j7) {
            synchronized (this) {
                try {
                    Long l6 = (Long) this.f45794a.get(str);
                    if (l6 != null) {
                        j7 = l6.longValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return j7;
        }

        @Override // com.ta.utdid2.b.a.b
        public String getString(String str, String str2) {
            synchronized (this) {
                String str3 = (String) this.f45794a.get(str);
                if (str3 != null) {
                    str2 = str3;
                }
            }
            return str2;
        }

        /* JADX INFO: renamed from: com.ta.utdid2.b.a.d$a$a, reason: collision with other inner class name */
        public final class C0184a implements b.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Map<String, Object> f45798b = new HashMap();

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f45799k = false;

            public C0184a() {
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, String str2) {
                synchronized (this) {
                    this.f45798b.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a b() {
                synchronized (this) {
                    this.f45799k = true;
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public boolean commit() {
                boolean z6;
                ArrayList arrayList;
                HashSet<b.InterfaceC0183b> hashSet;
                boolean zE;
                synchronized (d.f45791b) {
                    try {
                        z6 = a.this.f1342a.size() > 0;
                        if (z6) {
                            arrayList = new ArrayList();
                            hashSet = new HashSet(a.this.f1342a.keySet());
                        } else {
                            arrayList = null;
                            hashSet = null;
                        }
                        synchronized (this) {
                            try {
                                if (this.f45799k) {
                                    a.this.f45794a.clear();
                                    this.f45799k = false;
                                }
                                for (Map.Entry<String, Object> entry : this.f45798b.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value == this) {
                                        a.this.f45794a.remove(key);
                                    } else {
                                        a.this.f45794a.put(key, value);
                                    }
                                    if (z6) {
                                        arrayList.add(key);
                                    }
                                }
                                this.f45798b.clear();
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        zE = a.this.e();
                        if (zE) {
                            a.this.a(true);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z6) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (b.InterfaceC0183b interfaceC0183b : hashSet) {
                            if (interfaceC0183b != null) {
                                interfaceC0183b.a(a.this, str);
                            }
                        }
                    }
                }
                return zE;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, int i7) {
                synchronized (this) {
                    this.f45798b.put(str, Integer.valueOf(i7));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, long j7) {
                synchronized (this) {
                    this.f45798b.put(str, Long.valueOf(j7));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, float f7) {
                synchronized (this) {
                    this.f45798b.put(str, Float.valueOf(f7));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str, boolean z6) {
                synchronized (this) {
                    this.f45798b.put(str, Boolean.valueOf(z6));
                }
                return this;
            }

            @Override // com.ta.utdid2.b.a.b.a
            public b.a a(String str) {
                synchronized (this) {
                    this.f45798b.put(str, this);
                }
                return this;
            }
        }

        public void a(boolean z6) {
            synchronized (this) {
                this.f45796j = z6;
            }
        }

        public void a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f45794a = map;
                }
            }
        }

        @Override // com.ta.utdid2.b.a.b
        public b.a a() {
            return new C0184a();
        }

        private FileOutputStream a(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }
    }

    public d(String str) {
        if (str == null || str.length() <= 0) {
            throw new RuntimeException("Directory can not be empty");
        }
        this.f45792a = new File(str);
    }

    private File a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    private File b(String str) {
        return a(a(), str + ".xml");
    }

    private File a() {
        File file;
        synchronized (this.f1340a) {
            file = this.f45792a;
        }
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x008f A[Catch: all -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:33:0x005e, B:53:0x008f), top: B:80:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0098 A[Catch: all -> 0x009c, TRY_ENTER, TryCatch #17 {all -> 0x009c, blocks: (B:58:0x0098, B:64:0x00b3, B:61:0x009e, B:63:0x00a9), top: B:91:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x009e A[Catch: all -> 0x009c, TryCatch #17 {all -> 0x009c, blocks: (B:58:0x0098, B:64:0x00b3, B:61:0x009e, B:63:0x00a9), top: B:91:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9 A[Catch: all -> 0x009c, TryCatch #17 {all -> 0x009c, blocks: (B:58:0x0098, B:64:0x00b3, B:61:0x009e, B:63:0x00a9), top: B:91:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.ta.utdid2.b.a.b, com.ta.utdid2.b.a.d$a] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.ta.utdid2.b.a.b] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    public b a(String str, int i7) throws Throwable {
        a aVar;
        ?? r6;
        FileInputStream fileInputStream;
        File fileB = b(str);
        synchronized (f45791b) {
            try {
                a aVar2 = this.f1341a.get(fileB);
                if (aVar2 != 0 && !aVar2.d()) {
                    return aVar2;
                }
                File fileA = a(fileB);
                if (fileA.exists()) {
                    fileB.delete();
                    fileA.renameTo(fileB);
                }
                ?? A = 0;
                A = 0;
                A = 0;
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                A = 0;
                FileInputStream fileInputStream4 = null;
                if (fileB.exists()) {
                    ?? CanRead = fileB.canRead();
                    try {
                        try {
                            if (CanRead != 0) {
                                try {
                                    FileInputStream fileInputStream5 = new FileInputStream(fileB);
                                    try {
                                        A = e.a(fileInputStream5);
                                        fileInputStream5.close();
                                        try {
                                            fileInputStream5.close();
                                        } catch (Throwable unused) {
                                        }
                                    } catch (XmlPullParserException unused2) {
                                        ?? r7 = A;
                                        fileInputStream2 = fileInputStream5;
                                        CanRead = r7;
                                        try {
                                            fileInputStream = new FileInputStream(fileB);
                                            try {
                                                fileInputStream.read(new byte[fileInputStream.available()]);
                                                try {
                                                    fileInputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            } catch (Exception unused4) {
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused5) {
                                                    }
                                                }
                                                fileInputStream = fileInputStream2;
                                                if (fileInputStream != null) {
                                                    fileInputStream.close();
                                                    CanRead = CanRead;
                                                }
                                                A = CanRead;
                                                synchronized (f45791b) {
                                                    try {
                                                        if (aVar2 != 0) {
                                                            aVar2.a((Map) A);
                                                            r6 = aVar2;
                                                        } else {
                                                            aVar = this.f1341a.get(fileB);
                                                            r6 = aVar;
                                                            if (aVar == null) {
                                                                a aVar3 = new a(fileB, i7, A);
                                                                this.f1341a.put(fileB, aVar3);
                                                                r6 = aVar3;
                                                            }
                                                        }
                                                        return r6;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileInputStream2 = fileInputStream;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused6) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused7) {
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                        if (fileInputStream != null) {
                                            fileInputStream.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Exception unused8) {
                                        ?? r8 = A;
                                        fileInputStream3 = fileInputStream5;
                                        CanRead = r8;
                                        if (fileInputStream3 != null) {
                                            fileInputStream3.close();
                                            CanRead = CanRead;
                                        }
                                        A = CanRead;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileInputStream4 = fileInputStream5;
                                        if (fileInputStream4 != null) {
                                            try {
                                                fileInputStream4.close();
                                            } catch (Throwable unused9) {
                                            }
                                        }
                                        throw th;
                                    }
                                } catch (XmlPullParserException unused10) {
                                    CanRead = 0;
                                } catch (Exception unused11) {
                                    CanRead = 0;
                                }
                            }
                        } catch (Throwable unused12) {
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                synchronized (f45791b) {
                    if (aVar2 != 0) {
                        aVar2.a((Map) A);
                        r6 = aVar2;
                    } else {
                        aVar = this.f1341a.get(fileB);
                        r6 = aVar;
                        if (aVar == null) {
                            a aVar4 = new a(fileB, i7, A);
                            this.f1341a.put(fileB, aVar4);
                            r6 = aVar4;
                        }
                    }
                }
                return r6;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File a(File file) {
        return new File(file.getPath() + ".bak");
    }
}
