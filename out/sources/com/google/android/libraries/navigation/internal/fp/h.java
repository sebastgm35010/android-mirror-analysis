package com.google.android.libraries.navigation.internal.fp;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ye.j;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f24434a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j f24435b = j.e("com.google.android.libraries.navigation.internal.fp.h");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f24436c = Pattern.compile("_(\\d+)_[^\\d]+_(\\d+)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f24437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile an f24438e = com.google.android.libraries.navigation.internal.ya.a.f39427a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f24439f;

    public h(String str, int i7) {
        if (aq.c(str)) {
            ((com.google.android.libraries.navigation.internal.ye.h) f24435b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 433)).p("Prefix cannot be null or empty");
        }
        if (str.contains("_")) {
            ((com.google.android.libraries.navigation.internal.ye.h) f24435b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 432)).p("Prefix cannot have underscore (_) as it's used as a file parts separator.");
        }
        this.f24437d = str;
        this.f24439f = i7;
    }

    private static int c(File file) throws b {
        String name = file.getName();
        try {
            return Integer.parseInt(name.substring(name.lastIndexOf("_") + 1));
        } catch (NumberFormatException e7) {
            throw new b("Inconsistent marker file name ".concat(name), e7, name);
        }
    }

    private static File d(Context context) {
        return new File(com.google.android.libraries.navigation.internal.hp.f.a(context), "crash_markers");
    }

    private static boolean e(f fVar) {
        int i7 = 0;
        do {
            try {
                return fVar.a();
            } catch (Exception e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f24435b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(new IllegalStateException(e7))).F((char) 434)).o();
                i7++;
            }
        } while (i7 < 2);
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.fp.a
    public final void a(Context context) throws b {
        an anVarI;
        int length;
        int iC;
        Object gVar;
        String strGroup;
        try {
            File fileD = d(context);
            if (this.f24438e.g()) {
                gVar = this.f24438e.c();
            } else {
                File fileD2 = d(context);
                if (fileD2.exists()) {
                    final String str = String.format("crashloop_%s", this.f24437d);
                    File[] fileArrListFiles = fileD2.listFiles(new FilenameFilter() { // from class: com.google.android.libraries.navigation.internal.fp.e
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file, String str2) {
                            int i7 = h.f24434a;
                            return str2.startsWith(str);
                        }
                    });
                    if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
                        anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                    } else if (length == 1) {
                        anVarI = an.i(fileArrListFiles[0]);
                    } else {
                        File file = fileArrListFiles[0];
                        int i7 = -1;
                        for (File file2 : fileArrListFiles) {
                            try {
                                iC = c(file2);
                            } catch (b unused) {
                                iC = -1;
                            }
                            if (iC > i7) {
                                file = file2;
                            }
                            if (iC > i7) {
                                i7 = iC;
                            }
                        }
                        for (File file3 : fileArrListFiles) {
                            if (!am.a(file3, file)) {
                                file3.delete();
                            }
                        }
                        anVarI = an.i(file);
                    }
                } else {
                    anVarI = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                }
                long j7 = 0;
                if (anVarI.g()) {
                    Object objC = anVarI.c();
                    int i8 = this.f24439f;
                    int iC2 = c((File) anVarI.c());
                    Matcher matcher = f24436c.matcher(((File) anVarI.c()).getName());
                    if (matcher.find() && (strGroup = matcher.group(1)) != null) {
                        try {
                            j7 = Long.parseLong(strGroup);
                        } catch (IllegalStateException | NumberFormatException unused2) {
                        }
                    }
                    gVar = new g((File) objC, new com.google.android.libraries.navigation.internal.fr.a(i8, iC2, j7));
                } else {
                    gVar = new g(new File(fileD2, b(0L)), new com.google.android.libraries.navigation.internal.fr.a(this.f24439f, 0, 0L));
                }
                this.f24438e = an.i(gVar);
            }
            try {
                com.google.android.libraries.navigation.internal.fr.a aVar = ((g) gVar).f24433b;
                long j8 = aVar.f24441a;
                final File file4 = new File(fileD, b(j8));
                final File file5 = ((g) gVar).f24432a;
                if (!file5.exists()) {
                    fileD.mkdirs();
                    if (!e(new f() { // from class: com.google.android.libraries.navigation.internal.fp.c
                        @Override // com.google.android.libraries.navigation.internal.fp.f
                        public final boolean a() {
                            return file4.createNewFile();
                        }
                    })) {
                        throw new b("Cannot create new crash marker file", file4.getName());
                    }
                } else if (!file4.getName().equals(file5.getName()) && !e(new f() { // from class: com.google.android.libraries.navigation.internal.fp.d
                    @Override // com.google.android.libraries.navigation.internal.fp.f
                    public final boolean a() {
                        int i9 = h.f24434a;
                        return file5.renameTo(file4);
                    }
                })) {
                    throw new b("Cannot rename crash marker file", file4.getName());
                }
                this.f24438e = an.i(new g(file4, new com.google.android.libraries.navigation.internal.fr.a(aVar.f24442b, 0, j8)));
            } catch (RuntimeException e7) {
                throw new b("Error while incrementing crash counter", e7);
            }
        } catch (RuntimeException e8) {
            throw new b("Exception while resetting counter", e8);
        }
    }

    final String b(long j7) {
        return String.format(Locale.getDefault(), "crashloop_%s_attempted_%d_count_%d", this.f24437d, Long.valueOf(j7), 0);
    }
}
