package com.mapbox.maps.renderer.egl;

import android.os.Build;
import androidx.annotation.VisibleForTesting;
import com.mapbox.maps.MapboxConstants;
import com.mapbox.maps.MapboxLogger;
import java.util.ArrayList;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u000f\b\u0000\u0018\u0000 #2\u00020\u0001:\u0003\"#$B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J-\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u0002¢\u0006\u0002\u0010\u0017J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0018\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J+\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\u0003H\u0002J\b\u0010!\u001a\u00020\u0003H\u0002R\u0014\u0010\u0007\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/mapbox/maps/renderer/egl/EGLConfigChooser;", "", "translucentSurface", "", "antialiasingSampleCount", "", "(ZI)V", "antialiasingEnabled", "getAntialiasingEnabled", "()Z", "configAttributes", "", "getConfigAttributes", "()[I", "eglChooserSuccess", "chooseBestMatchConfig", "Ljavax/microedition/khronos/egl/EGLConfig;", "egl", "Ljavax/microedition/khronos/egl/EGL10;", "display", "Ljavax/microedition/khronos/egl/EGLDisplay;", "configs", "", "(Ljavax/microedition/khronos/egl/EGL10;Ljavax/microedition/khronos/egl/EGLDisplay;[Ljavax/microedition/khronos/egl/EGLConfig;)Ljavax/microedition/khronos/egl/EGLConfig;", "chooseConfig", "getConfigAttr", "config", "attributeName", "getNumberOfConfigurations", "getPossibleConfigurations", "numConfigs", "(Ljavax/microedition/khronos/egl/EGL10;Ljavax/microedition/khronos/egl/EGLDisplay;[I)[Ljavax/microedition/khronos/egl/EGLConfig;", "inEmulator", "inGenymotion", "BufferFormat", "Companion", "DepthStencilFormat", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EGLConfigChooser {
    private static final int EGL_CONFORMANT = 12354;
    private static final int EGL_OPENGL_ES2_BIT = 4;

    @NotNull
    private static final String TAG = "Mbgl-EGLConfigChooser";
    private int antialiasingSampleCount;
    private boolean eglChooserSuccess = true;
    private final boolean translucentSurface;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static int STENCIL_SIZE = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$BufferFormat;", "", EasyDriveProp.VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "Format16Bit", "Format32BitNoAlpha", "Format32BitAlpha", "Format24Bit", "Unknown", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum BufferFormat {
        Format16Bit(3),
        Format32BitNoAlpha(1),
        Format32BitAlpha(2),
        Format24Bit(0),
        Unknown(4);

        private int value;

        BufferFormat(int i7) {
            this.value = i7;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i7) {
            this.value = i7;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R$\u0010\u0006\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$Companion;", "", "()V", "EGL_CONFORMANT", "", "EGL_OPENGL_ES2_BIT", "STENCIL_SIZE", "getSTENCIL_SIZE$sdk_publicRelease$annotations", "getSTENCIL_SIZE$sdk_publicRelease", "()I", "setSTENCIL_SIZE$sdk_publicRelease", "(I)V", "TAG", "", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void getSTENCIL_SIZE$sdk_publicRelease$annotations() {
        }

        public final int getSTENCIL_SIZE$sdk_publicRelease() {
            return EGLConfigChooser.STENCIL_SIZE;
        }

        public final void setSTENCIL_SIZE$sdk_publicRelease(int i7) {
            EGLConfigChooser.STENCIL_SIZE = i7;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$DepthStencilFormat;", "", EasyDriveProp.VALUE, "", "(Ljava/lang/String;II)V", "getValue", "()I", "setValue", "(I)V", "Format16Depth8Stencil", "Format24Depth8Stencil", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum DepthStencilFormat {
        Format16Depth8Stencil(1),
        Format24Depth8Stencil(0);

        private int value;

        DepthStencilFormat(int i7) {
            this.value = i7;
        }

        public final int getValue() {
            return this.value;
        }

        public final void setValue(int i7) {
            this.value = i7;
        }
    }

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001c"}, d2 = {"com/mapbox/maps/renderer/egl/EGLConfigChooser$chooseBestMatchConfig$Config", "", "bufferFormat", "Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$BufferFormat;", "depthStencilFormat", "Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$DepthStencilFormat;", "isNotConformant", "", "isCaveat", "index", "", "config", "Ljavax/microedition/khronos/egl/EGLConfig;", "samples", "(Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$BufferFormat;Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$DepthStencilFormat;ZZILjavax/microedition/khronos/egl/EGLConfig;I)V", "getBufferFormat", "()Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$BufferFormat;", "getConfig", "()Ljavax/microedition/khronos/egl/EGLConfig;", "getDepthStencilFormat", "()Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$DepthStencilFormat;", "getIndex", "()I", "()Z", "getSamples", "compareTo", "other", "(Lcom/mapbox/maps/renderer/egl/EGLConfigChooser$chooseBestMatchConfig$Config;)I", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Config implements Comparable<Config> {

        @NotNull
        private final BufferFormat bufferFormat;

        @NotNull
        private final EGLConfig config;

        @NotNull
        private final DepthStencilFormat depthStencilFormat;
        private final int index;
        private final boolean isCaveat;
        private final boolean isNotConformant;
        private final int samples;

        public Config(@NotNull BufferFormat bufferFormat, @NotNull DepthStencilFormat depthStencilFormat, boolean z6, boolean z7, int i7, @NotNull EGLConfig config, int i8) {
            Intrinsics.j(bufferFormat, "bufferFormat");
            Intrinsics.j(depthStencilFormat, "depthStencilFormat");
            Intrinsics.j(config, "config");
            this.bufferFormat = bufferFormat;
            this.depthStencilFormat = depthStencilFormat;
            this.isNotConformant = z6;
            this.isCaveat = z7;
            this.index = i7;
            this.config = config;
            this.samples = i8;
        }

        @NotNull
        public final BufferFormat getBufferFormat() {
            return this.bufferFormat;
        }

        @NotNull
        public final EGLConfig getConfig() {
            return this.config;
        }

        @NotNull
        public final DepthStencilFormat getDepthStencilFormat() {
            return this.depthStencilFormat;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getSamples() {
            return this.samples;
        }

        /* JADX INFO: renamed from: isCaveat, reason: from getter */
        public final boolean getIsCaveat() {
            return this.isCaveat;
        }

        /* JADX INFO: renamed from: isNotConformant, reason: from getter */
        public final boolean getIsNotConformant() {
            return this.isNotConformant;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NotNull Config other) {
            Intrinsics.j(other, "other");
            int iCompare = Integer.compare(this.bufferFormat.getValue(), other.bufferFormat.getValue());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Integer.compare(this.depthStencilFormat.getValue(), other.depthStencilFormat.getValue());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Boolean.compare(this.isNotConformant, other.isNotConformant);
            if (iCompare3 != 0) {
                return iCompare3;
            }
            int iCompare4 = Boolean.compare(this.isCaveat, other.isCaveat);
            if (iCompare4 != 0) {
                return iCompare4;
            }
            int iCompare5 = Integer.compare(this.index, other.index);
            if (iCompare5 != 0) {
                return iCompare5;
            }
            return 0;
        }
    }

    public EGLConfigChooser(boolean z6, int i7) {
        this.translucentSurface = z6;
        this.antialiasingSampleCount = i7;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0115  */
    private final EGLConfig chooseBestMatchConfig(EGL10 egl, EGLDisplay display, EGLConfig[] configs) {
        boolean z6;
        ArrayList arrayList;
        BufferFormat bufferFormat;
        EGLConfig[] eGLConfigArr = configs;
        ArrayList arrayList2 = new ArrayList();
        int length = eGLConfigArr.length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            EGLConfig eGLConfig = eGLConfigArr[i7];
            int i9 = i7 + 1;
            i8++;
            int configAttr = getConfigAttr(egl, display, eGLConfig, 12327);
            int configAttr2 = getConfigAttr(egl, display, eGLConfig, EGL_CONFORMANT);
            int configAttr3 = getConfigAttr(egl, display, eGLConfig, 12320);
            int configAttr4 = getConfigAttr(egl, display, eGLConfig, 12324);
            int configAttr5 = getConfigAttr(egl, display, eGLConfig, 12323);
            int configAttr6 = getConfigAttr(egl, display, eGLConfig, 12322);
            int configAttr7 = getConfigAttr(egl, display, eGLConfig, 12321);
            int configAttr8 = getConfigAttr(egl, display, eGLConfig, 12325);
            int i10 = length;
            int configAttr9 = getConfigAttr(egl, display, eGLConfig, 12326);
            int configAttr10 = getConfigAttr(egl, display, eGLConfig, 12338);
            ArrayList arrayList3 = arrayList2;
            int configAttr11 = getConfigAttr(egl, display, eGLConfig, 12337);
            if (!this.eglChooserSuccess) {
                return null;
            }
            boolean z7 = (configAttr8 == 24 || configAttr8 == 16) & (configAttr9 == 8);
            if (getAntialiasingEnabled()) {
                z6 = (configAttr11 >= this.antialiasingSampleCount) & z7 & (configAttr10 >= 1);
            } else {
                z6 = z7 & (configAttr10 == 0) & (configAttr11 == 0);
            }
            if (z6) {
                if (configAttr3 == 16 && configAttr4 == 5 && configAttr5 == 6 && configAttr6 == 5 && configAttr7 == 0) {
                    bufferFormat = BufferFormat.Format16Bit;
                } else if (configAttr3 == 32 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8 && configAttr7 == 0) {
                    bufferFormat = BufferFormat.Format32BitNoAlpha;
                } else if (configAttr3 == 32 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8 && configAttr7 == 8) {
                    bufferFormat = BufferFormat.Format32BitAlpha;
                } else {
                    bufferFormat = (configAttr3 == 24 && configAttr4 == 8 && configAttr5 == 8 && configAttr6 == 8 && configAttr7 == 0) ? BufferFormat.Format24Bit : BufferFormat.Unknown;
                }
                DepthStencilFormat depthStencilFormat = (configAttr8 == 16 && configAttr9 == 8) ? DepthStencilFormat.Format16Depth8Stencil : DepthStencilFormat.Format24Depth8Stencil;
                boolean z8 = (configAttr2 & 4) != 4;
                boolean z9 = configAttr != 12344;
                if (bufferFormat != BufferFormat.Unknown) {
                    Config config = new Config(bufferFormat, depthStencilFormat, z8, z9, i8, eGLConfig, configAttr11);
                    arrayList = arrayList3;
                    arrayList.add(config);
                } else {
                    arrayList = arrayList3;
                }
            } else {
                arrayList = arrayList3;
            }
            eGLConfigArr = configs;
            arrayList2 = arrayList;
            length = i10;
            i7 = i9;
        }
        ArrayList arrayList4 = arrayList2;
        if (arrayList4.size() == 0) {
            MapboxLogger.logE(TAG, "No matching configurations after filtering");
            return null;
        }
        j.y(arrayList4);
        Object obj = arrayList4.get(0);
        Intrinsics.i(obj, "matches[0]");
        Config config2 = (Config) obj;
        if (config2.getIsCaveat()) {
            MapboxLogger.logW(TAG, "Chosen config has a caveat.");
        }
        if (config2.getIsNotConformant()) {
            MapboxLogger.logW(TAG, "Chosen config is not conformant.");
        }
        if (getAntialiasingEnabled() && config2.getSamples() != this.antialiasingSampleCount) {
            MapboxLogger.logW(TAG, "Antialiasing was specified with sample count = " + this.antialiasingSampleCount + " but MSAA x" + config2.getSamples() + " was applied as closest one supported.");
        }
        return config2.getConfig();
    }

    private final boolean getAntialiasingEnabled() {
        return this.antialiasingSampleCount > 1;
    }

    private final int getConfigAttr(EGL10 egl, EGLDisplay display, EGLConfig config, int attributeName) {
        int[] iArr = new int[1];
        if (!egl.eglGetConfigAttrib(display, config, attributeName, iArr)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(MapboxConstants.getMAPBOX_LOCALE(), "eglGetConfigAttrib(%d) returned error %d", Arrays.copyOf(new Object[]{Integer.valueOf(attributeName), Integer.valueOf(egl.eglGetError())}, 2));
            Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
            MapboxLogger.logE(TAG, str);
            this.eglChooserSuccess = false;
        }
        return iArr[0];
    }

    private final int[] getConfigAttributes() {
        boolean z6 = inEmulator() || inGenymotion();
        MapboxLogger.logI(TAG, Intrinsics.s("In emulator: ", Boolean.valueOf(z6)));
        int[] iArr = new int[20];
        iArr[0] = 12327;
        iArr[1] = 12344;
        iArr[2] = 12339;
        iArr[3] = 4;
        iArr[4] = 12320;
        iArr[5] = 16;
        iArr[6] = 12324;
        iArr[7] = 5;
        iArr[8] = 12323;
        iArr[9] = 6;
        iArr[10] = 12322;
        iArr[11] = 5;
        iArr[12] = 12321;
        iArr[13] = this.translucentSurface ? 8 : 0;
        iArr[14] = 12325;
        iArr[15] = 16;
        iArr[16] = 12326;
        iArr[17] = STENCIL_SIZE;
        iArr[18] = 12352;
        iArr[19] = 4;
        return ArraysKt___ArraysJvmKt.r(ArraysKt___ArraysJvmKt.s(ArraysKt___ArraysJvmKt.s(iArr, getAntialiasingEnabled() ? new int[]{12338, 1, 12337, this.antialiasingSampleCount} : new int[0]), z6 ? new int[]{EGL_CONFORMANT, 4, 12351, 12430} : new int[0]), 12344);
    }

    private final int[] getNumberOfConfigurations(EGL10 egl, EGLDisplay display) {
        int[] iArr = new int[1];
        int i7 = this.antialiasingSampleCount;
        boolean z6 = false;
        while (!z6) {
            if (!egl.eglChooseConfig(display, getConfigAttributes(), null, 0, iArr) || iArr[0] < 1) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
                String str = String.format(MapboxConstants.getMAPBOX_LOCALE(), "eglChooseConfig returned error %d", Arrays.copyOf(new Object[]{Integer.valueOf(egl.eglGetError())}, 1));
                Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
                MapboxLogger.logE(TAG, str);
                if (this.antialiasingSampleCount <= 1) {
                    MapboxLogger.logE(TAG, "No suitable EGL configs were found.");
                    iArr[0] = 0;
                    this.eglChooserSuccess = false;
                    return iArr;
                }
                MapboxLogger.logW(TAG, "Reducing sample count in 2 times for MSAA as EGL_SAMPLES=" + this.antialiasingSampleCount + " is not supported");
                this.antialiasingSampleCount = this.antialiasingSampleCount / 2;
            } else {
                z6 = true;
            }
        }
        int i8 = this.antialiasingSampleCount;
        if (i7 != i8) {
            if (i8 == 1) {
                MapboxLogger.logW(TAG, "Found EGL configs only with MSAA disabled.");
            } else {
                MapboxLogger.logW(TAG, "Found EGL configs with MSAA enabled, EGL_SAMPLES=" + this.antialiasingSampleCount + '.');
            }
        }
        this.eglChooserSuccess = true;
        return iArr;
    }

    private final EGLConfig[] getPossibleConfigurations(EGL10 egl, EGLDisplay display, int[] numConfigs) {
        EGLConfig[] eGLConfigArr = new EGLConfig[numConfigs[0]];
        if (!egl.eglChooseConfig(display, getConfigAttributes(), eGLConfigArr, numConfigs[0], numConfigs)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
            String str = String.format(MapboxConstants.getMAPBOX_LOCALE(), "Weird: eglChooseConfig() returned error %d although ran fine before.", Arrays.copyOf(new Object[]{Integer.valueOf(egl.eglGetError())}, 1));
            Intrinsics.i(str, "java.lang.String.format(locale, format, *args)");
            MapboxLogger.logE(TAG, str);
            this.eglChooserSuccess = false;
        }
        return (EGLConfig[]) ArraysKt___ArraysKt.k0(eGLConfigArr);
    }

    private final boolean inEmulator() {
        String FINGERPRINT = Build.FINGERPRINT;
        Intrinsics.i(FINGERPRINT, "FINGERPRINT");
        if (!m.I(FINGERPRINT, "generic", false, 2, null)) {
            Intrinsics.i(FINGERPRINT, "FINGERPRINT");
            if (!m.I(FINGERPRINT, "unknown", false, 2, null)) {
                String MODEL = Build.MODEL;
                Intrinsics.i(MODEL, "MODEL");
                if (!StringsKt__StringsKt.N(MODEL, "google_sdk", false, 2, null)) {
                    Intrinsics.i(MODEL, "MODEL");
                    if (!StringsKt__StringsKt.N(MODEL, "Emulator", false, 2, null)) {
                        Intrinsics.i(MODEL, "MODEL");
                        if (!StringsKt__StringsKt.N(MODEL, "Android SDK built for x86", false, 2, null)) {
                            String BRAND = Build.BRAND;
                            Intrinsics.i(BRAND, "BRAND");
                            if (!m.I(BRAND, "generic", false, 2, null)) {
                                String DEVICE = Build.DEVICE;
                                Intrinsics.i(DEVICE, "DEVICE");
                                if (!m.I(DEVICE, "generic", false, 2, null) && !Intrinsics.e("google_sdk", Build.PRODUCT) && System.getProperty("ro.kernel.qemu") == null) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    private final boolean inGenymotion() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.i(MANUFACTURER, "MANUFACTURER");
        return StringsKt__StringsKt.N(MANUFACTURER, "Genymotion", false, 2, null);
    }

    @Nullable
    public final EGLConfig chooseConfig(@NotNull EGL10 egl, @NotNull EGLDisplay display) {
        Intrinsics.j(egl, "egl");
        Intrinsics.j(display, "display");
        int[] numberOfConfigurations = getNumberOfConfigurations(egl, display);
        if (!this.eglChooserSuccess) {
            return null;
        }
        if (numberOfConfigurations[0] < 1) {
            MapboxLogger.logE(TAG, "eglChooseConfig() returned no configs at all.");
            return null;
        }
        EGLConfig[] possibleConfigurations = getPossibleConfigurations(egl, display, numberOfConfigurations);
        if (!this.eglChooserSuccess) {
            return null;
        }
        EGLConfig eGLConfigChooseBestMatchConfig = chooseBestMatchConfig(egl, display, possibleConfigurations);
        if (eGLConfigChooseBestMatchConfig != null) {
            return eGLConfigChooseBestMatchConfig;
        }
        MapboxLogger.logE(TAG, "No config chosen, see log above for concrete error.");
        return null;
    }
}
