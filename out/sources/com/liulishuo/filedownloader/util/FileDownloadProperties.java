package com.liulishuo.filedownloader.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadProperties {
    private static final String FALSE_STRING = "false";
    private static final String KEY_BROADCAST_COMPLETED = "broadcast.completed";
    private static final String KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT = "download.max-network-thread-count";
    private static final String KEY_DOWNLOAD_MIN_PROGRESS_STEP = "download.min-progress-step";
    private static final String KEY_DOWNLOAD_MIN_PROGRESS_TIME = "download.min-progress-time";
    private static final String KEY_FILE_NON_PRE_ALLOCATION = "file.non-pre-allocation";
    private static final String KEY_HTTP_LENIENT = "http.lenient";
    private static final String KEY_PROCESS_NON_SEPARATE = "process.non-separate";
    private static final String KEY_TRIAL_CONNECTION_HEAD_METHOD = "download.trial-connection-head-method";
    private static final String TRUE_STRING = "true";
    public final boolean broadcastCompleted;
    public final int downloadMaxNetworkThreadCount;
    public final int downloadMinProgressStep;
    public final long downloadMinProgressTime;
    public final boolean fileNonPreAllocation;
    public final boolean httpLenient;
    public final boolean processNonSeparate;
    public final boolean trialConnectionHeadMethod;

    public static class HolderClass {
        private static final FileDownloadProperties INSTANCE = new FileDownloadProperties();
    }

    public static FileDownloadProperties getImpl() {
        return HolderClass.INSTANCE;
    }

    public static int getValidNetworkThreadCount(int i7) {
        if (i7 > 12) {
            FileDownloadLog.w(FileDownloadProperties.class, "require the count of network thread  is %d, what is more than the max valid count(%d), so adjust to %d auto", Integer.valueOf(i7), 12, 12);
            return 12;
        }
        if (i7 >= 1) {
            return i7;
        }
        FileDownloadLog.w(FileDownloadProperties.class, "require the count of network thread  is %d, what is less than the min valid count(%d), so adjust to %d auto", Integer.valueOf(i7), 1, 1);
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:114:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01da  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:135:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd A[Catch: all -> 0x0063, TryCatch #2 {all -> 0x0063, blocks: (B:7:0x0030, B:8:0x0037, B:9:0x003b, B:10:0x0041, B:11:0x0047, B:12:0x004d, B:13:0x0051, B:14:0x0055, B:50:0x00b9, B:52:0x00bd, B:54:0x00c1, B:56:0x00cf), top: B:139:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c1 A[Catch: all -> 0x0063, TryCatch #2 {all -> 0x0063, blocks: (B:7:0x0030, B:8:0x0037, B:9:0x003b, B:10:0x0041, B:11:0x0047, B:12:0x004d, B:13:0x0051, B:14:0x0055, B:50:0x00b9, B:52:0x00bd, B:54:0x00c1, B:56:0x00cf), top: B:139:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cf A[Catch: all -> 0x0063, TRY_LEAVE, TryCatch #2 {all -> 0x0063, blocks: (B:7:0x0030, B:8:0x0037, B:9:0x003b, B:10:0x0041, B:11:0x0047, B:12:0x004d, B:13:0x0051, B:14:0x0055, B:50:0x00b9, B:52:0x00bd, B:54:0x00c1, B:56:0x00cf), top: B:139:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x0146  */
    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    /* JADX WARN: Code duplicated, block: B:89:0x016c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x0181  */
    /* JADX WARN: Code duplicated, block: B:94:0x0186  */
    /* JADX WARN: Code duplicated, block: B:96:0x018c  */
    private FileDownloadProperties() throws Throwable {
        Throwable th;
        InputStream inputStream;
        String property;
        InputStream inputStreamOpen;
        String property2;
        String property3;
        String property4;
        String property5;
        String property6;
        String property7;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String property8;
        int i7;
        String str7;
        if (FileDownloadHelper.getAppContext() == null) {
            throw new IllegalStateException("Please invoke the 'FileDownloader#setup' before using FileDownloader. If you want to register some components on FileDownloader please invoke the 'FileDownloader#setupOnApplicationOnCreate' on the 'Application#onCreate' first.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Properties properties = new Properties();
        try {
            inputStreamOpen = FileDownloadHelper.getAppContext().getAssets().open("filedownloader.properties");
            if (inputStreamOpen != null) {
                try {
                    try {
                        properties.load(inputStreamOpen);
                        property2 = properties.getProperty(KEY_HTTP_LENIENT);
                        try {
                            property3 = properties.getProperty(KEY_PROCESS_NON_SEPARATE);
                            try {
                                property4 = properties.getProperty(KEY_DOWNLOAD_MIN_PROGRESS_STEP);
                                try {
                                    property = properties.getProperty(KEY_DOWNLOAD_MIN_PROGRESS_TIME);
                                    try {
                                        property7 = properties.getProperty(KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT);
                                        try {
                                            property5 = properties.getProperty(KEY_FILE_NON_PRE_ALLOCATION);
                                            try {
                                                property6 = properties.getProperty(KEY_BROADCAST_COMPLETED);
                                                try {
                                                    str7 = property3;
                                                    property8 = properties.getProperty(KEY_TRIAL_CONNECTION_HEAD_METHOD);
                                                    str5 = property7;
                                                    str6 = property;
                                                    str = property2;
                                                } catch (IOException e7) {
                                                    e = e7;
                                                    property7 = property7;
                                                    if (e instanceof FileNotFoundException) {
                                                        e.printStackTrace();
                                                    } else if (FileDownloadLog.NEED_LOG) {
                                                        FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                                                    }
                                                    if (inputStreamOpen != null) {
                                                        try {
                                                            inputStreamOpen.close();
                                                        } catch (IOException e8) {
                                                            e8.printStackTrace();
                                                        }
                                                    }
                                                    str = property2;
                                                    str2 = property3;
                                                    str3 = property5;
                                                    str4 = property6;
                                                    str5 = property7;
                                                    str6 = property;
                                                    property8 = null;
                                                }
                                            } catch (IOException e9) {
                                                e = e9;
                                                property6 = null;
                                                if (e instanceof FileNotFoundException) {
                                                    e.printStackTrace();
                                                } else if (FileDownloadLog.NEED_LOG) {
                                                    FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                                                }
                                                if (inputStreamOpen != null) {
                                                    inputStreamOpen.close();
                                                }
                                                str = property2;
                                                str2 = property3;
                                                str3 = property5;
                                                str4 = property6;
                                                str5 = property7;
                                                str6 = property;
                                                property8 = null;
                                                if (str == null) {
                                                    if (str.equals(TRUE_STRING)) {
                                                    }
                                                    this.httpLenient = str.equals(TRUE_STRING);
                                                } else {
                                                    this.httpLenient = false;
                                                }
                                                if (str2 == null) {
                                                    if (str2.equals(TRUE_STRING)) {
                                                    }
                                                    this.processNonSeparate = str2.equals(TRUE_STRING);
                                                    i7 = 0;
                                                } else {
                                                    i7 = 0;
                                                    this.processNonSeparate = false;
                                                }
                                                if (property4 != null) {
                                                    this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
                                                } else {
                                                    this.downloadMinProgressStep = 65536;
                                                }
                                                if (str6 != null) {
                                                    this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
                                                } else {
                                                    this.downloadMinProgressTime = 2000L;
                                                }
                                                if (str5 != null) {
                                                    this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
                                                } else {
                                                    this.downloadMaxNetworkThreadCount = 3;
                                                }
                                                if (str3 == null) {
                                                    if (str3.equals(TRUE_STRING)) {
                                                    }
                                                    this.fileNonPreAllocation = str3.equals(TRUE_STRING);
                                                } else {
                                                    this.fileNonPreAllocation = false;
                                                }
                                                if (str4 == null) {
                                                    if (str4.equals(TRUE_STRING)) {
                                                    }
                                                    this.broadcastCompleted = str4.equals(TRUE_STRING);
                                                } else {
                                                    this.broadcastCompleted = false;
                                                }
                                                if (property8 == null) {
                                                    if (property8.equals(TRUE_STRING)) {
                                                    }
                                                    this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
                                                } else {
                                                    this.trialConnectionHeadMethod = false;
                                                }
                                                if (FileDownloadLog.NEED_LOG) {
                                                    FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
                                                }
                                            }
                                        } catch (IOException e10) {
                                            e = e10;
                                            property5 = null;
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        property5 = null;
                                        property6 = null;
                                        property7 = null;
                                        if (e instanceof FileNotFoundException) {
                                            e.printStackTrace();
                                        } else if (FileDownloadLog.NEED_LOG) {
                                            FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                                        }
                                        if (inputStreamOpen != null) {
                                            inputStreamOpen.close();
                                        }
                                        str = property2;
                                        str2 = property3;
                                        str3 = property5;
                                        str4 = property6;
                                        str5 = property7;
                                        str6 = property;
                                        property8 = null;
                                        if (str == null) {
                                            if (str.equals(TRUE_STRING)) {
                                            }
                                            this.httpLenient = str.equals(TRUE_STRING);
                                        } else {
                                            this.httpLenient = false;
                                        }
                                        if (str2 == null) {
                                            if (str2.equals(TRUE_STRING)) {
                                            }
                                            this.processNonSeparate = str2.equals(TRUE_STRING);
                                            i7 = 0;
                                        } else {
                                            i7 = 0;
                                            this.processNonSeparate = false;
                                        }
                                        if (property4 != null) {
                                            this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
                                        } else {
                                            this.downloadMinProgressStep = 65536;
                                        }
                                        if (str6 != null) {
                                            this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
                                        } else {
                                            this.downloadMinProgressTime = 2000L;
                                        }
                                        if (str5 != null) {
                                            this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
                                        } else {
                                            this.downloadMaxNetworkThreadCount = 3;
                                        }
                                        if (str3 == null) {
                                            if (str3.equals(TRUE_STRING)) {
                                            }
                                            this.fileNonPreAllocation = str3.equals(TRUE_STRING);
                                        } else {
                                            this.fileNonPreAllocation = false;
                                        }
                                        if (str4 == null) {
                                            if (str4.equals(TRUE_STRING)) {
                                            }
                                            this.broadcastCompleted = str4.equals(TRUE_STRING);
                                        } else {
                                            this.broadcastCompleted = false;
                                        }
                                        if (property8 == null) {
                                            if (property8.equals(TRUE_STRING)) {
                                            }
                                            this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
                                        } else {
                                            this.trialConnectionHeadMethod = false;
                                        }
                                        if (FileDownloadLog.NEED_LOG) {
                                            FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
                                        }
                                    }
                                } catch (IOException e12) {
                                    e = e12;
                                    property = null;
                                }
                            } catch (IOException e13) {
                                e = e13;
                                property = null;
                                property4 = null;
                                property5 = null;
                                property6 = null;
                                property7 = null;
                                if (e instanceof FileNotFoundException) {
                                    e.printStackTrace();
                                } else if (FileDownloadLog.NEED_LOG) {
                                    FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                                }
                                if (inputStreamOpen != null) {
                                    inputStreamOpen.close();
                                }
                                str = property2;
                                str2 = property3;
                                str3 = property5;
                                str4 = property6;
                                str5 = property7;
                                str6 = property;
                                property8 = null;
                                if (str == null) {
                                    if (str.equals(TRUE_STRING)) {
                                    }
                                    this.httpLenient = str.equals(TRUE_STRING);
                                } else {
                                    this.httpLenient = false;
                                }
                                if (str2 == null) {
                                    if (str2.equals(TRUE_STRING)) {
                                    }
                                    this.processNonSeparate = str2.equals(TRUE_STRING);
                                    i7 = 0;
                                } else {
                                    i7 = 0;
                                    this.processNonSeparate = false;
                                }
                                if (property4 != null) {
                                    this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
                                } else {
                                    this.downloadMinProgressStep = 65536;
                                }
                                if (str6 != null) {
                                    this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
                                } else {
                                    this.downloadMinProgressTime = 2000L;
                                }
                                if (str5 != null) {
                                    this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
                                } else {
                                    this.downloadMaxNetworkThreadCount = 3;
                                }
                                if (str3 == null) {
                                    if (str3.equals(TRUE_STRING)) {
                                    }
                                    this.fileNonPreAllocation = str3.equals(TRUE_STRING);
                                } else {
                                    this.fileNonPreAllocation = false;
                                }
                                if (str4 == null) {
                                    if (str4.equals(TRUE_STRING)) {
                                    }
                                    this.broadcastCompleted = str4.equals(TRUE_STRING);
                                } else {
                                    this.broadcastCompleted = false;
                                }
                                if (property8 == null) {
                                    if (property8.equals(TRUE_STRING)) {
                                    }
                                    this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
                                } else {
                                    this.trialConnectionHeadMethod = false;
                                }
                                if (FileDownloadLog.NEED_LOG) {
                                    FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
                                }
                            }
                        } catch (IOException e14) {
                            e = e14;
                            property = null;
                            property3 = null;
                            property4 = null;
                            property5 = null;
                            property6 = null;
                            property7 = null;
                            if (e instanceof FileNotFoundException) {
                                e.printStackTrace();
                            } else if (FileDownloadLog.NEED_LOG) {
                                FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                            }
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                            str = property2;
                            str2 = property3;
                            str3 = property5;
                            str4 = property6;
                            str5 = property7;
                            str6 = property;
                            property8 = null;
                            if (str == null) {
                                if (str.equals(TRUE_STRING)) {
                                }
                                this.httpLenient = str.equals(TRUE_STRING);
                            } else {
                                this.httpLenient = false;
                            }
                            if (str2 == null) {
                                if (str2.equals(TRUE_STRING)) {
                                }
                                this.processNonSeparate = str2.equals(TRUE_STRING);
                                i7 = 0;
                            } else {
                                i7 = 0;
                                this.processNonSeparate = false;
                            }
                            if (property4 != null) {
                                this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
                            } else {
                                this.downloadMinProgressStep = 65536;
                            }
                            if (str6 != null) {
                                this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
                            } else {
                                this.downloadMinProgressTime = 2000L;
                            }
                            if (str5 != null) {
                                this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
                            } else {
                                this.downloadMaxNetworkThreadCount = 3;
                            }
                            if (str3 == null) {
                                if (str3.equals(TRUE_STRING)) {
                                }
                                this.fileNonPreAllocation = str3.equals(TRUE_STRING);
                            } else {
                                this.fileNonPreAllocation = false;
                            }
                            if (str4 == null) {
                                if (str4.equals(TRUE_STRING)) {
                                }
                                this.broadcastCompleted = str4.equals(TRUE_STRING);
                            } else {
                                this.broadcastCompleted = false;
                            }
                            if (property8 == null) {
                                if (property8.equals(TRUE_STRING)) {
                                }
                                this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
                            } else {
                                this.trialConnectionHeadMethod = false;
                            }
                            if (FileDownloadLog.NEED_LOG) {
                                FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStreamOpen;
                        if (inputStream == null) {
                            throw th;
                        }
                        try {
                            inputStream.close();
                            throw th;
                        } catch (IOException e15) {
                            e15.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e16) {
                    e = e16;
                    property = null;
                    property2 = null;
                    property3 = null;
                    property4 = null;
                    property5 = null;
                    property6 = null;
                    property7 = null;
                    if (e instanceof FileNotFoundException) {
                        e.printStackTrace();
                    } else if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(FileDownloadProperties.class, "not found filedownloader.properties", new Object[0]);
                    }
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    str = property2;
                    str2 = property3;
                    str3 = property5;
                    str4 = property6;
                    str5 = property7;
                    str6 = property;
                    property8 = null;
                    if (str == null) {
                        if (str.equals(TRUE_STRING)) {
                        }
                        this.httpLenient = str.equals(TRUE_STRING);
                    } else {
                        this.httpLenient = false;
                    }
                    if (str2 == null) {
                        if (str2.equals(TRUE_STRING)) {
                        }
                        this.processNonSeparate = str2.equals(TRUE_STRING);
                        i7 = 0;
                    } else {
                        i7 = 0;
                        this.processNonSeparate = false;
                    }
                    if (property4 != null) {
                        this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
                    } else {
                        this.downloadMinProgressStep = 65536;
                    }
                    if (str6 != null) {
                        this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
                    } else {
                        this.downloadMinProgressTime = 2000L;
                    }
                    if (str5 != null) {
                        this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
                    } else {
                        this.downloadMaxNetworkThreadCount = 3;
                    }
                    if (str3 == null) {
                        if (str3.equals(TRUE_STRING)) {
                        }
                        this.fileNonPreAllocation = str3.equals(TRUE_STRING);
                    } else {
                        this.fileNonPreAllocation = false;
                    }
                    if (str4 == null) {
                        if (str4.equals(TRUE_STRING)) {
                        }
                        this.broadcastCompleted = str4.equals(TRUE_STRING);
                    } else {
                        this.broadcastCompleted = false;
                    }
                    if (property8 == null) {
                        if (property8.equals(TRUE_STRING)) {
                        }
                        this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
                    } else {
                        this.trialConnectionHeadMethod = false;
                    }
                    if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
                    }
                }
            } else {
                str6 = null;
                str = null;
                str5 = null;
                property8 = null;
                property4 = null;
                str7 = null;
                property5 = null;
                property6 = null;
            }
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e17) {
                    e17.printStackTrace();
                }
            }
            str2 = str7;
            str3 = property5;
            str4 = property6;
        } catch (IOException e18) {
            e = e18;
            property = null;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        if (str == null) {
            this.httpLenient = false;
        } else {
            if (str.equals(TRUE_STRING) && !str.equals("false")) {
                throw new IllegalStateException(FileDownloadUtils.formatString("the value of '%s' must be '%s' or '%s'", KEY_HTTP_LENIENT, TRUE_STRING, "false"));
            }
            this.httpLenient = str.equals(TRUE_STRING);
        }
        if (str2 == null) {
            i7 = 0;
            this.processNonSeparate = false;
        } else {
            if (str2.equals(TRUE_STRING) && !str2.equals("false")) {
                throw new IllegalStateException(FileDownloadUtils.formatString("the value of '%s' must be '%s' or '%s'", KEY_PROCESS_NON_SEPARATE, TRUE_STRING, "false"));
            }
            this.processNonSeparate = str2.equals(TRUE_STRING);
            i7 = 0;
        }
        if (property4 != null) {
            this.downloadMinProgressStep = Math.max(i7, Integer.valueOf(property4).intValue());
        } else {
            this.downloadMinProgressStep = 65536;
        }
        if (str6 != null) {
            this.downloadMinProgressTime = Math.max(0L, Long.valueOf(str6).longValue());
        } else {
            this.downloadMinProgressTime = 2000L;
        }
        if (str5 != null) {
            this.downloadMaxNetworkThreadCount = getValidNetworkThreadCount(Integer.valueOf(str5).intValue());
        } else {
            this.downloadMaxNetworkThreadCount = 3;
        }
        if (str3 == null) {
            this.fileNonPreAllocation = false;
        } else {
            if (str3.equals(TRUE_STRING) && !str3.equals("false")) {
                throw new IllegalStateException(FileDownloadUtils.formatString("the value of '%s' must be '%s' or '%s'", KEY_FILE_NON_PRE_ALLOCATION, TRUE_STRING, "false"));
            }
            this.fileNonPreAllocation = str3.equals(TRUE_STRING);
        }
        if (str4 == null) {
            this.broadcastCompleted = false;
        } else {
            if (str4.equals(TRUE_STRING) && !str4.equals("false")) {
                throw new IllegalStateException(FileDownloadUtils.formatString("the value of '%s' must be '%s' or '%s'", KEY_BROADCAST_COMPLETED, TRUE_STRING, "false"));
            }
            this.broadcastCompleted = str4.equals(TRUE_STRING);
        }
        if (property8 == null) {
            this.trialConnectionHeadMethod = false;
        } else {
            if (property8.equals(TRUE_STRING) && !property8.equals("false")) {
                throw new IllegalStateException(FileDownloadUtils.formatString("the value of '%s' must be '%s' or '%s'", KEY_TRIAL_CONNECTION_HEAD_METHOD, TRUE_STRING, "false"));
            }
            this.trialConnectionHeadMethod = property8.equals(TRUE_STRING);
        }
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.i(FileDownloadProperties.class, "init properties %d\n load properties: %s=%B; %s=%B; %s=%d; %s=%d; %s=%d; %s=%B; %s=%B; %s=%B", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), KEY_HTTP_LENIENT, Boolean.valueOf(this.httpLenient), KEY_PROCESS_NON_SEPARATE, Boolean.valueOf(this.processNonSeparate), KEY_DOWNLOAD_MIN_PROGRESS_STEP, Integer.valueOf(this.downloadMinProgressStep), KEY_DOWNLOAD_MIN_PROGRESS_TIME, Long.valueOf(this.downloadMinProgressTime), KEY_DOWNLOAD_MAX_NETWORK_THREAD_COUNT, Integer.valueOf(this.downloadMaxNetworkThreadCount), KEY_FILE_NON_PRE_ALLOCATION, Boolean.valueOf(this.fileNonPreAllocation), KEY_BROADCAST_COMPLETED, Boolean.valueOf(this.broadcastCompleted), KEY_TRIAL_CONNECTION_HEAD_METHOD, Boolean.valueOf(this.trialConnectionHeadMethod));
        }
    }
}
