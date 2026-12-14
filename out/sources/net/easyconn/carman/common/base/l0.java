package net.easyconn.carman.common.base;

import android.media.MediaCodec;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.utils.ByteUtils;
import net.easyconn.carman.utils.FileStorageManager;
import net.easyconn.carman.utils.FrameRecordUtil;
import net.easyconn.carman.utils.HardCodecUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
class l0 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WritableByteChannel f54343b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private f2.b f54344f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f54345g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f54346h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b f54347i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final AtomicBoolean f54348j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected final OutputStream f54349k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected final InputStream f54350l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private byte[] f54351m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    protected final o0 f54352n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final byte[] f54353o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private Protocol.ReqBase f54354p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f54355q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    protected final AtomicInteger f54356r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    protected final Object f54357s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f54358t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f54359u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private p0 f54360v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f54361w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private byte[] f54362x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final Hashtable f54341y0 = new Hashtable();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final Hashtable f54342z0 = new Hashtable();
    private static final Hashtable A0 = new Hashtable();
    private static final SimpleDateFormat B0 = new SimpleDateFormat("yyyy_MM_dd_HHmmssSSS", Locale.ENGLISH);

    l0(net.easyconn.carman.sdk_communication.b bVar) {
        super("RV-Data");
        this.f54345g0 = 0;
        this.f54346h0 = 0;
        this.f54348j0 = new AtomicBoolean(false);
        this.f54352n0 = o0.z();
        this.f54353o0 = new byte[4];
        this.f54355q0 = 0;
        this.f54356r0 = new AtomicInteger(0);
        this.f54357s0 = new Object();
        this.f54359u0 = -1;
        this.f54361w0 = 0;
        setPriority(10);
        Process.setThreadPriority(-2);
        this.f54347i0 = bVar;
        if (net.easyconn.carman.sdk_communication.h0.k(x.a()).m().M() == null && !net.easyconn.carman.sdk_communication.h0.k(x.a()).q()) {
            if (net.easyconn.carman.sdk_communication.b.m(bVar.c())) {
                bVar.r(5000);
            } else {
                bVar.r(9000);
            }
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(bVar.g());
        this.f54349k0 = bufferedOutputStream;
        this.f54350l0 = bVar.e();
        this.f54343b = Channels.newChannel(bufferedOutputStream);
        setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
        this.f54344f0 = f2.b.e();
    }

    private void A(j1 j1Var, Protocol.ReqConfigCapture reqConfigCapture) throws IOException {
        L.d("ServerDataExecute", "runAsNormalMode()");
        Integer numH = h();
        Protocol.ReqBase reqBase = new Protocol.ReqBase();
        int size = Protocol.ReqBase.size();
        byte[] byteArray = reqBase.toByteArray();
        byte[] bArr = null;
        while (!this.f54348j0.get() && this.f54352n0.B(numH.intValue()) != null) {
            j1Var.a();
            if (reqConfigCapture.getWantFps() == 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iN = this.f54347i0.n(byteArray, 0, size);
                j1Var.f54287c = numH.intValue();
                int i7 = this.f54355q0;
                this.f54355q0 = i7 + 1;
                j1Var.f54285a = i7;
                j1Var.f54286b = jCurrentTimeMillis;
                j1Var.f54290f = byteArray;
                j1Var.f54292h = System.currentTimeMillis() - jCurrentTimeMillis;
                if (iN == -2) {
                    boolean zN = net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n();
                    L.d("ServerDataExecute", "ServerDataExecuteThread status:SyncSocket.SOCKET_TIMEOUT " + this.f54346h0 + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", pxc connecting:" + zN);
                    if (!zN) {
                        L.panic("ServerDataExecute", null, "quit by timeout!");
                        j jVar = this.f54352n0.f54567l;
                        if (jVar != null) {
                            jVar.K(g1.TIMEOUT_DATA);
                            return;
                        }
                        return;
                    }
                } else {
                    if (iN != 0) {
                        L.panic("ServerDataExecute", null, "ServerDataExecuteThread status:" + iN);
                        return;
                    }
                    int cmdLength = reqBase.getCmdLength();
                    if (cmdLength > 0) {
                        if (bArr == null || bArr.length < cmdLength) {
                            bArr = new byte[cmdLength];
                        }
                        this.f54347i0.n(bArr, 0, cmdLength);
                    }
                    this.f54346h0 = 0;
                    if (reqBase.getCmdType() != 114) {
                        L.e("ServerDataExecute", "not support cmd [" + ByteUtils.join(",", byteArray) + "]");
                        this.f54347i0.p("ServerDataExecute", Protocol.RLY_UN_SUPPORT, null);
                        j jVar2 = this.f54352n0.f54567l;
                        if (jVar2 != null) {
                            jVar2.K(g1.UN_SUPPORT_COMMAND);
                            return;
                        }
                        return;
                    }
                    m(j1Var, reqConfigCapture);
                }
            } else {
                m(j1Var, reqConfigCapture);
                net.easyconn.carman.w.n(reqConfigCapture.getDisplayId()).b(j1Var);
            }
        }
    }

    private void B() {
        net.easyconn.carman.j.r(new Runnable() { // from class: net.easyconn.carman.common.base.k0
            @Override // java.lang.Runnable
            public final void run() {
                l0.s();
            }
        });
    }

    private void D(ByteBuffer byteBuffer, File file) throws Throwable {
        if (file == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                    try {
                        Channels.newChannel(fileOutputStream2).write(byteBuffer);
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                    } catch (Exception e7) {
                        e = e7;
                        fileOutputStream = fileOutputStream2;
                        L.e("ServerDataExecute", e);
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                }
            } catch (Exception e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String e(ByteBuffer byteBuffer, int i7) {
        int iMin = Math.min(byteBuffer.capacity(), i7);
        byte[] bArr = new byte[iMin];
        byteBuffer.get(bArr, 0, iMin);
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i8 = 0; i8 < iMin; i8++) {
            String hexString = Integer.toHexString(bArr[i8] & 255);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString.toUpperCase(Locale.getDefault()));
            sb.append(",");
        }
        return sb.replace(sb.length() - 1, sb.length(), "]").toString();
    }

    private boolean g(net.easyconn.carman.w wVar, int i7, j1 j1Var, long j7) {
        return this.f54352n0.x(i7).f(wVar, j1Var, j7);
    }

    private static File i(int i7) {
        AtomicInteger atomicInteger = (AtomicInteger) f54341y0.get(Integer.valueOf(i7));
        Hashtable hashtable = f54342z0;
        Integer num = (Integer) hashtable.get(Integer.valueOf(i7));
        if (atomicInteger != null && num != null && atomicInteger.get() == num.intValue()) {
            Hashtable hashtable2 = A0;
            if (hashtable2.get(Integer.valueOf(i7)) != null) {
                return (File) hashtable2.get(Integer.valueOf(i7));
            }
        }
        String str = B0.format(new Date());
        File file = new File(FileStorageManager.getH264Dir(), "mirror" + str + "_" + Thread.currentThread().getId() + ".h264");
        A0.put(Integer.valueOf(i7), file);
        hashtable.put(Integer.valueOf(i7), Integer.valueOf(atomicInteger.get()));
        return file;
    }

    private static byte[] j() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putLong(SystemClock.elapsedRealtime());
        return byteBufferAllocate.array();
    }

    private static File k(int i7) {
        String strValueOf = String.valueOf(System.currentTimeMillis());
        return new File(FileStorageManager.getH264Dir(), "mirror" + strValueOf + "_" + Thread.currentThread().getId() + ".jpeg");
    }

    private ByteBuffer l(net.easyconn.carman.w wVar, MediaCodec.BufferInfo bufferInfo, int i7) throws IOException {
        ByteBuffer byteBufferQ = wVar.q(i7);
        if (byteBufferQ == null) {
            L.e("ServerDataExecute", new RuntimeException("encoderOutputBuffer " + i7 + " was null"));
            return null;
        }
        if (bufferInfo.size == 0) {
            this.f54349k0.write(Protocol.INT_ZERO);
            this.f54349k0.flush();
            return null;
        }
        byteBufferQ.position(bufferInfo.offset);
        byteBufferQ.limit(bufferInfo.offset + bufferInfo.size);
        return byteBufferQ;
    }

    private void m(j1 j1Var, Protocol.ReqConfigCapture reqConfigCapture) throws IOException {
        if (reqConfigCapture.getWantEncoder() == 1) {
            j1Var.f54289e = 1;
            x(j1Var, reqConfigCapture.getDisplayId());
        } else if (this.f54352n0.U()) {
            j1Var.f54289e = 2;
            w(j1Var, reqConfigCapture.getDisplayId());
        } else {
            j1Var.f54289e = 3;
            y(j1Var);
        }
        j1Var.f54307w = System.currentTimeMillis() - j1Var.f54286b;
        j1Var.f54309y = net.easyconn.carman.common.h.j();
        if (j1Var.f54308x) {
            L.v("ServerDataExecute", j1Var.toString());
        }
        if (f2.b.e().d0()) {
            FrameRecordUtil.writeCost(j1Var.b());
        }
        if (this.f54345g0 != 0 || this.f54348j0.get()) {
            return;
        }
        this.f54345g0 = 1;
        B();
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.i0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54279b.p();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.f54352n0.X(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f54352n0.X(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        try {
            Protocol.ReqBase reqBase = new Protocol.ReqBase();
            int size = Protocol.ReqBase.size();
            byte[] byteArray = reqBase.toByteArray();
            byte[] bArr = null;
            while (!this.f54348j0.get() && this.f54352n0.B(h().intValue()) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int iN = this.f54347i0.n(byteArray, 0, size);
                if (iN == -2) {
                    boolean zN = net.easyconn.carman.sdk_communication.h0.k(x.a()).m().n();
                    L.d("ServerDataExecute", "ServerDataExecuteThread status:SyncSocket.SOCKET_TIMEOUT " + this.f54346h0 + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", pxc connecting:" + zN);
                    if (!zN) {
                        L.panic("ServerDataExecute", null, "quit by timeout!");
                        j jVar = this.f54352n0.f54567l;
                        if (jVar != null) {
                            jVar.K(g1.TIMEOUT_DATA);
                            return;
                        }
                        return;
                    }
                } else {
                    if (iN != 0) {
                        L.panic("ServerDataExecute", null, "ServerDataExecuteThread status:" + iN);
                        return;
                    }
                    int cmdLength = reqBase.getCmdLength();
                    if (cmdLength > 0) {
                        if (bArr == null || bArr.length < cmdLength) {
                            bArr = new byte[cmdLength];
                        }
                        this.f54347i0.n(bArr, 0, cmdLength);
                        reqBase.setExtData(bArr);
                        this.f54356r0.set(reqBase.getAckFrames());
                        L.v("ServerDataExecute", "receive ackFrames is: " + this.f54356r0.get());
                        synchronized (this.f54357s0) {
                            this.f54357s0.notifyAll();
                        }
                    }
                    this.f54346h0 = 0;
                    if (reqBase.getCmdType() != 114) {
                        L.e("ServerDataExecute", "not support cmd [" + ByteUtils.join(",", byteArray) + "]");
                        this.f54347i0.p("ServerDataExecute", Protocol.RLY_UN_SUPPORT, null);
                        j jVar2 = this.f54352n0.f54567l;
                        if (jVar2 != null) {
                            jVar2.K(g1.UN_SUPPORT_COMMAND);
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s() {
        File file = new File(x.a().getDir("my-bins", 0).getAbsolutePath() + "/net_easyconn_update_5.0.json");
        if (!file.exists()) {
            net.easyconn.carman.i1.onAction(h2.a.GLOBAL_CAR_MACHINE_CONNECT_VERSION, "OLD");
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream.available()];
                net.easyconn.carman.i1.onAction(h2.a.GLOBAL_CAR_MACHINE_CONNECT_VERSION, new JSONObject(new String(bArr, 0, fileInputStream.read(bArr))).optString("version_name"));
                fileInputStream.close();
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            L.e("ServerDataExecute", th3);
        }
    }

    private void t(int i7) {
        this.f54352n0.x(i7).j();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    private synchronized boolean w(j1 j1Var, int i7) {
        int iG;
        View viewT;
        try {
            p0 p0VarX = this.f54352n0.x(i7);
            if (p0VarX == null) {
                iG = 0;
            } else {
                if (this.f54351m0 == null) {
                    this.f54351m0 = p0VarX.a();
                }
                if (this.f54351m0 != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iG = p0VarX.g(this.f54351m0, h().intValue(), j1Var);
                    j1Var.f54295k = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (iG > 0) {
                        net.easyconn.carman.common.h.p(iG);
                        if (this.f54351m0 == null) {
                            L.e("ServerDataExecute", "mFFMPEGEncodeData is null!!!");
                            return false;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (this.f54352n0.M()) {
                            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, iG + 8));
                            this.f54349k0.write(this.f54351m0, 0, iG);
                            this.f54349k0.write(j());
                        } else {
                            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, iG));
                            this.f54349k0.write(this.f54351m0, 0, iG);
                        }
                        if (this.f54344f0.t()) {
                            C(ByteBuffer.wrap(this.f54351m0, 0, iG));
                        }
                        this.f54349k0.flush();
                        j1Var.f54299o = iG;
                        j1Var.f54300p = System.currentTimeMillis() - jCurrentTimeMillis2;
                        p0VarX.d(net.easyconn.carman.w.n(i7), j1Var);
                        return true;
                    }
                } else {
                    iG = 0;
                }
            }
            this.f54349k0.write(Protocol.INT_ZERO);
            this.f54349k0.flush();
            Thread.sleep(50L);
            L.e("ServerDataExecute", "postInvalidate bitmap null!!!mFrameSize=" + iG);
            j jVar = this.f54352n0.f54567l;
            if (jVar != null && jVar.H(h().intValue()) && (viewT = this.f54352n0.f54567l.t(h().intValue())) != null) {
                viewT.postInvalidate();
            }
        } catch (Throwable th) {
            L.e("ServerDataExecute", th);
        }
        return false;
    }

    private boolean x(j1 j1Var, int i7) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f54360v0 == null || this.f54359u0 != i7) {
            this.f54360v0 = this.f54352n0.x(i7);
            this.f54359u0 = i7;
        }
        g gVarH = this.f54360v0.h();
        int i8 = 100;
        while (true) {
            if (gVarH != null && gVarH.size() != 0) {
                break;
            }
            int i9 = i8 - 1;
            if (i8 <= 0) {
                break;
            }
            if (this.f54348j0.get()) {
                return false;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            gVarH = this.f54352n0.x(i7).h();
            L.d("ServerDataExecute", "wait img data;");
            i8 = i9;
        }
        j1Var.f54295k = System.currentTimeMillis() - jCurrentTimeMillis;
        if (gVarH == null || gVarH.size() <= 0) {
            this.f54349k0.write(Protocol.INT_ZERO);
            this.f54349k0.flush();
            L.e("ServerDataExecute", "write 0");
            return false;
        }
        gVarH.l();
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, gVarH.size()));
            byte[] bArrK = gVarH.k();
            int size = gVarH.size();
            if (this.f54344f0.t()) {
                D(ByteBuffer.wrap(bArrK, 0, size), k(h().intValue()));
            }
            this.f54349k0.write(bArrK, 0, size);
            this.f54349k0.flush();
            j1Var.f54299o = gVarH.size();
            j1Var.f54300p = System.currentTimeMillis() - jCurrentTimeMillis2;
            return true;
        } finally {
            gVarH.m();
        }
    }

    /* JADX WARN: Code duplicated, block: B:219:0x0504 A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x050d A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0526 A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:226:0x054c A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x055f A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x0578 A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x058d A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x05a0 A[Catch: all -> 0x003c, TryCatch #15 {, blocks: (B:4:0x0005, B:6:0x0014, B:11:0x003f, B:13:0x0045, B:16:0x006d, B:20:0x0077, B:25:0x009d, B:32:0x00b1, B:39:0x00e3, B:41:0x00fd, B:90:0x022c, B:92:0x0246, B:232:0x0556, B:234:0x055f, B:236:0x0578, B:238:0x058d, B:240:0x05a0, B:241:0x05a5, B:99:0x0273, B:217:0x04fb, B:219:0x0504, B:221:0x050d, B:223:0x0526, B:224:0x0539, B:226:0x054c, B:161:0x03f7, B:163:0x0400, B:165:0x0419, B:166:0x042c, B:168:0x043f, B:193:0x0486, B:195:0x048f, B:197:0x04a8, B:198:0x04bb, B:200:0x04ce), top: B:271:0x0005 }] */
    private synchronized boolean y(j1 j1Var) {
        boolean z6;
        Integer numH;
        g0 g0VarS;
        boolean z7;
        boolean zIsNeedResetCodec;
        boolean z8;
        boolean z9;
        boolean z10;
        Integer numH2;
        g0 g0VarS2;
        View viewT;
        net.easyconn.carman.w wVarN = net.easyconn.carman.w.n(h().intValue());
        boolean z11 = false;
        if (wVarN == null) {
            L.e("ServerDataExecute", "encoder  is null,id: " + h());
            this.f54349k0.write(Protocol.INT_ZERO);
            this.f54349k0.flush();
            return false;
        }
        if (wVarN.w()) {
            L.e("ServerDataExecute", "encoder  is released,id: " + h());
            this.f54349k0.write(Protocol.INT_ZERO);
            this.f54349k0.flush();
            return false;
        }
        if (this.f54348j0.get()) {
            return false;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        wVarN.y("ServerDataExecute");
        long jCurrentTimeMillis = 0;
        try {
            if (wVarN.w()) {
                L.e("ServerDataExecute", "encoder  is released!!");
                this.f54349k0.write(Protocol.INT_ZERO);
                this.f54349k0.flush();
                wVarN.G();
                h();
                return false;
            }
            if (this.f54348j0.get()) {
                wVarN.G();
                h();
                return false;
            }
            if (this.f54361w0 <= this.f54358t0) {
                L.e("ServerDataExecute", "return inputCacheCount " + this.f54361w0);
                this.f54349k0.write(Protocol.INT_ZERO);
                this.f54349k0.flush();
                wVarN.G();
                Integer numH3 = h();
                j1Var.f54301q = this.f54361w0;
                if (g(wVarN, numH3.intValue(), j1Var, 0L)) {
                    this.f54361w0++;
                }
                return false;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            int iE = wVarN.e(bufferInfo, VMBridge.InstallAppInfo.APP_START_PAGE);
            j1Var.f54293i = iE;
            j1Var.f54294j = System.currentTimeMillis() - jCurrentTimeMillis;
            if (iE != -2) {
                try {
                    if (iE == -1) {
                        j jVar = this.f54352n0.f54567l;
                        if (jVar != null && jVar.H(h().intValue()) && (viewT = this.f54352n0.f54567l.t(h().intValue())) != null) {
                            L.d("ServerDataExecute", "postInvalidate ");
                            viewT.postInvalidate();
                        }
                        this.f54349k0.write(Protocol.INT_ZERO);
                        this.f54349k0.flush();
                        z10 = false;
                        wVarN.G();
                        numH2 = h();
                        if (z11) {
                            t(numH2.intValue());
                        }
                        if (z10) {
                            L.d("ServerDataExecute", "reset hard codec");
                            g0VarS2 = o0.z().s(h().intValue());
                            if (g0VarS2 != null) {
                                g0VarS2.o(o0.z().B(h().intValue()));
                            }
                        }
                        j1Var.f54301q = this.f54361w0;
                        if (g(wVarN, numH2.intValue(), j1Var, jCurrentTimeMillis)) {
                            this.f54361w0++;
                        }
                        return false;
                    }
                    if (iE < 0) {
                        L.e("ServerDataExecute", "send: 0 by outputBufferIndex is " + iE);
                        this.f54349k0.write(Protocol.INT_ZERO);
                        this.f54349k0.flush();
                        wVarN.G();
                        h();
                        return false;
                    }
                    ByteBuffer byteBufferL = l(wVarN, bufferInfo, iE);
                    if (byteBufferL != null) {
                        j1Var.f54298n = bufferInfo.flags;
                        int length = bufferInfo.size;
                        byte[] bArr = this.f54362x0;
                        if (bArr != null) {
                            length += bArr.length;
                        }
                        if (this.f54352n0.M()) {
                            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, length + 8));
                            if (this.f54344f0.t()) {
                                byte[] bArr2 = this.f54362x0;
                                if (bArr2 != null) {
                                    C(ByteBuffer.wrap(bArr2));
                                }
                                C(byteBufferL.duplicate());
                            }
                            byte[] bArr3 = this.f54362x0;
                            if (bArr3 != null) {
                                this.f54349k0.write(bArr3);
                                this.f54362x0 = null;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            this.f54343b.write(byteBufferL);
                            this.f54349k0.write(j());
                            j1Var.f54300p = System.currentTimeMillis() - jCurrentTimeMillis2;
                        } else if (this.f54344f0.u()) {
                            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, length + 8));
                            long jCurrentTimeMillis3 = this.f54352n0.A.get();
                            OutputStream outputStream = this.f54349k0;
                            if (jCurrentTimeMillis3 <= 0) {
                                jCurrentTimeMillis3 = System.currentTimeMillis();
                            }
                            outputStream.write(ByteUtils.getDoubleBytes(jCurrentTimeMillis3));
                            byte[] bArr4 = this.f54362x0;
                            if (bArr4 != null) {
                                this.f54349k0.write(bArr4);
                                this.f54362x0 = null;
                            }
                            this.f54343b.write(byteBufferL);
                        } else {
                            this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, length));
                            if (this.f54344f0.t()) {
                                byte[] bArr5 = this.f54362x0;
                                if (bArr5 != null) {
                                    C(ByteBuffer.wrap(bArr5));
                                }
                                C(byteBufferL.duplicate());
                            }
                            byte[] bArr6 = this.f54362x0;
                            if (bArr6 != null) {
                                this.f54349k0.write(bArr6);
                                this.f54362x0 = null;
                            }
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            this.f54343b.write(byteBufferL);
                            j1Var.f54300p = System.currentTimeMillis() - jCurrentTimeMillis4;
                        }
                        net.easyconn.carman.common.h.p(length);
                        j1Var.f54299o = length;
                    } else {
                        L.e("ServerDataExecute", "send: 0 by encodedData null");
                        this.f54349k0.write(Protocol.INT_ZERO);
                    }
                    this.f54349k0.flush();
                    wVarN.C(iE, false);
                    this.f54361w0--;
                    wVarN.G();
                    Integer numH4 = h();
                    j1Var.f54301q = this.f54361w0;
                    if (g(wVarN, numH4.intValue(), j1Var, jCurrentTimeMillis)) {
                        this.f54361w0++;
                    }
                    return true;
                } catch (Throwable th) {
                    th = th;
                    z6 = true;
                    wVarN.G();
                    numH = h();
                    if (z11) {
                        L.d("ServerDataExecute", "reset hard codec");
                        g0VarS = o0.z().s(h().intValue());
                        if (g0VarS != null) {
                            g0VarS.o(o0.z().B(h().intValue()));
                        }
                    }
                    if (z6) {
                        j1Var.f54301q = this.f54361w0;
                        if (g(wVarN, numH.intValue(), j1Var, jCurrentTimeMillis)) {
                            this.f54361w0++;
                        }
                    }
                    throw th;
                }
            }
            j1Var.f54296l = wVarN.r();
            int iE2 = wVarN.e(bufferInfo, 400000);
            if (iE2 >= 0) {
                try {
                    ByteBuffer byteBufferL2 = l(wVarN, bufferInfo, iE2);
                    if (byteBufferL2 != null) {
                        try {
                            int i7 = bufferInfo.size;
                            byte[] bArr7 = new byte[i7];
                            j1Var.f54297m = e(byteBufferL2.duplicate(), i7);
                            byteBufferL2.get(bArr7, 0, bufferInfo.size);
                            int i8 = bufferInfo.size;
                            if (HardCodecUtil.getOutLevel() > 0) {
                                L.d("ServerDataExecute", "not to reset when out set level");
                                zIsNeedResetCodec = false;
                            } else {
                                zIsNeedResetCodec = HardCodecUtil.isNeedResetCodec(bArr7);
                            }
                            try {
                                int iE3 = wVarN.e(bufferInfo, 400000);
                                try {
                                    if (iE3 < 0 || zIsNeedResetCodec) {
                                        if (!zIsNeedResetCodec) {
                                            L.e("ServerDataExecute", "only csd??");
                                            this.f54362x0 = bArr7;
                                        }
                                        this.f54349k0.write(Protocol.INT_ZERO);
                                        this.f54349k0.flush();
                                        wVarN.C(iE2, false);
                                        wVarN.G();
                                        Integer numH5 = h();
                                        if (zIsNeedResetCodec) {
                                            L.d("ServerDataExecute", "reset hard codec");
                                            g0 g0VarS3 = o0.z().s(h().intValue());
                                            if (g0VarS3 != null) {
                                                g0VarS3.o(o0.z().B(h().intValue()));
                                            }
                                        }
                                        j1Var.f54301q = this.f54361w0;
                                        if (g(wVarN, numH5.intValue(), j1Var, jCurrentTimeMillis)) {
                                            this.f54361w0++;
                                        }
                                        return true;
                                    }
                                    try {
                                        ByteBuffer byteBufferL3 = l(wVarN, bufferInfo, iE3);
                                        if (byteBufferL3 != null) {
                                            try {
                                                int i9 = i8 + bufferInfo.size;
                                                if (this.f54352n0.M()) {
                                                    this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, i9 + 8));
                                                    if (this.f54344f0.t()) {
                                                        C(ByteBuffer.wrap(bArr7));
                                                        C(byteBufferL3.duplicate());
                                                    }
                                                    this.f54349k0.write(bArr7);
                                                    this.f54343b.write(byteBufferL3);
                                                    this.f54349k0.write(j());
                                                } else if (this.f54344f0.u()) {
                                                    this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, i9 + 8));
                                                    long jCurrentTimeMillis5 = this.f54352n0.A.get();
                                                    OutputStream outputStream2 = this.f54349k0;
                                                    if (jCurrentTimeMillis5 <= 0) {
                                                        jCurrentTimeMillis5 = System.currentTimeMillis();
                                                    }
                                                    outputStream2.write(ByteUtils.getDoubleBytes(jCurrentTimeMillis5));
                                                    if (this.f54344f0.t()) {
                                                        C(ByteBuffer.wrap(bArr7));
                                                        C(byteBufferL3.duplicate());
                                                    }
                                                    this.f54349k0.write(bArr7);
                                                    this.f54343b.write(byteBufferL3);
                                                } else {
                                                    this.f54349k0.write(ByteUtils.getIntBytes(this.f54353o0, i9));
                                                    if (this.f54344f0.t()) {
                                                        C(ByteBuffer.wrap(bArr7));
                                                        C(byteBufferL3.duplicate());
                                                    }
                                                    this.f54349k0.write(bArr7);
                                                    this.f54343b.write(byteBufferL3);
                                                }
                                                this.f54349k0.flush();
                                                try {
                                                    this.f54361w0--;
                                                    if (this.f54344f0.d0()) {
                                                        FrameRecordUtil.start();
                                                    }
                                                    try {
                                                        wVarN.C(iE3, false);
                                                        wVarN.C(iE2, false);
                                                        wVarN.G();
                                                        Integer numH6 = h();
                                                        if (zIsNeedResetCodec) {
                                                            L.d("ServerDataExecute", "reset hard codec");
                                                            g0 g0VarS4 = o0.z().s(h().intValue());
                                                            if (g0VarS4 != null) {
                                                                g0VarS4.o(o0.z().B(h().intValue()));
                                                            }
                                                        }
                                                        j1Var.f54301q = this.f54361w0;
                                                        if (g(wVarN, numH6.intValue(), j1Var, jCurrentTimeMillis)) {
                                                            this.f54361w0++;
                                                        }
                                                        return true;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        z8 = true;
                                                        z7 = false;
                                                        wVarN.C(iE2, z7);
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    z9 = true;
                                                    z11 = false;
                                                    wVarN.C(iE3, z11);
                                                    throw th;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                z11 = false;
                                                z9 = false;
                                            }
                                        } else {
                                            try {
                                                wVarN.C(iE3, false);
                                                z6 = false;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                z7 = false;
                                                z8 = false;
                                                wVarN.C(iE2, z7);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        z9 = false;
                                    }
                                    try {
                                        wVarN.C(iE3, z11);
                                        throw th;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        z8 = z9;
                                        z7 = false;
                                        wVarN.C(iE2, z7);
                                        throw th;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    z6 = true;
                                    z11 = zIsNeedResetCodec;
                                    wVarN.G();
                                    numH = h();
                                    if (z11) {
                                        L.d("ServerDataExecute", "reset hard codec");
                                        g0VarS = o0.z().s(h().intValue());
                                        if (g0VarS != null) {
                                            g0VarS.o(o0.z().B(h().intValue()));
                                        }
                                    }
                                    if (z6) {
                                        j1Var.f54301q = this.f54361w0;
                                        if (g(wVarN, numH.intValue(), j1Var, jCurrentTimeMillis)) {
                                            this.f54361w0++;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                z7 = false;
                                z8 = false;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            z7 = false;
                            zIsNeedResetCodec = false;
                        }
                        try {
                            wVarN.C(iE2, z7);
                            throw th;
                        } catch (Throwable th11) {
                            th = th11;
                            z11 = zIsNeedResetCodec;
                            z6 = z8;
                            wVarN.G();
                            numH = h();
                            if (z11) {
                                L.d("ServerDataExecute", "reset hard codec");
                                g0VarS = o0.z().s(h().intValue());
                                if (g0VarS != null) {
                                    g0VarS.o(o0.z().B(h().intValue()));
                                }
                            }
                            if (z6) {
                                j1Var.f54301q = this.f54361w0;
                                if (g(wVarN, numH.intValue(), j1Var, jCurrentTimeMillis)) {
                                    this.f54361w0++;
                                }
                            }
                            throw th;
                        }
                    }
                    z6 = false;
                    zIsNeedResetCodec = false;
                    try {
                        wVarN.C(iE2, z6);
                        z11 = zIsNeedResetCodec;
                    } catch (Throwable th12) {
                        th = th12;
                        z11 = zIsNeedResetCodec;
                        wVarN.G();
                        numH = h();
                        if (z11) {
                            L.d("ServerDataExecute", "reset hard codec");
                            g0VarS = o0.z().s(h().intValue());
                            if (g0VarS != null) {
                                g0VarS.o(o0.z().B(h().intValue()));
                            }
                        }
                        if (z6) {
                            j1Var.f54301q = this.f54361w0;
                            if (g(wVarN, numH.intValue(), j1Var, jCurrentTimeMillis)) {
                                this.f54361w0++;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    z7 = false;
                    zIsNeedResetCodec = false;
                    z8 = false;
                }
            } else {
                z11 = false;
            }
            try {
                this.f54349k0.write(Protocol.INT_ZERO);
                this.f54349k0.flush();
                z10 = z11;
                z11 = true;
                wVarN.G();
                numH2 = h();
                if (z11) {
                    t(numH2.intValue());
                }
                if (z10) {
                    L.d("ServerDataExecute", "reset hard codec");
                    g0VarS2 = o0.z().s(h().intValue());
                    if (g0VarS2 != null) {
                        g0VarS2.o(o0.z().B(h().intValue()));
                    }
                }
                j1Var.f54301q = this.f54361w0;
                if (g(wVarN, numH2.intValue(), j1Var, jCurrentTimeMillis)) {
                    this.f54361w0++;
                }
                return false;
            } catch (Throwable th14) {
                th = th14;
                z6 = false;
                wVarN.G();
                numH = h();
                if (z11) {
                    L.d("ServerDataExecute", "reset hard codec");
                    g0VarS = o0.z().s(h().intValue());
                    if (g0VarS != null) {
                        g0VarS.o(o0.z().B(h().intValue()));
                    }
                }
                if (z6) {
                    j1Var.f54301q = this.f54361w0;
                    if (g(wVarN, numH.intValue(), j1Var, jCurrentTimeMillis)) {
                        this.f54361w0++;
                    }
                }
                throw th;
            }
        } catch (Throwable th15) {
            th = th15;
            z6 = false;
        }
    }

    private void z(j1 j1Var, Protocol.ReqConfigCapture reqConfigCapture) throws InterruptedException, IOException {
        L.d("ServerDataExecute", "runAsMovieMode()");
        Integer numH = h();
        Thread thread = new Thread(new Runnable() { // from class: net.easyconn.carman.common.base.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54277b.r();
            }
        });
        thread.setName("Movie-Mode-Receive");
        thread.start();
        while (!this.f54348j0.get() && this.f54352n0.B(h().intValue()) != null) {
            j1Var.a();
            j1Var.f54288d = "Movie-Mode-Data";
            j1Var.f54287c = numH.intValue();
            int i7 = this.f54355q0;
            this.f54355q0 = i7 + 1;
            j1Var.f54285a = i7;
            j1Var.f54286b = System.currentTimeMillis();
            if (this.f54356r0.get() <= 0) {
                synchronized (this.f54357s0) {
                    L.d("ServerDataExecute", "mMutex wait() begin");
                    this.f54357s0.wait();
                    L.d("ServerDataExecute", "mMutex wait() end");
                }
            }
            if (!this.f54348j0.get() && this.f54356r0.get() > 0) {
                m(j1Var, reqConfigCapture);
                this.f54356r0.decrementAndGet();
            }
        }
        thread.join();
    }

    public void C(ByteBuffer byteBuffer) throws Throwable {
        D(byteBuffer, i(h().intValue()));
    }

    public Integer h() {
        Protocol.ReqConfigCapture reqConfigCaptureB = this.f54352n0.B(0);
        if (reqConfigCaptureB != null && reqConfigCaptureB.getWantFps() != 0) {
            return 0;
        }
        Protocol.ReqBase reqBase = this.f54354p0;
        if (reqBase == null) {
            return -1;
        }
        return Integer.valueOf(reqBase.getDisplayId());
    }

    public boolean n() {
        return this.f54348j0.get();
    }

    public boolean o(net.easyconn.carman.sdk_communication.b bVar) {
        net.easyconn.carman.sdk_communication.b bVar2 = this.f54347i0;
        if (bVar2 == null || bVar2.k()) {
            return true;
        }
        return this.f54347i0.l(bVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        AtomicInteger atomicInteger;
        try {
            try {
                Integer numH = h();
                Protocol.ReqConfigCapture reqConfigCaptureB = this.f54352n0.B(numH.intValue());
                if (reqConfigCaptureB == null) {
                    L.e("ServerDataExecute", numH + " reqconfigcapture is null!");
                    u();
                    FrameRecordUtil.stop();
                    AtomicInteger atomicInteger2 = (AtomicInteger) f54341y0.get(h());
                    if (atomicInteger2 != null) {
                        atomicInteger2.incrementAndGet();
                        return;
                    }
                    return;
                }
                g0 g0VarS = this.f54352n0.s(numH.intValue());
                if (g0VarS != null) {
                    this.f54358t0 = g0VarS.j();
                }
                L.d("ServerDataExecute", "run() ---->>>> displayId:" + numH + ", timeout:" + this.f54347i0.h() + ", mInputCacheCountMax" + this.f54358t0 + ", localCacheConfigCapture:" + reqConfigCaptureB);
                this.f54345g0 = 0;
                this.f54346h0 = 0;
                this.f54355q0 = 0;
                j1 j1Var = new j1();
                Protocol.ReqBase reqBase = this.f54354p0;
                if (reqBase != null) {
                    short cmdType = reqBase.getCmdType();
                    j1Var.f54287c = numH.intValue();
                    j1Var.f54288d = "First";
                    int i7 = this.f54355q0;
                    this.f54355q0 = i7 + 1;
                    j1Var.f54285a = i7;
                    j1Var.f54290f = this.f54354p0.toByteArray();
                    if (cmdType != 114) {
                        L.e("ServerDataExecute", "not support:" + Integer.toHexString(cmdType));
                        u();
                        FrameRecordUtil.stop();
                        AtomicInteger atomicInteger3 = (AtomicInteger) f54341y0.get(h());
                        if (atomicInteger3 != null) {
                            atomicInteger3.incrementAndGet();
                            return;
                        }
                        return;
                    }
                    byte[] extData = this.f54354p0.getExtData();
                    if (extData != null && extData.length > 0) {
                        j1Var.f54291g = extData;
                        this.f54356r0.set(this.f54354p0.getAckFrames());
                        L.d("ServerDataExecute", "firstCmd mAuto_send_frame_cnt is: " + this.f54356r0);
                    }
                    p0 p0VarX = this.f54352n0.x(numH.intValue());
                    if (p0VarX != null) {
                        p0VarX.i();
                    }
                    m(j1Var, reqConfigCaptureB);
                }
                Hashtable hashtable = f54341y0;
                if (hashtable.get(numH) == null) {
                    hashtable.put(numH, new AtomicInteger(0));
                }
                if (this.f54352n0.M()) {
                    z(j1Var, reqConfigCaptureB);
                } else {
                    A(j1Var, reqConfigCaptureB);
                }
                u();
                FrameRecordUtil.stop();
                atomicInteger = (AtomicInteger) hashtable.get(h());
                if (atomicInteger == null) {
                    return;
                }
                atomicInteger.incrementAndGet();
            } catch (Exception e7) {
                L.panic("ServerDataExecute", e7, "");
                u();
                FrameRecordUtil.stop();
                atomicInteger = (AtomicInteger) f54341y0.get(h());
                if (atomicInteger == null) {
                }
            }
        } catch (Throwable th) {
            u();
            FrameRecordUtil.stop();
            AtomicInteger atomicInteger4 = (AtomicInteger) f54341y0.get(h());
            if (atomicInteger4 != null) {
                atomicInteger4.incrementAndGet();
            }
            throw th;
        }
    }

    @Override // java.lang.Thread
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("name:");
        sb.append(getName());
        sb.append("\n");
        sb.append("running:");
        sb.append(!this.f54348j0.get());
        sb.append("\n");
        sb.append("socket:");
        sb.append(this.f54347i0);
        sb.append("\n\n");
        return sb.toString();
    }

    protected void u() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        net.easyconn.carman.sdk_communication.b bVar = this.f54347i0;
        if (bVar != null) {
            bVar.b();
        }
        this.f54362x0 = null;
        if (!this.f54348j0.get() && this.f54345g0 > 0) {
            this.f54348j0.set(true);
            this.f54345g0 = 0;
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54283b.q();
                }
            });
        }
        synchronized (this.f54357s0) {
            this.f54357s0.notifyAll();
        }
        this.f54348j0.set(true);
        this.f54345g0 = 0;
        this.f54351m0 = null;
        this.f54360v0 = null;
        this.f54352n0.n0(h().intValue());
        net.easyconn.carman.w.n(h().intValue()).H();
        L.e("ServerDataExecute", "quit! cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public boolean v() {
        Protocol.ReqConfigCapture reqConfigCaptureB = this.f54352n0.B(0);
        if (reqConfigCaptureB == null) {
            L.e("ServerDataExecute", "receiveFirstCmd reqConfigCapture is null");
            return false;
        }
        if (!this.f54352n0.M() && reqConfigCaptureB.getWantFps() != 0) {
            return true;
        }
        Protocol.ReqBase reqBase = new Protocol.ReqBase();
        int iN = this.f54347i0.n(reqBase.toByteArray(), 0, Protocol.ReqBase.size());
        if (iN != -2) {
            if (iN != 0 || reqBase.getCmdType() != 114) {
                return false;
            }
            this.f54354p0 = reqBase;
            int cmdLength = reqBase.getCmdLength();
            L.v("ServerDataExecute", "receive <<<<<<<<<<<< first cmd " + String.format("0x%04X", Short.valueOf(reqBase.getCmdType())) + " body length:0x" + Integer.toHexString(cmdLength));
            if (cmdLength > 0) {
                byte[] bArr = new byte[cmdLength];
                this.f54347i0.n(bArr, 0, cmdLength);
                reqBase.setExtData(bArr);
            }
            return true;
        }
        Protocol.ReqConfigCapture reqConfigCaptureB2 = this.f54352n0.B(this.f54352n0.u());
        if (reqConfigCaptureB2 != null && reqConfigCaptureB2.getWantFps() == 0) {
            return true;
        }
        return false;
    }
}
