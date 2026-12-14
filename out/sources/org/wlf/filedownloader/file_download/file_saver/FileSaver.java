package org.wlf.filedownloader.file_download.file_saver;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import org.wlf.filedownloader.base.FailException;
import org.wlf.filedownloader.base.FailReason;
import org.wlf.filedownloader.base.Stoppable;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.http_downloader.ContentLengthInputStream;
import org.wlf.filedownloader.util.MathUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
public class FileSaver implements Save, Stoppable {
    private static final int BUFFER_SIZE_WRITE_TO_FILE = 32768;
    private static final String TAG = "FileSaver";
    private long mFileTotalSize;
    private OnFileSaveListener mOnFileSaveListener;
    private String mSaveFilePath;
    private String mTempFilePath;
    private String mUrl;
    private int mBufferSizeWriteToFile = 32768;

    @NonNull
    private DownloadNoticeStrategy mDownloadNoticeStrategy = DownloadNoticeStrategy.NOTICE_AUTO;
    private boolean mIsStopped = false;
    private boolean mIsNotifyEnd = false;

    /* JADX INFO: renamed from: org.wlf.filedownloader.file_download.file_saver.FileSaver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$wlf$filedownloader$file_download$file_saver$DownloadNoticeStrategy;

        static {
            int[] iArr = new int[DownloadNoticeStrategy.values().length];
            $SwitchMap$org$wlf$filedownloader$file_download$file_saver$DownloadNoticeStrategy = iArr;
            try {
                iArr[DownloadNoticeStrategy.NOTICE_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$wlf$filedownloader$file_download$file_saver$DownloadNoticeStrategy[DownloadNoticeStrategy.NOTICE_BY_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$wlf$filedownloader$file_download$file_saver$DownloadNoticeStrategy[DownloadNoticeStrategy.NOTICE_BY_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class FileSaveException extends FailException {
        public static final String TYPE_RENAME_TEMP_FILE_ERROR = FileSaveException.class.getName() + "_TYPE_RENAME_TEMP_FILE_ERROR";
        public static final String TYPE_SAVER_HAS_BEEN_STOPPED = FileSaveException.class.getName() + "_TYPE_SAVER_HAS_BEEN_STOPPED";
        public static final String TYPE_TEMP_FILE_DOES_NOT_EXIST = FileSaveException.class.getName() + "_TYPE_TEMP_FILE_DOES_NOT_EXIST";
        public static final String TYPE_FILE_CAN_NOT_STORAGE = FileSaveException.class.getName() + "_TYPE_FILE_CAN_NOT_STORAGE";

        public FileSaveException(String str, String str2) {
            super(str, str2);
        }

        private void setTypeByOriginalClassInstanceType(@Nullable Throwable th) {
            if (th == null) {
                return;
            }
            boolean z6 = th instanceof IOException;
        }

        @Override // org.wlf.filedownloader.base.FailReason
        protected void onInitTypeWithThrowable(@Nullable Throwable th) {
            super.onInitTypeWithThrowable(th);
            if (isTypeInit() || th == null) {
                return;
            }
            if (!(th instanceof FailReason)) {
                setTypeByOriginalClassInstanceType(th);
            } else {
                setTypeByOriginalClassInstanceType(((FailReason) th).getOriginalCause());
                isTypeInit();
            }
        }

        public FileSaveException(Throwable th) {
            super(th);
        }
    }

    public interface OnFileSaveListener {
        void onSaveDataEnd(int i7, boolean z6);

        void onSaveDataStart();

        void onSavingData(int i7, long j7);
    }

    public FileSaver(String str, String str2, String str3, long j7) {
        this.mUrl = str;
        this.mTempFilePath = str2;
        this.mSaveFilePath = str3;
        this.mFileTotalSize = j7;
    }

    private void checkIsStop() throws FileSaveException {
        if (isStopped()) {
            String str = TAG;
            WLFLog.e(str, str + ".checkIsStop --stoped！");
            throw new FileSaveException("the file saver has been stopped,it can not handle data any more!", FileSaveException.TYPE_SAVER_HAS_BEEN_STOPPED);
        }
    }

    private void notifyEnd(int i7, boolean z6) {
        if (this.mIsNotifyEnd) {
            return;
        }
        OnFileSaveListener onFileSaveListener = this.mOnFileSaveListener;
        if (onFileSaveListener != null) {
            onFileSaveListener.onSaveDataEnd(i7, z6);
        }
        this.mIsNotifyEnd = true;
        WLFLog.i(TAG, "file-downloader-save save complete ：" + z6);
    }

    private boolean notifySaving(int i7, long j7) {
        OnFileSaveListener onFileSaveListener = this.mOnFileSaveListener;
        if (onFileSaveListener == null) {
            return false;
        }
        onFileSaveListener.onSavingData(i7, j7);
        WLFLog.i(TAG, "file-downloader-save saving，needNotifySize：" + i7 + "，needHandleSize：" + j7);
        return true;
    }

    private void notifyStart() {
        OnFileSaveListener onFileSaveListener = this.mOnFileSaveListener;
        if (onFileSaveListener != null) {
            onFileSaveListener.onSaveDataStart();
        }
        WLFLog.i(TAG, "file-downloader-save notifyStart");
    }

    @Override // org.wlf.filedownloader.base.Stoppable
    public boolean isStopped() {
        return this.mIsStopped;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0343 A[Catch: all -> 0x02ed, Exception -> 0x02f9, TRY_ENTER, TryCatch #25 {Exception -> 0x02f9, all -> 0x02ed, blocks: (B:90:0x02e7, B:97:0x0309, B:105:0x0343, B:106:0x036e), top: B:172:0x02e7 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0423 A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:145:0x041f, B:147:0x0423, B:148:0x0425, B:151:0x042d, B:152:0x0432), top: B:165:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:151:0x042d A[Catch: all -> 0x0426, TryCatch #1 {all -> 0x0426, blocks: (B:145:0x041f, B:147:0x0423, B:148:0x0425, B:151:0x042d, B:152:0x0432), top: B:165:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0442  */
    /* JADX WARN: Code duplicated, block: B:168:0x043d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0110 A[PHI: r1
  0x0110: PHI (r1v17 org.wlf.filedownloader.file_download.file_saver.FileSaver) = 
  (r1v28 org.wlf.filedownloader.file_download.file_saver.FileSaver)
  (r1v29 org.wlf.filedownloader.file_download.file_saver.FileSaver)
  (r1v30 org.wlf.filedownloader.file_download.file_saver.FileSaver)
  (r1v31 org.wlf.filedownloader.file_download.file_saver.FileSaver)
 binds: [B:53:0x020e, B:45:0x01ca, B:41:0x017d, B:28:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:97:0x0309 A[Catch: all -> 0x02ed, Exception -> 0x02f9, TRY_LEAVE, TryCatch #25 {Exception -> 0x02f9, all -> 0x02ed, blocks: (B:90:0x02e7, B:97:0x0309, B:105:0x0343, B:106:0x036e), top: B:172:0x02e7 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:105:0x0343, please report this as an issue */
    @Override // org.wlf.filedownloader.file_download.file_saver.Save
    public void saveData(@NonNull ContentLengthInputStream contentLengthInputStream, long j7) throws Throwable {
        Throwable th;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        FileSaver fileSaver;
        int i7;
        FileSaver fileSaver2;
        boolean z10;
        FileSaver fileSaver3;
        int i8;
        FileSaver fileSaver4;
        int i9;
        FileSaver fileSaver5;
        int i10;
        String str2;
        File file;
        long j8;
        boolean zRenameTo;
        int i11;
        FileSaver fileSaver6;
        int i12;
        FileSaver fileSaver7;
        long j9;
        FileSaver fileSaver8;
        FileSaver fileSaver9 = this;
        String str3 = ", path:";
        String str4 = ".saveData 3、save complete. exception:";
        String str5 = ",url:";
        String str6 = fileSaver9.mUrl;
        byte[] bArr = new byte[fileSaver9.mBufferSizeWriteToFile];
        RandomAccessFile randomAccessFile = null;
        absolutePath = null;
        String absolutePath = null;
        try {
            checkIsStop();
            WLF_FileUtil.createFileParentDir(fileSaver9.mTempFilePath);
            WLF_FileUtil.createFileParentDir(fileSaver9.mSaveFilePath);
            File file2 = new File(fileSaver9.mTempFilePath);
            File file3 = new File(fileSaver9.mSaveFilePath);
            long length = contentLengthInputStream.getLength();
            randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.seek(j7);
                absolutePath = file2.getAbsolutePath();
                try {
                    notifyStart();
                    String str7 = TAG;
                    WLFLog.d(str7, str7 + ".saveData 1. cache path " + file2.getAbsolutePath() + ",url:" + str6);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    SystemClock.elapsedRealtime();
                    long j10 = 0;
                    int i13 = 0;
                    FileSaver fileSaver10 = fileSaver9;
                    while (true) {
                        try {
                            absolutePath = absolutePath;
                            str5 = str5;
                            str3 = str3;
                            if (fileSaver10.mIsStopped) {
                                str2 = str4;
                                file = file3;
                                break;
                            }
                            try {
                                str2 = str4;
                                file = file3;
                                try {
                                    int i14 = contentLengthInputStream.read(bArr, 0, fileSaver10.mBufferSizeWriteToFile);
                                    if (i14 == -1) {
                                        break;
                                    }
                                    if (!file2.exists()) {
                                        throw new FileSaveException("temp file not exist!", FileSaveException.TYPE_TEMP_FILE_DOES_NOT_EXIST);
                                    }
                                    randomAccessFile.write(bArr, 0, i14);
                                    File file4 = file2;
                                    long j11 = j10 + ((long) i14);
                                    i13 += i14;
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    long j12 = jElapsedRealtime2 - jElapsedRealtime;
                                    byte[] bArr2 = bArr;
                                    int i15 = AnonymousClass1.$SwitchMap$org$wlf$filedownloader$file_download$file_saver$DownloadNoticeStrategy[fileSaver10.mDownloadNoticeStrategy.ordinal()];
                                    if (i15 == 1) {
                                        j9 = jElapsedRealtime;
                                        double d7 = length;
                                        long j13 = (long) (0.5d * d7);
                                        if (j12 >= DownloadNoticeStrategy.NOTICE_BY_TIME.getValue()) {
                                            String str8 = TAG;
                                            WLFLog.d(str8, str8 + ".saveData 2.1 writing cache, size:" + j11 + "，total:" + length + ", process: " + MathUtil.formatNumber((j11 / d7) * 100.0d) + "%,url:" + str6);
                                            boolean zNotifySaving = fileSaver10.notifySaving(i13, length);
                                            fileSaver8 = fileSaver10;
                                            fileSaver8 = fileSaver10;
                                            if (zNotifySaving) {
                                                jElapsedRealtime = jElapsedRealtime2;
                                                i13 = 0;
                                            } else {
                                                jElapsedRealtime = j9;
                                            }
                                        } else {
                                            if (i13 >= j13) {
                                                try {
                                                    String str9 = TAG;
                                                    WLFLog.d(str9, str9 + ".saveData 2.2 writing cache, size:" + j11 + "，total:" + length + ",process:" + MathUtil.formatNumber((j11 / d7) * 100.0d) + "%,url:" + str6);
                                                    FileSaver fileSaver11 = this;
                                                    boolean zNotifySaving2 = fileSaver11.notifySaving(i13, length);
                                                    fileSaver8 = fileSaver11;
                                                    if (zNotifySaving2) {
                                                        fileSaver8 = fileSaver11;
                                                        jElapsedRealtime = jElapsedRealtime2;
                                                        i13 = 0;
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    fileSaver10 = this;
                                                    str4 = str2;
                                                    fileSaver7 = fileSaver10;
                                                    i12 = i13;
                                                    z8 = false;
                                                    z9 = false;
                                                    fileSaver3 = fileSaver7;
                                                    z10 = i12;
                                                    try {
                                                        WLFLog.e(TAG, e);
                                                        try {
                                                            if (!(e instanceof FileSaveException)) {
                                                                throw new FileSaveException(e);
                                                            }
                                                            throw ((FileSaveException) e);
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            str = absolutePath;
                                                            randomAccessFile = randomAccessFile;
                                                            z6 = z9;
                                                            fileSaver2 = fileSaver3;
                                                            i7 = z10;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        str = absolutePath;
                                                        randomAccessFile = randomAccessFile;
                                                        z6 = z9;
                                                        fileSaver = fileSaver3;
                                                        z7 = z10;
                                                        z8 = true;
                                                        fileSaver2 = fileSaver;
                                                        i7 = z7;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    fileSaver10 = this;
                                                    th = th;
                                                    str4 = str2;
                                                    fileSaver6 = fileSaver10;
                                                    i11 = i13;
                                                    z6 = false;
                                                    fileSaver5 = fileSaver6;
                                                    i9 = i11;
                                                    z8 = true;
                                                    str = absolutePath;
                                                    fileSaver2 = fileSaver5;
                                                    i7 = i9;
                                                    if (randomAccessFile != null) {
                                                        try {
                                                            randomAccessFile.close();
                                                        } catch (IOException unused) {
                                                        }
                                                    }
                                                    if (!z8) {
                                                        fileSaver2.notifyEnd(i7, z6);
                                                    }
                                                    fileSaver2.mIsStopped = true;
                                                    String str10 = TAG;
                                                    WLFLog.d(str10, str10 + str4 + z8 + str3 + str + str5 + str6);
                                                    throw th;
                                                }
                                            } else {
                                                fileSaver8 = this;
                                            }
                                            jElapsedRealtime = j9;
                                        }
                                    } else if (i15 != 2) {
                                        if (i15 == 3 && j12 >= fileSaver10.mDownloadNoticeStrategy.getValue()) {
                                            String str11 = TAG;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(str11);
                                            sb.append(".saveData 2.4 writing cache, size:");
                                            sb.append(j11);
                                            sb.append(",total:");
                                            sb.append(length);
                                            sb.append(",process:");
                                            j9 = jElapsedRealtime;
                                            sb.append(MathUtil.formatNumber((j11 / length) * 100.0d));
                                            sb.append("%,url:");
                                            sb.append(str6);
                                            WLFLog.d(str11, sb.toString());
                                            boolean zNotifySaving3 = fileSaver10.notifySaving(i13, length);
                                            fileSaver8 = fileSaver10;
                                            fileSaver8 = fileSaver10;
                                            if (zNotifySaving3) {
                                                jElapsedRealtime = jElapsedRealtime2;
                                                i13 = 0;
                                            }
                                        } else {
                                            j9 = jElapsedRealtime;
                                            fileSaver8 = fileSaver10;
                                        }
                                        jElapsedRealtime = j9;
                                    } else {
                                        j9 = jElapsedRealtime;
                                        long j14 = i13;
                                        long value = fileSaver10.mDownloadNoticeStrategy.getValue();
                                        fileSaver8 = fileSaver10;
                                        if (j14 >= value) {
                                            String str12 = TAG;
                                            WLFLog.d(str12, str12 + ".saveData 2.3 writing cache, size:" + j11 + "，total:" + length + "，process:" + MathUtil.formatNumber((j11 / length) * 100.0d) + "%,url:" + str6);
                                            boolean zNotifySaving4 = fileSaver10.notifySaving(i13, length);
                                            fileSaver8 = fileSaver10;
                                            if (zNotifySaving4) {
                                                fileSaver8 = fileSaver10;
                                                jElapsedRealtime = jElapsedRealtime2;
                                                i13 = 0;
                                            }
                                        }
                                        jElapsedRealtime = j9;
                                    }
                                    absolutePath = absolutePath;
                                    j10 = j11;
                                    str5 = str5;
                                    str3 = str3;
                                    str4 = str2;
                                    file3 = file;
                                    file2 = file4;
                                    bArr = bArr2;
                                    fileSaver10 = fileSaver8;
                                    i13 = i13;
                                } catch (Exception e8) {
                                    e = e8;
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                fileSaver7 = fileSaver10;
                                i12 = i13;
                            } catch (Throwable th6) {
                                th = th6;
                                fileSaver6 = fileSaver10;
                                i11 = i13;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            str5 = str5;
                            z8 = false;
                            str3 = str3;
                            i10 = i13;
                        } catch (Throwable th7) {
                            th = th7;
                            str5 = str5;
                            absolutePath = absolutePath;
                            z8 = false;
                            str3 = str3;
                        }
                    }
                    long j15 = j10;
                    if (i13 > 0) {
                        String str13 = TAG;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str13);
                        sb2.append(".saveData 2.5 writing cache, size:");
                        sb2.append(j15);
                        sb2.append(",total:");
                        sb2.append(length);
                        sb2.append(",process:");
                        j8 = j15;
                        sb2.append(MathUtil.formatNumber((j15 / length) * 100.0d));
                        sb2.append("%,url:");
                        sb2.append(str6);
                        WLFLog.d(str13, sb2.toString());
                        boolean zNotifySaving5 = fileSaver10.notifySaving(i13, length);
                        i13 = i13;
                        if (zNotifySaving5) {
                            i13 = 0;
                        }
                    } else {
                        j8 = j15;
                        i13 = i13;
                    }
                    if (length == j8 && file2.length() == fileSaver10.mFileTotalSize) {
                        if (file.exists() && !file.delete()) {
                            throw new FileSaveException("delete old file:" + file.getAbsolutePath() + " failed!", FileSaveException.TYPE_FILE_CAN_NOT_STORAGE);
                        }
                        File file5 = file;
                        File file6 = file2;
                        zRenameTo = file6.renameTo(file5);
                        if (!zRenameTo) {
                            try {
                                zRenameTo = WLF_FileUtil.copyFile(file6, file5, true);
                                if (zRenameTo) {
                                    throw new FileSaveException("rename temp file:" + file6.getAbsolutePath() + " to save " + file5.getAbsolutePath() + " failed!", FileSaveException.TYPE_RENAME_TEMP_FILE_ERROR);
                                }
                                absolutePath = file5.getAbsolutePath();
                                try {
                                    String str14 = TAG;
                                    WLFLog.d(str14, str14 + ".saveData 3、save complete:" + file5.getAbsolutePath() + "，url：" + str6);
                                } catch (Exception e11) {
                                    e = e11;
                                    z9 = zRenameTo;
                                    str5 = str5;
                                    str3 = str3;
                                    str4 = str2;
                                    z8 = false;
                                    fileSaver3 = fileSaver10;
                                    z10 = i13;
                                    WLFLog.e(TAG, e);
                                    if (!(e instanceof FileSaveException)) {
                                        throw new FileSaveException(e);
                                    }
                                    throw ((FileSaveException) e);
                                } catch (Throwable th8) {
                                    th = th8;
                                    str = absolutePath;
                                    z6 = zRenameTo;
                                    randomAccessFile = randomAccessFile;
                                    str5 = str5;
                                    str3 = str3;
                                    str4 = str2;
                                    fileSaver = fileSaver10;
                                    z7 = i13;
                                    z8 = true;
                                    fileSaver2 = fileSaver;
                                    i7 = z7;
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (!z8) {
                                        fileSaver2.notifyEnd(i7, z6);
                                    }
                                    fileSaver2.mIsStopped = true;
                                    String str15 = TAG;
                                    WLFLog.d(str15, str15 + str4 + z8 + str3 + str + str5 + str6);
                                    throw th;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                absolutePath = absolutePath;
                                z9 = zRenameTo;
                                str5 = str5;
                                str3 = str3;
                                str4 = str2;
                                z8 = false;
                                fileSaver3 = fileSaver10;
                                z10 = i13;
                                WLFLog.e(TAG, e);
                                if (!(e instanceof FileSaveException)) {
                                    throw new FileSaveException(e);
                                }
                                throw ((FileSaveException) e);
                            } catch (Throwable th9) {
                                th = th9;
                                z6 = zRenameTo;
                                randomAccessFile = randomAccessFile;
                                str5 = str5;
                                str3 = str3;
                                str4 = str2;
                                fileSaver5 = fileSaver10;
                                i9 = i13;
                                z8 = true;
                                str = absolutePath;
                                fileSaver2 = fileSaver5;
                                i7 = i9;
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                if (!z8) {
                                    fileSaver2.notifyEnd(i7, z6);
                                }
                                fileSaver2.mIsStopped = true;
                                String str16 = TAG;
                                WLFLog.d(str16, str16 + str4 + z8 + str3 + str + str5 + str6);
                                throw th;
                            }
                        } else {
                            if (zRenameTo) {
                                throw new FileSaveException("rename temp file:" + file6.getAbsolutePath() + " to save " + file5.getAbsolutePath() + " failed!", FileSaveException.TYPE_RENAME_TEMP_FILE_ERROR);
                            }
                            absolutePath = file5.getAbsolutePath();
                            String str17 = TAG;
                            WLFLog.d(str17, str17 + ".saveData 3、save complete:" + file5.getAbsolutePath() + "，url：" + str6);
                        }
                        if (randomAccessFile != null) {
                            randomAccessFile.close();
                        }
                        if (!z8) {
                            fileSaver2.notifyEnd(i7, z6);
                        }
                        fileSaver2.mIsStopped = true;
                        String str18 = TAG;
                        WLFLog.d(str18, str18 + str4 + z8 + str3 + str + str5 + str6);
                        throw th;
                    }
                    try {
                        if (!fileSaver10.mIsStopped) {
                            str5 = str5;
                            str3 = str3;
                            str4 = str2;
                            z8 = false;
                            try {
                                throw new FileSaveException("saving data error!", FailReason.TYPE_UNKNOWN);
                            } catch (Exception e13) {
                                e = e13;
                                absolutePath = absolutePath;
                                i10 = i13;
                                z9 = z8;
                                fileSaver3 = fileSaver10;
                                z10 = i10;
                                WLFLog.e(TAG, e);
                                if (!(e instanceof FileSaveException)) {
                                    throw new FileSaveException(e);
                                }
                                throw ((FileSaveException) e);
                            } catch (Throwable th10) {
                                th = th10;
                                th = th;
                                z6 = z8;
                                fileSaver4 = fileSaver10;
                                i8 = i13;
                                randomAccessFile = randomAccessFile;
                                fileSaver5 = fileSaver4;
                                i9 = i8;
                                z8 = true;
                                str = absolutePath;
                                fileSaver2 = fileSaver5;
                                i7 = i9;
                                if (randomAccessFile != null) {
                                    randomAccessFile.close();
                                }
                                if (!z8) {
                                    fileSaver2.notifyEnd(i7, z6);
                                }
                                fileSaver2.mIsStopped = true;
                                String str19 = TAG;
                                WLFLog.d(str19, str19 + str4 + z8 + str3 + str + str5 + str6);
                                throw th;
                            }
                        }
                        absolutePath = absolutePath;
                        zRenameTo = false;
                    } catch (Exception e14) {
                        e = e14;
                        str5 = str5;
                        str3 = str3;
                        str4 = str2;
                        z8 = false;
                    } catch (Throwable th11) {
                        th = th11;
                        str5 = str5;
                        str3 = str3;
                        str4 = str2;
                        z8 = false;
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                    fileSaver10.notifyEnd(i13, zRenameTo);
                    fileSaver10.mIsStopped = true;
                    String str20 = TAG;
                    WLFLog.d(str20, str20 + str2 + false + str3 + absolutePath + str5 + str6);
                } catch (Exception e15) {
                    e = e15;
                    z8 = false;
                    boolean z11 = z8;
                    z9 = z11 ? 1 : 0;
                    fileSaver3 = fileSaver9;
                    z10 = z11;
                    WLFLog.e(TAG, e);
                    if (!(e instanceof FileSaveException)) {
                        throw new FileSaveException(e);
                    }
                    throw ((FileSaveException) e);
                } catch (Throwable th12) {
                    str5 = ",url:";
                    absolutePath = absolutePath;
                    str3 = ", path:";
                    th = th12;
                    z6 = false;
                    i8 = 0;
                    fileSaver4 = fileSaver9;
                }
            } catch (Exception e16) {
                e = e16;
            } catch (Throwable th13) {
                str5 = ",url:";
                str3 = ", path:";
                th = th13;
                str = null;
                z6 = false;
                z7 = false;
                randomAccessFile = randomAccessFile;
                fileSaver = fileSaver9;
            }
        } catch (Exception e17) {
            e = e17;
            str5 = ",url:";
            z8 = false;
            randomAccessFile = null;
        } catch (Throwable th14) {
            str5 = ",url:";
            str3 = ", path:";
            th = th14;
            str = null;
            z6 = false;
            z7 = false;
            fileSaver = fileSaver9;
        }
    }

    public void setOnFileSaveListener(OnFileSaveListener onFileSaveListener) {
        this.mOnFileSaveListener = onFileSaveListener;
    }

    @Override // org.wlf.filedownloader.base.Stoppable
    public void stop() {
        this.mIsStopped = true;
    }
}
