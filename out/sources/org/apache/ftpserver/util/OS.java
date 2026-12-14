package org.apache.ftpserver.util;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class OS {
    private static final String FAMILY_DOS = "dos";
    private static final String FAMILY_MAC = "mac";
    private static final String FAMILY_NETWARE = "netware";
    private static final String FAMILY_OPENVMS = "openvms";
    private static final String FAMILY_OS_2 = "os/2";
    private static final String FAMILY_OS_400 = "os/400";
    private static final String FAMILY_TANDEM = "tandem";
    private static final String FAMILY_UNIX = "unix";
    private static final String FAMILY_WIN9X = "win9x";
    private static final String FAMILY_WINDOWS = "windows";
    private static final String FAMILY_Z_OS = "z/os";
    private static final String OS_ARCH;
    private static final String OS_NAME;
    private static final String OS_VERSION;
    private static final String PATH_SEP;

    static {
        String property = System.getProperty("os.name");
        Locale locale = Locale.US;
        OS_NAME = property.toLowerCase(locale);
        OS_ARCH = System.getProperty("os.arch").toLowerCase(locale);
        OS_VERSION = System.getProperty("os.version").toLowerCase(locale);
        PATH_SEP = System.getProperty("path.separator");
    }

    private OS() {
    }

    public static boolean isArch(String str) {
        return isOs(null, null, str, null);
    }

    private static boolean isFamily(String str) {
        return isOs(str, null, null, null);
    }

    public static boolean isFamilyDOS() {
        return isFamily(FAMILY_DOS);
    }

    public static boolean isFamilyMac() {
        return isFamily("mac");
    }

    public static boolean isFamilyNetware() {
        return isFamily(FAMILY_NETWARE);
    }

    public static boolean isFamilyOS2() {
        return isFamily(FAMILY_OS_2);
    }

    public static boolean isFamilyOS400() {
        return isFamily(FAMILY_OS_400);
    }

    public static boolean isFamilyOpenVms() {
        return isFamily(FAMILY_OPENVMS);
    }

    public static boolean isFamilyTandem() {
        return isFamily(FAMILY_TANDEM);
    }

    public static boolean isFamilyUnix() {
        return isFamily(FAMILY_UNIX);
    }

    public static boolean isFamilyWin9x() {
        return isFamily(FAMILY_WIN9X);
    }

    public static boolean isFamilyWindows() {
        return isFamily(FAMILY_WINDOWS);
    }

    public static boolean isFamilyZOS() {
        return isFamily(FAMILY_Z_OS);
    }

    public static boolean isName(String str) {
        return isOs(null, str, null, null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0138  */
    public static boolean isOs(String str, String str2, String str3, String str4) {
        boolean z6;
        if (str == null && str2 == null && str3 == null && str4 == null) {
            return false;
        }
        if (str == null) {
            z6 = true;
        } else if (str.equals(FAMILY_WINDOWS)) {
            if (OS_NAME.indexOf(FAMILY_WINDOWS) > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_OS_2)) {
            if (OS_NAME.indexOf(FAMILY_OS_2) > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_NETWARE)) {
            if (OS_NAME.indexOf(FAMILY_NETWARE) > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_DOS)) {
            if (!PATH_SEP.equals(";") || isFamily(FAMILY_NETWARE)) {
                z6 = false;
            } else {
                z6 = true;
            }
        } else if (str.equals("mac")) {
            if (OS_NAME.indexOf("mac") > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_TANDEM)) {
            if (OS_NAME.indexOf("nonstop_kernel") > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_UNIX)) {
            if (!PATH_SEP.equals(":") || isFamily(FAMILY_OPENVMS) || (isFamily("mac") && !OS_NAME.endsWith("x"))) {
                z6 = false;
            } else {
                z6 = true;
            }
        } else if (str.equals(FAMILY_WIN9X)) {
            if (isFamily(FAMILY_WINDOWS)) {
                String str5 = OS_NAME;
                if (str5.indexOf("95") >= 0 || str5.indexOf("98") >= 0 || str5.indexOf("me") >= 0 || str5.indexOf("ce") >= 0) {
                    z6 = true;
                }
            }
            z6 = false;
        } else if (str.equals(FAMILY_Z_OS)) {
            String str6 = OS_NAME;
            if (str6.indexOf(FAMILY_Z_OS) > -1 || str6.indexOf("os/390") > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else if (str.equals(FAMILY_OS_400)) {
            if (OS_NAME.indexOf(FAMILY_OS_400) > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            if (!str.equals(FAMILY_OPENVMS)) {
                throw new IllegalArgumentException("Don't know how to detect os family \"" + str + "\"");
            }
            if (OS_NAME.indexOf(FAMILY_OPENVMS) > -1) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6 && (str2 != null ? str2.equals(OS_NAME) : true) && (str3 != null ? str3.equals(OS_ARCH) : true) && (str4 != null ? str4.equals(OS_VERSION) : true);
    }

    public static boolean isVersion(String str) {
        return isOs(null, null, null, str);
    }
}
