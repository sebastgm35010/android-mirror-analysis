package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class db extends dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected InputStream f46284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected OutputStream f46285b;

    protected db() {
        this.f46284a = null;
        this.f46285b = null;
    }

    @Override // com.umeng.analytics.pro.dd
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.dd
    public void b() throws de {
    }

    @Override // com.umeng.analytics.pro.dd
    public void c() {
        InputStream inputStream = this.f46284a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            this.f46284a = null;
        }
        OutputStream outputStream = this.f46285b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            this.f46285b = null;
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public void d() throws de {
        OutputStream outputStream = this.f46285b;
        if (outputStream == null) {
            throw new de(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public int a(byte[] bArr, int i7, int i8) throws de {
        InputStream inputStream = this.f46284a;
        if (inputStream == null) {
            throw new de(1, "Cannot read from null inputStream");
        }
        try {
            int i9 = inputStream.read(bArr, i7, i8);
            if (i9 >= 0) {
                return i9;
            }
            throw new de(4);
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    @Override // com.umeng.analytics.pro.dd
    public void b(byte[] bArr, int i7, int i8) throws de {
        OutputStream outputStream = this.f46285b;
        if (outputStream == null) {
            throw new de(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i7, i8);
        } catch (IOException e7) {
            throw new de(0, e7);
        }
    }

    public db(InputStream inputStream) {
        this.f46285b = null;
        this.f46284a = inputStream;
    }

    public db(OutputStream outputStream) {
        this.f46284a = null;
        this.f46285b = outputStream;
    }

    public db(InputStream inputStream, OutputStream outputStream) {
        this.f46284a = inputStream;
        this.f46285b = outputStream;
    }
}
