package com.google.android.libraries.geo.mapcore.renderer;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import androidx.tracing.Trace;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f4694a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f4695b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f4696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4697d;

    public bw(Runnable runnable) {
        this.f4696c = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[Catch: all -> 0x0103, SYNTHETIC, TryCatch #3 {, blocks: (B:4:0x0007, B:6:0x0010, B:61:0x00ff, B:97:0x0140, B:96:0x013d, B:98:0x0141, B:7:0x001c, B:9:0x0022, B:12:0x002d, B:14:0x0033, B:17:0x003f, B:19:0x004d, B:22:0x0057, B:33:0x008f, B:34:0x0092, B:38:0x009e, B:48:0x00af, B:47:0x00ac, B:55:0x00ec, B:56:0x00ef, B:59:0x00fa, B:74:0x011a, B:73:0x0117, B:90:0x0134, B:89:0x0131, B:21:0x0053, B:16:0x0039, B:92:0x0137), top: B:109:0x0007, inners: #5, #7 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[Catch: all -> 0x0103, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:4:0x0007, B:6:0x0010, B:61:0x00ff, B:97:0x0140, B:96:0x013d, B:98:0x0141, B:7:0x001c, B:9:0x0022, B:12:0x002d, B:14:0x0033, B:17:0x003f, B:19:0x004d, B:22:0x0057, B:33:0x008f, B:34:0x0092, B:38:0x009e, B:48:0x00af, B:47:0x00ac, B:55:0x00ec, B:56:0x00ef, B:59:0x00fa, B:74:0x011a, B:73:0x0117, B:90:0x0134, B:89:0x0131, B:21:0x0053, B:16:0x0039, B:92:0x0137), top: B:109:0x0007, inners: #5, #7 }] */
    public final synchronized void a(int i7, int i8) {
        ArrayList arrayList = this.f4694a;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            com.google.android.libraries.navigation.internal.aak.dp dpVar = (com.google.android.libraries.navigation.internal.aak.dp) arrayList.get(i9);
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.dispatchSnapshots");
            try {
                Bitmap bitmapB = dpVar.b();
                if (bitmapB == null) {
                    bitmapB = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                }
                if (bitmapB.getWidth() != i7 || bitmapB.getHeight() != i8) {
                    bitmapB = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                }
                int i10 = i7 * i8 * 4;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10);
                if (byteBufferAllocateDirect.capacity() < i10 || !byteBufferAllocateDirect.isDirect()) {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i10);
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.getSnapshotSync");
                try {
                    int width = bitmapB.getWidth();
                    int height = bitmapB.getHeight();
                    byteBufferAllocateDirect.clear();
                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.getSnapshotSync.glReadPixels");
                    try {
                        GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferAllocateDirect);
                        if (dVarB3 != null) {
                            Trace.endSection();
                        }
                        if (GLES20.glGetError() != 0) {
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                            com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.dispatchSnapshots.nullListener");
                            try {
                                dpVar.a(null);
                                if (dVarB4 != null) {
                                    Trace.endSection();
                                }
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                if (dVarB4 == null) {
                                    throw th;
                                }
                                try {
                                    Trace.endSection();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        } else {
                            byteBufferAllocateDirect.rewind();
                            IntBuffer intBufferAsIntBuffer = byteBufferAllocateDirect.asIntBuffer();
                            int[] iArr = new int[width];
                            int[] iArr2 = new int[width];
                            for (int i11 = 0; i11 < height / 2; i11++) {
                                int i12 = i11 * width;
                                int i13 = ((height - i11) - 1) * width;
                                intBufferAsIntBuffer.position(i12);
                                intBufferAsIntBuffer.get(iArr);
                                intBufferAsIntBuffer.position(i13);
                                intBufferAsIntBuffer.get(iArr2);
                                intBufferAsIntBuffer.position(i13);
                                intBufferAsIntBuffer.put(iArr);
                                intBufferAsIntBuffer.position(i12);
                                intBufferAsIntBuffer.put(iArr2);
                            }
                            bitmapB.copyPixelsFromBuffer(byteBufferAllocateDirect);
                            if (dVarB2 != null) {
                                Trace.endSection();
                            }
                            com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.dispatchSnapshots.completeListener");
                            try {
                                dpVar.a(bitmapB);
                                if (dVarB5 != null) {
                                    Trace.endSection();
                                }
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th3) {
                                if (dVarB5 == null) {
                                    throw th3;
                                }
                                try {
                                    Trace.endSection();
                                    throw th3;
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                    throw th3;
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        if (dVarB3 == null) {
                            throw th5;
                        }
                        try {
                            Trace.endSection();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                        if (dVarB != null) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th7) {
                            th.addSuppressed(th7);
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    if (dVarB2 == null) {
                        throw th8;
                    }
                    try {
                        Trace.endSection();
                        throw th8;
                    } catch (Throwable th9) {
                        th8.addSuppressed(th9);
                        throw th8;
                    }
                }
            } catch (Throwable th10) {
                if (dVarB != null) {
                    throw th10;
                }
                Trace.endSection();
                throw th10;
            }
            throw th;
        }
        this.f4694a.clear();
    }

    public final synchronized void b() {
        this.f4694a.addAll(this.f4695b);
        this.f4695b.clear();
    }

    public final synchronized void c(boolean z6) {
        try {
            this.f4697d = z6;
            if (z6) {
                ArrayList arrayList = this.f4694a;
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((com.google.android.libraries.navigation.internal.aak.dp) arrayList.get(i7)).a(null);
                }
                this.f4694a.clear();
                ArrayList arrayList2 = this.f4695b;
                int size2 = arrayList2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    ((com.google.android.libraries.navigation.internal.aak.dp) arrayList2.get(i8)).a(null);
                }
                this.f4695b.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(com.google.android.libraries.navigation.internal.aak.dp dpVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.getSnapshotAsync");
        try {
            if (this.f4697d) {
                dpVar.a(null);
            } else {
                this.f4695b.add(dpVar);
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("GlSnapshotter.getSnapshotAsync.requestRedraw");
                try {
                    this.f4696c.run();
                    if (dVarB2 != null) {
                        Trace.endSection();
                    }
                } catch (Throwable th) {
                    if (dVarB2 != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th3) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }
}
