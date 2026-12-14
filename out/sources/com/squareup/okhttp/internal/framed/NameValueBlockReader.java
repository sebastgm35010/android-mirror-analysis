package com.squareup.okhttp.internal.framed;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.f;
import okio.h;
import okio.i;
import okio.l;
import okio.o;
import okio.q;

/* JADX INFO: loaded from: classes7.dex */
class NameValueBlockReader {
    private int compressedLimit;
    private final o inflaterSource;
    private final h source;

    public NameValueBlockReader(h hVar) {
        o oVar = new o(new l(hVar) { // from class: com.squareup.okhttp.internal.framed.NameValueBlockReader.1
            @Override // okio.l, okio.d0
            public long read(f fVar, long j7) throws IOException {
                if (NameValueBlockReader.this.compressedLimit == 0) {
                    return -1L;
                }
                long j8 = super.read(fVar, Math.min(j7, NameValueBlockReader.this.compressedLimit));
                if (j8 == -1) {
                    return -1L;
                }
                NameValueBlockReader nameValueBlockReader = NameValueBlockReader.this;
                nameValueBlockReader.compressedLimit = (int) (((long) nameValueBlockReader.compressedLimit) - j8);
                return j8;
            }
        }, new Inflater() { // from class: com.squareup.okhttp.internal.framed.NameValueBlockReader.2
            @Override // java.util.zip.Inflater
            public int inflate(byte[] bArr, int i7, int i8) throws DataFormatException {
                int iInflate = super.inflate(bArr, i7, i8);
                if (iInflate != 0 || !needsDictionary()) {
                    return iInflate;
                }
                setDictionary(Spdy3.DICTIONARY);
                return super.inflate(bArr, i7, i8);
            }
        });
        this.inflaterSource = oVar;
        this.source = q.d(oVar);
    }

    private void doneReading() throws IOException {
        if (this.compressedLimit > 0) {
            this.inflaterSource.d();
            if (this.compressedLimit == 0) {
                return;
            }
            throw new IOException("compressedLimit > 0: " + this.compressedLimit);
        }
    }

    private i readByteString() throws IOException {
        return this.source.o(this.source.readInt());
    }

    public void close() throws IOException {
        this.source.close();
    }

    public List<Header> readNameValueBlock(int i7) throws IOException {
        this.compressedLimit += i7;
        int i8 = this.source.readInt();
        if (i8 < 0) {
            throw new IOException("numberOfPairs < 0: " + i8);
        }
        if (i8 > 1024) {
            throw new IOException("numberOfPairs > 1024: " + i8);
        }
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            i iVarS = readByteString().S();
            i byteString = readByteString();
            if (iVarS.Q() == 0) {
                throw new IOException("name.size == 0");
            }
            arrayList.add(new Header(iVarS, byteString));
        }
        doneReading();
        return arrayList;
    }
}
