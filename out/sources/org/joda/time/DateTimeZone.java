package org.joda.time;

import com.blankj.utilcode.constant.TimeConstants;
import com.google.common.net.HttpHeaders;
import j$.util.DesugarTimeZone;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;

/* JADX INFO: loaded from: classes8.dex */
public abstract class DateTimeZone implements Serializable {
    public static final String DEFAULT_TZ_DATA_PATH = "org/joda/time/tz/data";
    private static final int MAX_MILLIS = 86399999;
    private static final long serialVersionUID = 5546345482340108586L;
    private final String iID;
    public static final DateTimeZone UTC = q.f59733f0;
    private static final AtomicReference<h6.f> cProvider = new AtomicReference<>();
    private static final AtomicReference<h6.e> cNameProvider = new AtomicReference<>();
    private static final AtomicReference<DateTimeZone> cDefault = new AtomicReference<>();

    private static final class Stub implements Serializable {
        private static final long serialVersionUID = -6471952376487863581L;
        private transient String iID;

        Stub(String str) {
            this.iID = str;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            this.iID = objectInputStream.readUTF();
        }

        private Object readResolve() throws ObjectStreamException {
            return DateTimeZone.forID(this.iID);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeUTF(this.iID);
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Map f59476a = b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final org.joda.time.format.b f59477b = a();

        /* JADX INFO: renamed from: org.joda.time.DateTimeZone$a$a, reason: collision with other inner class name */
        static class C0323a extends org.joda.time.chrono.b {
            private static final long serialVersionUID = -3128740902654445468L;

            C0323a() {
            }

            @Override // org.joda.time.a
            public org.joda.time.a L() {
                return this;
            }

            @Override // org.joda.time.a
            public org.joda.time.a M(DateTimeZone dateTimeZone) {
                return this;
            }

            @Override // org.joda.time.a
            public DateTimeZone p() {
                return null;
            }

            public String toString() {
                return C0323a.class.getName();
            }
        }

        private static org.joda.time.format.b a() {
            return new org.joda.time.format.c().L(null, true, 2, 4).b0().k(new C0323a());
        }

        private static Map b() {
            HashMap map = new HashMap();
            map.put("GMT", "UTC");
            map.put("WET", "WET");
            map.put("CET", "CET");
            map.put("MET", "CET");
            map.put(HttpHeaders.ECT, "CET");
            map.put("EET", "EET");
            map.put("MIT", "Pacific/Apia");
            map.put("HST", "Pacific/Honolulu");
            map.put("AST", "America/Anchorage");
            map.put("PST", "America/Los_Angeles");
            map.put("MST", "America/Denver");
            map.put("PNT", "America/Phoenix");
            map.put("CST", "America/Chicago");
            map.put("EST", "America/New_York");
            map.put("IET", "America/Indiana/Indianapolis");
            map.put("PRT", "America/Puerto_Rico");
            map.put("CNT", "America/St_Johns");
            map.put("AGT", "America/Argentina/Buenos_Aires");
            map.put("BET", "America/Sao_Paulo");
            map.put("ART", "Africa/Cairo");
            map.put("CAT", "Africa/Harare");
            map.put("EAT", "Africa/Addis_Ababa");
            map.put("NET", "Asia/Yerevan");
            map.put("PLT", "Asia/Karachi");
            map.put("IST", "Asia/Kolkata");
            map.put("BST", "Asia/Dhaka");
            map.put("VST", "Asia/Ho_Chi_Minh");
            map.put("CTT", "Asia/Shanghai");
            map.put("JST", "Asia/Tokyo");
            map.put("ACT", "Australia/Darwin");
            map.put("AET", "Australia/Sydney");
            map.put("SST", "Pacific/Guadalcanal");
            map.put("NST", "Pacific/Auckland");
            return Collections.unmodifiableMap(map);
        }
    }

    protected DateTimeZone(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Id must not be null");
        }
        this.iID = str;
    }

    private static String a(String str) {
        StringBuilder sb = new StringBuilder(str);
        for (int i7 = 0; i7 < sb.length(); i7++) {
            int iDigit = Character.digit(sb.charAt(i7), 10);
            if (iDigit >= 0) {
                sb.setCharAt(i7, (char) (iDigit + 48));
            }
        }
        return sb.toString();
    }

    private static DateTimeZone b(String str, int i7) {
        return i7 == 0 ? UTC : new h6.d(str, null, i7, i7);
    }

    private static String c(String str) {
        return (String) a.f59476a.get(str);
    }

    private static h6.e f() {
        h6.e eVar = null;
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.NameProvider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (!h6.e.class.isAssignableFrom(cls)) {
                        throw new IllegalArgumentException("System property referred to class that does not implement " + h6.e.class);
                    }
                    eVar = (h6.e) cls.asSubclass(h6.e.class).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e7) {
                    throw new RuntimeException(e7);
                }
            }
        } catch (SecurityException unused) {
        }
        return eVar == null ? new h6.c() : eVar;
    }

    @FromString
    public static DateTimeZone forID(String str) {
        if (str == null) {
            return getDefault();
        }
        if (str.equals("UTC")) {
            return UTC;
        }
        DateTimeZone zone = getProvider().getZone(str);
        if (zone != null) {
            return zone;
        }
        if (str.startsWith("+") || str.startsWith("-")) {
            int iH = h(str);
            return ((long) iH) == 0 ? UTC : b(i(iH), iH);
        }
        throw new IllegalArgumentException("The datetime zone id '" + str + "' is not recognised");
    }

    public static DateTimeZone forOffsetHours(int i7) throws IllegalArgumentException {
        return forOffsetHoursMinutes(i7, 0);
    }

    public static DateTimeZone forOffsetHoursMinutes(int i7, int i8) throws IllegalArgumentException {
        if (i7 == 0 && i8 == 0) {
            return UTC;
        }
        if (i7 < -23 || i7 > 23) {
            throw new IllegalArgumentException("Hours out of range: " + i7);
        }
        if (i8 < -59 || i8 > 59) {
            throw new IllegalArgumentException("Minutes out of range: " + i8);
        }
        if (i7 <= 0 || i8 >= 0) {
            int i9 = i7 * 60;
            try {
                return forOffsetMillis(g6.g.d(i9 < 0 ? i9 - Math.abs(i8) : i9 + i8, 60000));
            } catch (ArithmeticException unused) {
                throw new IllegalArgumentException("Offset is too large");
            }
        }
        throw new IllegalArgumentException("Positive hours must not have negative minutes: " + i8);
    }

    public static DateTimeZone forOffsetMillis(int i7) {
        if (i7 >= -86399999 && i7 <= MAX_MILLIS) {
            return b(i(i7), i7);
        }
        throw new IllegalArgumentException("Millis out of range: " + i7);
    }

    public static DateTimeZone forTimeZone(TimeZone timeZone) {
        char cCharAt;
        if (timeZone == null) {
            return getDefault();
        }
        String id = timeZone.getID();
        if (id == null) {
            throw new IllegalArgumentException("The TimeZone id must not be null");
        }
        if (id.equals("UTC")) {
            return UTC;
        }
        String strC = c(id);
        h6.f provider = getProvider();
        DateTimeZone zone = strC != null ? provider.getZone(strC) : null;
        if (zone == null) {
            zone = provider.getZone(id);
        }
        if (zone != null) {
            return zone;
        }
        if (strC != null || (!id.startsWith("GMT+") && !id.startsWith("GMT-"))) {
            throw new IllegalArgumentException("The datetime zone id '" + id + "' is not recognised");
        }
        String strSubstring = id.substring(3);
        if (strSubstring.length() > 2 && (cCharAt = strSubstring.charAt(1)) > '9' && Character.isDigit(cCharAt)) {
            strSubstring = a(strSubstring);
        }
        int iH = h(strSubstring);
        return ((long) iH) == 0 ? UTC : b(i(iH), iH);
    }

    private static h6.f g() {
        try {
            String property = System.getProperty("org.joda.time.DateTimeZone.Provider");
            if (property != null) {
                try {
                    Class<?> cls = Class.forName(property, false, DateTimeZone.class.getClassLoader());
                    if (h6.f.class.isAssignableFrom(cls)) {
                        return j((h6.f) cls.asSubclass(h6.f.class).getConstructor(new Class[0]).newInstance(new Object[0]));
                    }
                    throw new IllegalArgumentException("System property referred to class that does not implement " + h6.f.class);
                } catch (Exception e7) {
                    throw new RuntimeException(e7);
                }
            }
        } catch (SecurityException unused) {
        }
        try {
            String property2 = System.getProperty("org.joda.time.DateTimeZone.Folder");
            if (property2 != null) {
                try {
                    return j(new h6.h(new File(property2)));
                } catch (Exception e8) {
                    throw new RuntimeException(e8);
                }
            }
        } catch (SecurityException unused2) {
        }
        try {
            return j(new h6.h(DEFAULT_TZ_DATA_PATH));
        } catch (Exception e9) {
            e9.printStackTrace();
            return new h6.g();
        }
    }

    public static Set<String> getAvailableIDs() {
        return getProvider().getAvailableIDs();
    }

    public static DateTimeZone getDefault() {
        DateTimeZone dateTimeZoneForTimeZone = cDefault.get();
        if (dateTimeZoneForTimeZone != null) {
            return dateTimeZoneForTimeZone;
        }
        try {
            String property = System.getProperty("user.timezone");
            if (property != null) {
                dateTimeZoneForTimeZone = forID(property);
            }
        } catch (RuntimeException unused) {
        }
        if (dateTimeZoneForTimeZone == null) {
            try {
                dateTimeZoneForTimeZone = forTimeZone(TimeZone.getDefault());
            } catch (IllegalArgumentException unused2) {
            }
        }
        if (dateTimeZoneForTimeZone == null) {
            dateTimeZoneForTimeZone = UTC;
        }
        AtomicReference<DateTimeZone> atomicReference = cDefault;
        return !androidx.lifecycle.e.a(atomicReference, null, dateTimeZoneForTimeZone) ? atomicReference.get() : dateTimeZoneForTimeZone;
    }

    public static h6.e getNameProvider() {
        AtomicReference<h6.e> atomicReference = cNameProvider;
        h6.e eVar = atomicReference.get();
        if (eVar != null) {
            return eVar;
        }
        h6.e eVarF = f();
        return !androidx.lifecycle.e.a(atomicReference, null, eVarF) ? atomicReference.get() : eVarF;
    }

    public static h6.f getProvider() {
        AtomicReference<h6.f> atomicReference = cProvider;
        h6.f fVar = atomicReference.get();
        if (fVar != null) {
            return fVar;
        }
        h6.f fVarG = g();
        return !androidx.lifecycle.e.a(atomicReference, null, fVarG) ? atomicReference.get() : fVarG;
    }

    private static int h(String str) {
        return -((int) a.f59477b.d(str));
    }

    private static String i(int i7) {
        StringBuffer stringBuffer = new StringBuffer();
        if (i7 >= 0) {
            stringBuffer.append('+');
        } else {
            stringBuffer.append('-');
            i7 = -i7;
        }
        int i8 = i7 / TimeConstants.HOUR;
        org.joda.time.format.i.b(stringBuffer, i8, 2);
        int i9 = i7 - (i8 * TimeConstants.HOUR);
        int i10 = i9 / 60000;
        stringBuffer.append(':');
        org.joda.time.format.i.b(stringBuffer, i10, 2);
        int i11 = i9 - (i10 * 60000);
        if (i11 == 0) {
            return stringBuffer.toString();
        }
        int i12 = i11 / 1000;
        stringBuffer.append(':');
        org.joda.time.format.i.b(stringBuffer, i12, 2);
        int i13 = i11 - (i12 * 1000);
        if (i13 == 0) {
            return stringBuffer.toString();
        }
        stringBuffer.append('.');
        org.joda.time.format.i.b(stringBuffer, i13, 3);
        return stringBuffer.toString();
    }

    private static h6.f j(h6.f fVar) {
        Set availableIDs = fVar.getAvailableIDs();
        if (availableIDs == null || availableIDs.size() == 0) {
            throw new IllegalArgumentException("The provider doesn't have any available ids");
        }
        if (!availableIDs.contains("UTC")) {
            throw new IllegalArgumentException("The provider doesn't support UTC");
        }
        if (UTC.equals(fVar.getZone("UTC"))) {
            return fVar;
        }
        throw new IllegalArgumentException("Invalid UTC zone provided");
    }

    public static void setDefault(DateTimeZone dateTimeZone) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new l("DateTimeZone.setDefault"));
        }
        if (dateTimeZone == null) {
            throw new IllegalArgumentException("The datetime zone must not be null");
        }
        cDefault.set(dateTimeZone);
    }

    public static void setNameProvider(h6.e eVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new l("DateTimeZone.setNameProvider"));
        }
        if (eVar == null) {
            eVar = f();
        }
        cNameProvider.set(eVar);
    }

    public static void setProvider(h6.f fVar) throws SecurityException {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkPermission(new l("DateTimeZone.setProvider"));
        }
        if (fVar == null) {
            fVar = g();
        } else {
            j(fVar);
        }
        cProvider.set(fVar);
    }

    public long adjustOffset(long j7, boolean z6) {
        long j8 = j7 - 10800000;
        long offset = getOffset(j8);
        long offset2 = getOffset(10800000 + j7);
        if (offset <= offset2) {
            return j7;
        }
        long j9 = offset - offset2;
        long jNextTransition = nextTransition(j8);
        long j10 = jNextTransition - j9;
        long j11 = jNextTransition + j9;
        if (j7 < j10 || j7 >= j11) {
            return j7;
        }
        if (j7 - j10 >= j9) {
            return z6 ? j7 : j7 - j9;
        }
        return z6 ? j7 + j9 : j7;
    }

    public long convertLocalToUTC(long j7, boolean z6, long j8) {
        int offset = getOffset(j8);
        long j9 = j7 - ((long) offset);
        return getOffset(j9) == offset ? j9 : convertLocalToUTC(j7, z6);
    }

    public long convertUTCToLocal(long j7) {
        long offset = getOffset(j7);
        long j8 = j7 + offset;
        if ((j7 ^ j8) >= 0 || (j7 ^ offset) < 0) {
            return j8;
        }
        throw new ArithmeticException("Adding time zone offset caused overflow");
    }

    public abstract boolean equals(Object obj);

    @ToString
    public final String getID() {
        return this.iID;
    }

    public long getMillisKeepLocal(DateTimeZone dateTimeZone, long j7) {
        if (dateTimeZone == null) {
            dateTimeZone = getDefault();
        }
        DateTimeZone dateTimeZone2 = dateTimeZone;
        return dateTimeZone2 == this ? j7 : dateTimeZone2.convertLocalToUTC(convertUTCToLocal(j7), false, j7);
    }

    public final String getName(long j7) {
        return getName(j7, null);
    }

    public abstract String getNameKey(long j7);

    public abstract int getOffset(long j7);

    public final int getOffset(p pVar) {
        return pVar == null ? getOffset(e.b()) : getOffset(pVar.G());
    }

    public int getOffsetFromLocal(long j7) {
        int offset = getOffset(j7);
        long j8 = j7 - ((long) offset);
        int offset2 = getOffset(j8);
        if (offset != offset2) {
            if (offset - offset2 < 0) {
                long jNextTransition = nextTransition(j8);
                if (jNextTransition == j8) {
                    jNextTransition = Long.MAX_VALUE;
                }
                long j9 = j7 - ((long) offset2);
                long jNextTransition2 = nextTransition(j9);
                if (jNextTransition != (jNextTransition2 != j9 ? jNextTransition2 : Long.MAX_VALUE)) {
                    return offset;
                }
            }
        } else if (offset >= 0) {
            long jPreviousTransition = previousTransition(j8);
            if (jPreviousTransition < j8) {
                int offset3 = getOffset(jPreviousTransition);
                if (j8 - jPreviousTransition <= offset3 - offset) {
                    return offset3;
                }
            }
        }
        return offset2;
    }

    public final String getShortName(long j7) {
        return getShortName(j7, null);
    }

    public abstract int getStandardOffset(long j7);

    public int hashCode() {
        return getID().hashCode() + 57;
    }

    public abstract boolean isFixed();

    public boolean isLocalDateTimeGap(m mVar) {
        if (isFixed()) {
            return false;
        }
        throw null;
    }

    public boolean isStandardOffset(long j7) {
        return getOffset(j7) == getStandardOffset(j7);
    }

    public abstract long nextTransition(long j7);

    public abstract long previousTransition(long j7);

    public String toString() {
        return getID();
    }

    public TimeZone toTimeZone() {
        return DesugarTimeZone.getTimeZone(this.iID);
    }

    protected Object writeReplace() throws ObjectStreamException {
        return new Stub(this.iID);
    }

    public String getName(long j7, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j7);
        if (nameKey == null) {
            return this.iID;
        }
        h6.e nameProvider = getNameProvider();
        String strD = nameProvider instanceof h6.c ? ((h6.c) nameProvider).d(locale, this.iID, nameKey, isStandardOffset(j7)) : nameProvider.b(locale, this.iID, nameKey);
        return strD != null ? strD : i(getOffset(j7));
    }

    public String getShortName(long j7, Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        String nameKey = getNameKey(j7);
        if (nameKey == null) {
            return this.iID;
        }
        h6.e nameProvider = getNameProvider();
        String strG = nameProvider instanceof h6.c ? ((h6.c) nameProvider).g(locale, this.iID, nameKey, isStandardOffset(j7)) : nameProvider.a(locale, this.iID, nameKey);
        return strG != null ? strG : i(getOffset(j7));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    public long convertLocalToUTC(long j7, boolean z6) {
        int offset = getOffset(j7);
        long j8 = j7 - ((long) offset);
        int offset2 = getOffset(j8);
        if (offset == offset2 || (!z6 && offset >= 0)) {
            offset = offset2;
        } else {
            long jNextTransition = nextTransition(j8);
            if (jNextTransition == j8) {
                jNextTransition = Long.MAX_VALUE;
            }
            long j9 = j7 - ((long) offset2);
            long jNextTransition2 = nextTransition(j9);
            if (jNextTransition == (jNextTransition2 != j9 ? jNextTransition2 : Long.MAX_VALUE)) {
                offset = offset2;
            } else if (z6) {
                throw new j(j7, getID());
            }
        }
        long j10 = offset;
        long j11 = j7 - j10;
        if ((j7 ^ j11) >= 0 || (j7 ^ j10) >= 0) {
            return j11;
        }
        throw new ArithmeticException("Subtracting time zone offset caused overflow");
    }
}
