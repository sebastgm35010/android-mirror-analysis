package com.jaredrummler.android.processes.models;

import android.os.Parcel;
import android.os.Parcelable;
import j$.io.DesugarFile;
import j$.io.FileRetargetInterface;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;

/* JADX INFO: loaded from: classes5.dex */
public class ProcFile extends File implements Parcelable, FileRetargetInterface {
    public static final Parcelable.Creator<ProcFile> CREATOR = new Parcelable.Creator<ProcFile>() { // from class: com.jaredrummler.android.processes.models.ProcFile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProcFile createFromParcel(Parcel parcel) {
            return new ProcFile(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProcFile[] newArray(int i7) {
            return new ProcFile[i7];
        }
    };
    public final String content;

    protected ProcFile(String str) throws IOException {
        super(str);
        this.content = readFile(str);
    }

    static String readFile(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str));
            try {
                String str2 = "";
                for (String line = bufferedReader2.readLine(); line != null; line = bufferedReader2.readLine()) {
                    sb.append(str2);
                    sb.append(line);
                    str2 = "\n";
                }
                String string = sb.toString();
                try {
                    bufferedReader2.close();
                } catch (IOException unused) {
                }
                return string;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.io.File
    public long length() {
        return this.content.length();
    }

    @Override // java.io.File
    public /* synthetic */ Path toPath() {
        return j$.nio.file.Path.Wrapper.convert(toPath());
    }

    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(getAbsolutePath());
        parcel.writeString(this.content);
    }

    @Override // java.io.File, j$.io.FileRetargetInterface
    public /* synthetic */ j$.nio.file.Path toPath() {
        return DesugarFile.toPath(this);
    }

    protected ProcFile(Parcel parcel) {
        super(parcel.readString());
        this.content = parcel.readString();
    }
}
