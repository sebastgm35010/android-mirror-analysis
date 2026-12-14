package com.mapbox.maps.renderer.gl;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\tJ\u0016\u0010\u000f\u001a\u00020\u0004*\u00020\u00102\n\u0010\u0011\u001a\u00020\u000b\"\u00020\u0012J\u0016\u0010\u000f\u001a\u00020\u0004*\u00020\u000b2\n\u0010\u0011\u001a\u00020\u000b\"\u00020\u0012J\n\u0010\u0013\u001a\u00020\u0010*\u00020\u000b¨\u0006\u0014"}, d2 = {"Lcom/mapbox/maps/renderer/gl/GlUtils;", "", "()V", "checkCompileStatus", "", "shader", "", "checkError", "cmd", "", "getIdentityMatrix", "", "loadShader", "type", "shaderCode", "put", "Ljava/nio/FloatBuffer;", "values", "", "toFloatBuffer", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GlUtils {

    @NotNull
    public static final GlUtils INSTANCE = new GlUtils();

    private GlUtils() {
    }

    public static /* synthetic */ void checkError$default(GlUtils glUtils, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        glUtils.checkError(str);
    }

    public final void checkCompileStatus(int shader) {
    }

    public final void checkError(@Nullable String cmd) {
    }

    @NotNull
    public final float[] getIdentityMatrix() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public final int loadShader(int type, @NotNull String shaderCode) {
        Intrinsics.j(shaderCode, "shaderCode");
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, shaderCode);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    public final void put(@NotNull FloatBuffer floatBuffer, @NotNull float... values) {
        Intrinsics.j(floatBuffer, "<this>");
        Intrinsics.j(values, "values");
        floatBuffer.rewind();
        for (float f7 : values) {
            floatBuffer.put(f7);
        }
        floatBuffer.rewind();
    }

    @NotNull
    public final FloatBuffer toFloatBuffer(@NotNull float[] fArr) {
        Intrinsics.j(fArr, "<this>");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.rewind();
        Intrinsics.i(floatBufferAsFloatBuffer, "allocateDirect(size * 4)…)\n      it.rewind()\n    }");
        return floatBufferAsFloatBuffer;
    }

    public final void put(@NotNull float[] fArr, @NotNull float... values) {
        Intrinsics.j(fArr, "<this>");
        Intrinsics.j(values, "values");
        int length = values.length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            fArr[i8] = values[i7];
            i7++;
            i8++;
        }
    }
}
