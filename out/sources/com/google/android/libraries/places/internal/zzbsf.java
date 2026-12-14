package com.google.android.libraries.places.internal;

import com.google.android.exoplayer2.C;
import com.google.common.net.HttpHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.apache.mina.proxy.handlers.http.HttpProxyConstants;

/* JADX INFO: loaded from: classes3.dex */
final class zzbsf implements zzbgf, zzbrj, zzbsr {
    private static final Map zzc;
    private static final Logger zzd;

    @GuardedBy("lock")
    private boolean zzA;

    @GuardedBy("lock")
    private zzbjh zzB;

    @GuardedBy("lock")
    private boolean zzC;

    @GuardedBy("lock")
    private boolean zzD;
    private final SocketFactory zzE;
    private SSLSocketFactory zzF;
    private Socket zzG;

    @GuardedBy("lock")
    private int zzH;

    @GuardedBy("lock")
    private final Deque zzI;
    private final zzbsz zzJ;
    private zzbkh zzK;
    private final Runnable zzL;
    private final int zzM;

    @GuardedBy("lock")
    private final zzbqz zzN;

    @GuardedBy("lock")
    private final zzbji zzO;

    @GuardedBy("lock")
    private zzbaf zzP;

    @Nullable
    final zzbaa zza;
    int zzb;
    private final InetSocketAddress zze;
    private final String zzf;
    private final String zzg;
    private final Random zzh;
    private final zznc zzi;
    private final int zzj;
    private final zzbuf zzk;
    private zzbmk zzl;

    @GuardedBy("lock")
    private zzbrk zzm;
    private zzbsu zzn;
    private final Object zzo;
    private final zzbap zzp;

    @GuardedBy("lock")
    private int zzq;

    @GuardedBy("lock")
    private final Map zzr;
    private final Executor zzs;
    private final zzbqe zzt;
    private final ScheduledExecutorService zzu;
    private final int zzv;
    private int zzw;
    private zzbse zzx;
    private zzaye zzy;

    @GuardedBy("lock")
    private zzbdo zzz;

    static {
        EnumMap enumMap = new EnumMap(zzbtp.class);
        zzbtp zzbtpVar = zzbtp.NO_ERROR;
        zzbdo zzbdoVar = zzbdo.zzo;
        enumMap.put(zzbtpVar, zzbdoVar.zzg("No error: A GRPC status of OK should have been sent"));
        enumMap.put(zzbtp.PROTOCOL_ERROR, zzbdoVar.zzg("Protocol error"));
        enumMap.put(zzbtp.INTERNAL_ERROR, zzbdoVar.zzg("Internal error"));
        enumMap.put(zzbtp.FLOW_CONTROL_ERROR, zzbdoVar.zzg("Flow control error"));
        enumMap.put(zzbtp.STREAM_CLOSED, zzbdoVar.zzg("Stream closed"));
        enumMap.put(zzbtp.FRAME_TOO_LARGE, zzbdoVar.zzg("Frame too large"));
        enumMap.put(zzbtp.REFUSED_STREAM, zzbdo.zzp.zzg("Refused stream"));
        enumMap.put(zzbtp.CANCEL, zzbdo.zzb.zzg("Cancelled"));
        enumMap.put(zzbtp.COMPRESSION_ERROR, zzbdoVar.zzg("Compression error"));
        enumMap.put(zzbtp.CONNECT_ERROR, zzbdoVar.zzg("Connect error"));
        enumMap.put(zzbtp.ENHANCE_YOUR_CALM, zzbdo.zzj.zzg("Enhance your calm"));
        enumMap.put(zzbtp.INADEQUATE_SECURITY, zzbdo.zzh.zzg("Inadequate security"));
        zzc = Collections.unmodifiableMap(enumMap);
        zzd = Logger.getLogger(zzbsf.class.getName());
    }

    public zzbsf(zzbru zzbruVar, InetSocketAddress inetSocketAddress, String str, @Nullable String str2, zzaye zzayeVar, @Nullable zzbaa zzbaaVar, Runnable runnable) {
        zznc zzncVar = zzbjd.zzr;
        zzbub zzbubVar = new zzbub();
        this.zzh = new Random();
        Object obj = new Object();
        this.zzo = obj;
        this.zzr = new HashMap();
        this.zzH = 0;
        this.zzI = new LinkedList();
        this.zzO = new zzbrz(this);
        this.zzb = 30000;
        zzmt.zzc(inetSocketAddress, "address");
        this.zze = inetSocketAddress;
        this.zzf = str;
        this.zzv = 4194304;
        this.zzj = 65535;
        Executor executor = zzbruVar.zza;
        zzmt.zzc(executor, "executor");
        this.zzs = executor;
        this.zzt = new zzbqe(zzbruVar.zza);
        ScheduledExecutorService scheduledExecutorService = zzbruVar.zzb;
        zzmt.zzc(scheduledExecutorService, "scheduledExecutorService");
        this.zzu = scheduledExecutorService;
        this.zzq = 3;
        this.zzE = SocketFactory.getDefault();
        this.zzF = zzbruVar.zzd;
        zzbsz zzbszVar = zzbruVar.zze;
        zzmt.zzc(zzbszVar, "connectionSpec");
        this.zzJ = zzbszVar;
        zzmt.zzc(zzncVar, "stopwatchFactory");
        this.zzi = zzncVar;
        this.zzk = zzbubVar;
        this.zzg = "grpc-java-okhttp/1.64.0-SNAPSHOT";
        this.zza = zzbaaVar;
        this.zzL = runnable;
        this.zzM = Integer.MAX_VALUE;
        zzbqz zzbqzVarZza = zzbruVar.zzc.zza();
        this.zzN = zzbqzVarZza;
        this.zzp = zzbap.zzb(zzbsf.class, inetSocketAddress.toString());
        zzayb zzaybVarZza = zzaye.zza();
        zzaybVarZza.zzb(zzbit.zzb, zzayeVar);
        this.zzy = zzaybVarZza.zzc();
        synchronized (obj) {
            zzbqzVarZza.zzf(new zzbsa(this));
        }
    }

    static /* bridge */ /* synthetic */ Socket zzA(zzbsf zzbsfVar, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws zzbdp {
        Socket socketCreateSocket;
        int i7;
        String strSubstring;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? zzbsfVar.zzE.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : zzbsfVar.zzE.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(zzbsfVar.zzb);
                zzbws zzbwsVarZzd = zzbwh.zzd(socketCreateSocket);
                zzbwc zzbwcVarZza = zzbwh.zza(zzbwh.zzc(socketCreateSocket));
                zzbug zzbugVar = new zzbug();
                zzbugVar.zzd("https");
                zzbugVar.zzb(inetSocketAddress.getHostName());
                zzbugVar.zzc(inetSocketAddress.getPort());
                zzbui zzbuiVarZze = zzbugVar.zze();
                zzbuj zzbujVar = new zzbuj();
                zzbujVar.zzd(zzbuiVarZze);
                zzbujVar.zzc(HttpHeaders.HOST, zzbuiVarZze.zzd() + ":" + zzbuiVarZze.zzc());
                zzbujVar.zzc(HttpHeaders.USER_AGENT, zzbsfVar.zzg);
                if (str != null && str2 != null) {
                    try {
                        byte[] bytes = (str + ":" + str2).getBytes(C.ISO88591_NAME);
                        zzbwe zzbweVar = zzbwf.zza;
                        zzbujVar.zzc(HttpHeaders.PROXY_AUTHORIZATION, "Basic " + zzbwe.zzb(bytes).zzd());
                    } catch (UnsupportedEncodingException unused) {
                        throw new AssertionError();
                    }
                }
                zzbul zzbulVarZze = zzbujVar.zze();
                zzbui zzbuiVarZzb = zzbulVarZze.zzb();
                zzbwcVarZza.zzx(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", zzbuiVarZzb.zzd(), Integer.valueOf(zzbuiVarZzb.zzc())));
                zzbwcVarZza.zzx(HttpProxyConstants.CRLF);
                int iZza = zzbulVarZze.zza().zza();
                for (int i8 = 0; i8 < iZza; i8++) {
                    zzbwcVarZza.zzx(zzbulVarZze.zza().zzb(i8));
                    zzbwcVarZza.zzx(": ");
                    zzbwcVarZza.zzx(zzbulVarZze.zza().zzc(i8));
                    zzbwcVarZza.zzx(HttpProxyConstants.CRLF);
                }
                zzbwcVarZza.zzx(HttpProxyConstants.CRLF);
                zzbwcVarZza.flush();
                String strZzW = zzW(zzbwsVarZzd);
                if (strZzW.startsWith("HTTP/1.")) {
                    i7 = 9;
                    if (strZzW.length() < 9 || strZzW.charAt(8) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                    }
                    int iCharAt = strZzW.charAt(7) - '0';
                    if (iCharAt != 0 && iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                    }
                    zzbtm zzbtmVar = zzbtm.HTTP_1_0;
                } else {
                    if (!strZzW.startsWith("ICY ")) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                    }
                    zzbtm zzbtmVar2 = zzbtm.HTTP_1_0;
                    i7 = 4;
                }
                int i9 = i7 + 3;
                if (strZzW.length() < i9) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                }
                try {
                    int i10 = Integer.parseInt(strZzW.substring(i7, i9));
                    if (strZzW.length() <= i9) {
                        strSubstring = "";
                    } else {
                        if (strZzW.charAt(i9) != ' ') {
                            throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                        }
                        strSubstring = strZzW.substring(i7 + 4);
                    }
                    while (!zzW(zzbwsVarZzd).equals("")) {
                    }
                    if (i10 >= 200 && i10 < 300) {
                        socketCreateSocket.setSoTimeout(0);
                        return socketCreateSocket;
                    }
                    zzbwb zzbwbVar = new zzbwb();
                    try {
                        socketCreateSocket.shutdownOutput();
                        zzbwsVarZzd.zza(zzbwbVar, 1024L);
                    } catch (IOException e7) {
                        zzbwbVar.zzs("Unable to read body: " + e7.toString());
                    }
                    try {
                        socketCreateSocket.close();
                    } catch (IOException unused2) {
                    }
                    throw new zzbdp(zzbdo.zzp.zzg(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(i10), strSubstring, zzbwbVar.zzi())), null);
                } catch (NumberFormatException unused3) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzW));
                }
            } catch (IOException e8) {
                e = e8;
                if (socketCreateSocket != null) {
                    zzbjd.zzi(socketCreateSocket);
                }
                throw new zzbdp(zzbdo.zzp.zzg("Failed trying to connect with proxy").zzf(e), null);
            }
        } catch (IOException e9) {
            e = e9;
            socketCreateSocket = null;
        }
    }

    private static String zzW(zzbws zzbwsVar) throws IOException {
        zzbwb zzbwbVar = new zzbwb();
        while (zzbwsVar.zza(zzbwbVar, 1L) != -1) {
            if (zzbwbVar.zzb(zzbwbVar.zzg() - 1) == 10) {
                return zzbwbVar.zzj(Long.MAX_VALUE);
            }
        }
        throw new EOFException("\\n not found: ".concat(String.valueOf(zzbwbVar.zzy(zzbwbVar.zzg()).zze())));
    }

    private final Throwable zzX() {
        synchronized (this.zzo) {
            try {
                zzbdo zzbdoVar = this.zzz;
                if (zzbdoVar != null) {
                    return new zzbdp(zzbdoVar, null);
                }
                return new zzbdp(zzbdo.zzp.zzg("Connection closed"), null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("lock")
    private final void zzY(zzbry zzbryVar) {
        if (this.zzD && this.zzI.isEmpty() && this.zzr.isEmpty()) {
            this.zzD = false;
            zzbkh zzbkhVar = this.zzK;
            if (zzbkhVar != null) {
                zzbkhVar.zzc();
            }
        }
        if (zzbryVar.zzq()) {
            this.zzO.zzc(zzbryVar, false);
        }
    }

    @GuardedBy("lock")
    private final void zzZ(zzbry zzbryVar) {
        if (!this.zzD) {
            this.zzD = true;
            zzbkh zzbkhVar = this.zzK;
            if (zzbkhVar != null) {
                zzbkhVar.zzb();
            }
        }
        if (zzbryVar.zzq()) {
            this.zzO.zzc(zzbryVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzaa(int i7, zzbtp zzbtpVar, zzbdo zzbdoVar) {
        synchronized (this.zzo) {
            try {
                if (this.zzz == null) {
                    this.zzz = zzbdoVar;
                    this.zzl.zzd(zzbdoVar);
                }
                if (zzbtpVar != null && !this.zzA) {
                    this.zzA = true;
                    this.zzm.zzh(0, zzbtpVar, new byte[0]);
                }
                Iterator it = this.zzr.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i7) {
                        it.remove();
                        ((zzbry) entry.getValue()).zzD().zzj(zzbdoVar, zzbfs.REFUSED, false, new zzbcf());
                        zzY((zzbry) entry.getValue());
                    }
                }
                for (zzbry zzbryVar : this.zzI) {
                    zzbryVar.zzD().zzj(zzbdoVar, zzbfs.MISCARRIED, true, new zzbcf());
                    zzY(zzbryVar);
                }
                this.zzI.clear();
                zzac();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("lock")
    private final void zzab(zzbry zzbryVar) {
        zzmt.zzp(zzbryVar.zzD().zzG() == -1, "StreamId already assigned");
        this.zzr.put(Integer.valueOf(this.zzq), zzbryVar);
        zzZ(zzbryVar);
        zzbryVar.zzD().zzN(this.zzq);
        if (zzbryVar.zzx() == zzbcj.UNARY || zzbryVar.zzx() == zzbcj.SERVER_STREAMING) {
            zzbryVar.zzI();
        } else {
            this.zzm.zzg();
        }
        int i7 = this.zzq;
        if (i7 < 2147483645) {
            this.zzq = i7 + 2;
        } else {
            this.zzq = Integer.MAX_VALUE;
            zzaa(Integer.MAX_VALUE, zzbtp.NO_ERROR, zzbdo.zzp.zzg("Stream ids exhausted"));
        }
    }

    @GuardedBy("lock")
    private final void zzac() {
        if (this.zzz == null || !this.zzr.isEmpty() || !this.zzI.isEmpty() || this.zzC) {
            return;
        }
        this.zzC = true;
        zzbkh zzbkhVar = this.zzK;
        if (zzbkhVar != null) {
            zzbkhVar.zzd();
        }
        zzbjh zzbjhVar = this.zzB;
        if (zzbjhVar != null) {
            zzbjhVar.zzb(zzX());
            this.zzB = null;
        }
        if (!this.zzA) {
            this.zzA = true;
            this.zzm.zzh(0, zzbtp.NO_ERROR, new byte[0]);
        }
        this.zzm.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @GuardedBy("lock")
    public final boolean zzad() {
        boolean z6 = false;
        while (!this.zzI.isEmpty() && this.zzr.size() < this.zzH) {
            zzab((zzbry) this.zzI.poll());
            z6 = true;
        }
        return z6;
    }

    static zzbdo zzm(zzbtp zzbtpVar) {
        zzbdo zzbdoVar = (zzbdo) zzc.get(zzbtpVar);
        if (zzbdoVar != null) {
            return zzbdoVar;
        }
        return zzbdo.zzc.zzg("Unknown http2 error code: " + zzbtpVar.zzs);
    }

    public final String toString() {
        zzmm zzmmVarZzb = zzmn.zzb(this);
        zzmmVarZzb.zzc("logId", this.zzp.zza());
        zzmmVarZzb.zzd("address", this.zze);
        return zzmmVarZzb.toString();
    }

    final void zzP(int i7, @Nullable zzbdo zzbdoVar, zzbfs zzbfsVar, boolean z6, @Nullable zzbtp zzbtpVar, @Nullable zzbcf zzbcfVar) {
        synchronized (this.zzo) {
            try {
                zzbry zzbryVar = (zzbry) this.zzr.remove(Integer.valueOf(i7));
                if (zzbryVar != null) {
                    if (zzbtpVar != null) {
                        this.zzm.zzc(i7, zzbtp.CANCEL);
                    }
                    if (zzbdoVar != null) {
                        zzbrx zzbrxVarZzD = zzbryVar.zzD();
                        if (zzbcfVar == null) {
                            zzbcfVar = new zzbcf();
                        }
                        zzbrxVarZzD.zzj(zzbdoVar, zzbfsVar, z6, zzbcfVar);
                    }
                    if (!zzad()) {
                        zzac();
                    }
                    zzY(zzbryVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("lock")
    final void zzQ(zzbry zzbryVar) {
        this.zzI.remove(zzbryVar);
        zzY(zzbryVar);
    }

    @GuardedBy("lock")
    final void zzR(zzbry zzbryVar) {
        zzbdo zzbdoVar = this.zzz;
        if (zzbdoVar != null) {
            zzbryVar.zzD().zzj(zzbdoVar, zzbfs.MISCARRIED, true, new zzbcf());
        } else if (this.zzr.size() < this.zzH) {
            zzab(zzbryVar);
        } else {
            this.zzI.add(zzbryVar);
            zzZ(zzbryVar);
        }
    }

    final boolean zzT() {
        return this.zzF == null;
    }

    final boolean zzU(int i7) {
        boolean z6;
        synchronized (this.zzo) {
            z6 = false;
            if (i7 < this.zzq && (i7 & 1) == 1) {
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.google.android.libraries.places.internal.zzbsr
    public final zzbsq[] zzV() {
        zzbsq[] zzbsqVarArr;
        synchronized (this.zzo) {
            try {
                zzbsqVarArr = new zzbsq[this.zzr.size()];
                Iterator it = this.zzr.values().iterator();
                int i7 = 0;
                while (it.hasNext()) {
                    zzbsqVarArr[i7] = ((zzbry) it.next()).zzD().zzH();
                    i7++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbsqVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbfu
    public final /* synthetic */ zzbfr zza(zzbcl zzbclVar, zzbcf zzbcfVar, zzayj zzayjVar, zzayx[] zzayxVarArr) throws Throwable {
        zzmt.zzc(zzbclVar, "method");
        zzbqo zzbqoVarZza = zzbqo.zza(zzayxVarArr, this.zzy, zzbcfVar);
        synchronized (this.zzo) {
            try {
                try {
                    return new zzbry(zzbclVar, zzbcfVar, this.zzm, this, this.zzn, this.zzo, this.zzv, this.zzj, this.zzf, this.zzg, zzbqoVarZza, this.zzN, zzayjVar, false);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbrj
    public final void zzb(Throwable th) {
        zzaa(0, zzbtp.INTERNAL_ERROR, zzbdo.zzp.zzf(th));
    }

    @Override // com.google.android.libraries.places.internal.zzbau
    public final zzbap zzc() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.internal.zzbml
    public final void zzd(zzbdo zzbdoVar) {
        synchronized (this.zzo) {
            try {
                if (this.zzz != null) {
                    return;
                }
                this.zzz = zzbdoVar;
                this.zzl.zzd(zzbdoVar);
                zzac();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgf
    public final zzaye zze() {
        return this.zzy;
    }

    final int zzi() {
        URI uriZzf = zzbjd.zzf(this.zzf);
        return uriZzf.getPort() != -1 ? uriZzf.getPort() : this.zze.getPort();
    }

    @Override // com.google.android.libraries.places.internal.zzbml
    public final Runnable zzj(zzbmk zzbmkVar) {
        this.zzl = zzbmkVar;
        zzbri zzbriVarZzc = zzbri.zzc(this.zzt, this, 10000);
        zzbrf zzbrfVar = new zzbrf(zzbriVarZzc, this.zzk.zzd(zzbwh.zza(zzbriVarZzc), true));
        synchronized (this.zzo) {
            zzbrk zzbrkVar = new zzbrk(this, zzbrfVar);
            this.zzm = zzbrkVar;
            this.zzn = new zzbsu(this, zzbrkVar);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.zzt.execute(new zzbsc(this, countDownLatch, zzbriVarZzc));
        try {
            synchronized (this.zzo) {
                this.zzm.zze();
                zzbue zzbueVar = new zzbue();
                zzbueVar.zze(7, 0, this.zzj);
                this.zzm.zzi(zzbueVar);
            }
            countDownLatch.countDown();
            this.zzt.execute(new zzbsd(this));
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    final zzbry zzr(int i7) {
        zzbry zzbryVar;
        synchronized (this.zzo) {
            zzbryVar = (zzbry) this.zzr.get(Integer.valueOf(i7));
        }
        return zzbryVar;
    }

    final String zzy() {
        URI uriZzf = zzbjd.zzf(this.zzf);
        return uriZzf.getHost() != null ? uriZzf.getHost() : this.zzf;
    }
}
