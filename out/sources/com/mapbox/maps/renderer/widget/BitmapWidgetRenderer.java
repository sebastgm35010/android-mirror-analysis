package com.mapbox.maps.renderer.widget;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import androidx.annotation.AnyThread;
import androidx.work.Data;
import com.mapbox.maps.renderer.gl.GlUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001>B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010,\u001a\u00020\u0005H\u0017J\b\u0010-\u001a\u00020\fH\u0017J\b\u0010.\u001a\u00020\fH\u0002J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0016J\b\u00103\u001a\u000200H\u0016J\b\u00104\u001a\u000200H\u0016J\b\u00105\u001a\u000200H\u0016J\u0010\u00106\u001a\u0002002\u0006\u00107\u001a\u00020\u0005H\u0017J\u0010\u00108\u001a\u0002002\u0006\u00109\u001a\u00020\fH\u0017J\b\u0010:\u001a\u000200H\u0002J\b\u0010;\u001a\u00020\fH\u0002J\u0010\u0010(\u001a\u0002002\u0006\u0010\u0002\u001a\u00020\u0003H\u0007J\b\u0010<\u001a\u000200H\u0002J\b\u0010=\u001a\u000200H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158W@WX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/mapbox/maps/renderer/widget/BitmapWidgetRenderer;", "Lcom/mapbox/maps/renderer/widget/WidgetRenderer;", "bitmap", "Landroid/graphics/Bitmap;", "position", "Lcom/mapbox/maps/renderer/widget/WidgetPosition;", "(Landroid/graphics/Bitmap;Lcom/mapbox/maps/renderer/widget/WidgetPosition;)V", "attributeTexturePosition", "", "attributeVertexPosition", "fragmentShader", "halfBitmapHeight", "", "halfBitmapWidth", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "mvpMatrix", "", "mvpMatrixBuffer", "Ljava/nio/FloatBuffer;", "<set-?>", "", "needRender", "getNeedRender", "()Z", "setNeedRender", "(Z)V", "program", "rotationDegrees", "rotationMatrix", "screenMatrix", "surfaceHeight", "surfaceWidth", "texturePositionBuffer", "textures", "", "translateMatrix", "translateRotate", "uniformMvpMatrix", "uniformTexture", "updateBitmap", "updateMatrix", "vertexPositionBuffer", "vertexShader", "getPosition", "getRotation", "leftX", "onSurfaceChanged", "", "width", "height", "prepare", "release", "render", "setPosition", "widgetPosition", "setRotation", "angleDegrees", "textureFromBitmapIfChanged", "topY", "updateTranslateMatrix", "updateVertexBuffer", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class BitmapWidgetRenderer implements WidgetRenderer {

    @Deprecated
    public static final int BYTES_PER_FLOAT = 4;

    @Deprecated
    public static final int COORDS_PER_VERTEX = 2;

    @Deprecated
    public static final int VERTEX_COUNT = 4;

    @Deprecated
    public static final int VERTEX_STRIDE = 8;
    private int attributeTexturePosition;
    private int attributeVertexPosition;

    @Nullable
    private Bitmap bitmap;
    private int fragmentShader;
    private float halfBitmapHeight;
    private float halfBitmapWidth;

    @NotNull
    private final ReentrantLock lock;

    @NotNull
    private final float[] mvpMatrix;

    @NotNull
    private final FloatBuffer mvpMatrixBuffer;
    private boolean needRender;

    @NotNull
    private volatile WidgetPosition position;
    private int program;
    private volatile float rotationDegrees;

    @NotNull
    private final float[] rotationMatrix;

    @NotNull
    private float[] screenMatrix;
    private int surfaceHeight;
    private int surfaceWidth;

    @NotNull
    private final FloatBuffer texturePositionBuffer;

    @NotNull
    private final int[] textures;

    @NotNull
    private final float[] translateMatrix;

    @NotNull
    private float[] translateRotate;
    private int uniformMvpMatrix;
    private int uniformTexture;
    private boolean updateBitmap;
    private boolean updateMatrix;

    @NotNull
    private final FloatBuffer vertexPositionBuffer;
    private int vertexShader;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String VERTEX_SHADER_CODE = "precision highp float;\nuniform mat4 uMvpMatrix;\nattribute vec2 aPosition;\nattribute vec2 aCoordinate;\nvarying vec2 vCoordinate;\nvoid main() {\n  vCoordinate = aCoordinate;\n  gl_Position = uMvpMatrix * vec4(aPosition, 0.0, 1.0);\n}";

    @Deprecated
    @NotNull
    private static final String FRAGMENT_SHADER_CODE = "precision mediump float;\nuniform sampler2D uTexture;\nvarying vec2 vCoordinate;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vCoordinate);\n}";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/renderer/widget/BitmapWidgetRenderer$Companion;", "", "()V", "BYTES_PER_FLOAT", "", "COORDS_PER_VERTEX", "FRAGMENT_SHADER_CODE", "", "getFRAGMENT_SHADER_CODE", "()Ljava/lang/String;", "VERTEX_COUNT", "VERTEX_SHADER_CODE", "getVERTEX_SHADER_CODE", "VERTEX_STRIDE", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getFRAGMENT_SHADER_CODE() {
            return BitmapWidgetRenderer.FRAGMENT_SHADER_CODE;
        }

        @NotNull
        public final String getVERTEX_SHADER_CODE() {
            return BitmapWidgetRenderer.VERTEX_SHADER_CODE;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WidgetPosition.Vertical.values().length];
            iArr[WidgetPosition.Vertical.TOP.ordinal()] = 1;
            iArr[WidgetPosition.Vertical.CENTER.ordinal()] = 2;
            iArr[WidgetPosition.Vertical.BOTTOM.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WidgetPosition.Horizontal.values().length];
            iArr2[WidgetPosition.Horizontal.LEFT.ordinal()] = 1;
            iArr2[WidgetPosition.Horizontal.CENTER.ordinal()] = 2;
            iArr2[WidgetPosition.Horizontal.RIGHT.ordinal()] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public BitmapWidgetRenderer(@Nullable Bitmap bitmap, @NotNull WidgetPosition position) {
        Intrinsics.j(position, "position");
        this.bitmap = bitmap;
        this.position = position;
        this.lock = new ReentrantLock();
        Bitmap bitmap2 = this.bitmap;
        this.halfBitmapWidth = (bitmap2 == null ? 0 : bitmap2.getWidth()) / 2.0f;
        Bitmap bitmap3 = this.bitmap;
        this.halfBitmapHeight = (bitmap3 == null ? 0 : bitmap3.getHeight()) / 2.0f;
        this.textures = new int[]{0};
        this.screenMatrix = new float[16];
        this.translateRotate = new float[16];
        GlUtils glUtils = GlUtils.INSTANCE;
        this.rotationMatrix = glUtils.getIdentityMatrix();
        this.translateMatrix = glUtils.getIdentityMatrix();
        float[] identityMatrix = glUtils.getIdentityMatrix();
        this.mvpMatrix = identityMatrix;
        this.mvpMatrixBuffer = glUtils.toFloatBuffer(identityMatrix);
        this.updateBitmap = true;
        this.updateMatrix = true;
        this.vertexPositionBuffer = glUtils.toFloatBuffer(new float[8]);
        this.texturePositionBuffer = glUtils.toFloatBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
        this.needRender = true;
    }

    private final float leftX() {
        float f7;
        float offsetX = this.position.getOffsetX();
        int i7 = WhenMappings.$EnumSwitchMapping$1[this.position.getHorizontalAlignment().ordinal()];
        if (i7 == 1) {
            f7 = this.halfBitmapWidth;
        } else if (i7 == 2) {
            f7 = this.surfaceWidth / 2;
        } else {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f7 = this.surfaceWidth - this.halfBitmapWidth;
        }
        return offsetX + f7;
    }

    private final void textureFromBitmapIfChanged() {
        if (!this.updateBitmap || this.bitmap == null) {
            return;
        }
        int[] iArr = this.textures;
        if (iArr[0] == 0) {
            GLES20.glGenTextures(1, iArr, 0);
        }
        GLES20.glBindTexture(3553, this.textures[0]);
        GLES20.glTexParameterf(3553, 10241, 9728.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLUtils.texImage2D(3553, 0, this.bitmap, 0);
        GLES20.glBindTexture(3553, 0);
        this.updateBitmap = false;
    }

    private final float topY() {
        float f7;
        float offsetY = this.position.getOffsetY();
        int i7 = WhenMappings.$EnumSwitchMapping$0[this.position.getVerticalAlignment().ordinal()];
        if (i7 == 1) {
            f7 = this.halfBitmapHeight;
        } else if (i7 == 2) {
            f7 = this.surfaceHeight / 2;
        } else {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f7 = this.surfaceHeight - this.halfBitmapHeight;
        }
        return offsetY + f7;
    }

    private final void updateTranslateMatrix() {
        Matrix.setIdentityM(this.translateMatrix, 0);
        Matrix.translateM(this.translateMatrix, 0, leftX(), topY(), 0.0f);
        this.updateMatrix = true;
        setNeedRender(true);
    }

    private final void updateVertexBuffer() {
        GlUtils glUtils = GlUtils.INSTANCE;
        FloatBuffer floatBuffer = this.vertexPositionBuffer;
        float f7 = this.halfBitmapWidth;
        float f8 = this.halfBitmapHeight;
        glUtils.put(floatBuffer, -f7, -f8, -f7, f8, f7, -f8, f7, f8);
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    @AnyThread
    public boolean getNeedRender() {
        return this.needRender;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    @AnyThread
    @NotNull
    public WidgetPosition getPosition() {
        return this.position;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    @AnyThread
    /* JADX INFO: renamed from: getRotation, reason: from getter */
    public float getRotationDegrees() {
        return this.rotationDegrees;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void onSurfaceChanged(int width, int height) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.surfaceWidth = width;
            this.surfaceHeight = height;
            GlUtils.INSTANCE.put(this.screenMatrix, 2.0f / width, 0.0f, 0.0f, 0.0f, 0.0f, (-2.0f) / height, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f);
            updateVertexBuffer();
            updateTranslateMatrix();
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void prepare() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            GLES20.glGetIntegerv(34921, new int[1], 0);
            GlUtils glUtils = GlUtils.INSTANCE;
            int iLoadShader = glUtils.loadShader(35633, VERTEX_SHADER_CODE);
            glUtils.checkCompileStatus(iLoadShader);
            Unit unit = Unit.f48771a;
            this.vertexShader = iLoadShader;
            int iLoadShader2 = glUtils.loadShader(35632, FRAGMENT_SHADER_CODE);
            glUtils.checkCompileStatus(iLoadShader2);
            this.fragmentShader = iLoadShader2;
            int iGlCreateProgram = GLES20.glCreateProgram();
            glUtils.checkError("glCreateProgram");
            GLES20.glAttachShader(iGlCreateProgram, this.vertexShader);
            glUtils.checkError("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, this.fragmentShader);
            glUtils.checkError("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            glUtils.checkError("glLinkProgram");
            this.program = iGlCreateProgram;
            this.uniformMvpMatrix = GLES20.glGetUniformLocation(iGlCreateProgram, "uMvpMatrix");
            glUtils.checkError("glGetUniformLocation");
            this.attributeVertexPosition = GLES20.glGetAttribLocation(this.program, "aPosition");
            glUtils.checkError("glGetAttribLocation");
            this.attributeTexturePosition = GLES20.glGetAttribLocation(this.program, "aCoordinate");
            glUtils.checkError("glGetAttribLocation");
            this.uniformTexture = GLES20.glGetUniformLocation(this.program, "uTexture");
            glUtils.checkError("glGetUniformLocation");
            setNeedRender(true);
            this.updateBitmap = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void release() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.program != 0) {
                GLES20.glDisableVertexAttribArray(this.attributeVertexPosition);
                GLES20.glDetachShader(this.program, this.vertexShader);
                GLES20.glDetachShader(this.program, this.fragmentShader);
                GLES20.glDeleteShader(this.vertexShader);
                GLES20.glDeleteShader(this.fragmentShader);
                int[] iArr = this.textures;
                GLES20.glDeleteTextures(iArr.length, iArr, 0);
                GLES20.glDeleteProgram(this.program);
                this.program = 0;
            }
            setNeedRender(false);
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    public void render() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.program == 0) {
                prepare();
            }
            GLES20.glUseProgram(this.program);
            GlUtils glUtils = GlUtils.INSTANCE;
            glUtils.checkError("glUseProgram");
            if (this.updateMatrix) {
                Matrix.setIdentityM(this.mvpMatrix, 0);
                Matrix.multiplyMM(this.translateRotate, 0, this.translateMatrix, 0, this.rotationMatrix, 0);
                Matrix.multiplyMM(this.mvpMatrix, 0, this.screenMatrix, 0, this.translateRotate, 0);
                this.mvpMatrixBuffer.rewind();
                this.mvpMatrixBuffer.put(this.mvpMatrix);
                this.mvpMatrixBuffer.rewind();
                this.updateMatrix = false;
            }
            GLES20.glUniformMatrix4fv(this.uniformMvpMatrix, 1, false, this.mvpMatrixBuffer);
            textureFromBitmapIfChanged();
            GLES20.glBindTexture(3553, this.textures[0]);
            GLES20.glUniform1i(this.uniformTexture, 0);
            GLES20.glEnableVertexAttribArray(this.attributeVertexPosition);
            glUtils.checkError("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.attributeVertexPosition, 2, 5126, false, 8, (Buffer) this.vertexPositionBuffer);
            glUtils.checkError("glVertexAttribPointer");
            GLES20.glEnableVertexAttribArray(this.attributeTexturePosition);
            glUtils.checkError("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.attributeTexturePosition, 2, 5126, false, 8, (Buffer) this.texturePositionBuffer);
            glUtils.checkError("glVertexAttribPointer");
            GLES20.glDrawArrays(5, 0, 4);
            glUtils.checkError("glDrawArrays");
            GLES20.glDisableVertexAttribArray(this.attributeVertexPosition);
            GLES20.glDisableVertexAttribArray(this.attributeTexturePosition);
            GLES20.glBindBuffer(34962, 0);
            GLES20.glBindTexture(3553, 0);
            GLES20.glUseProgram(0);
            setNeedRender(false);
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @AnyThread
    public void setNeedRender(boolean z6) {
        this.needRender = z6;
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    @AnyThread
    public void setPosition(@NotNull WidgetPosition widgetPosition) {
        Intrinsics.j(widgetPosition, "widgetPosition");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.position = widgetPosition;
            updateTranslateMatrix();
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // com.mapbox.maps.renderer.widget.WidgetRenderer
    @AnyThread
    public void setRotation(float angleDegrees) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.rotationDegrees = angleDegrees;
            Matrix.setIdentityM(this.rotationMatrix, 0);
            Matrix.setRotateM(this.rotationMatrix, 0, angleDegrees, 0.0f, 0.0f, 1.0f);
            this.updateMatrix = true;
            setNeedRender(true);
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @AnyThread
    public final void updateBitmap(@NotNull Bitmap bitmap) {
        Intrinsics.j(bitmap, "bitmap");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.bitmap = bitmap;
            this.halfBitmapWidth = bitmap.getWidth() / 2.0f;
            this.halfBitmapHeight = bitmap.getHeight() / 2.0f;
            updateTranslateMatrix();
            updateVertexBuffer();
            this.updateBitmap = true;
            this.updateMatrix = true;
            setNeedRender(true);
            Unit unit = Unit.f48771a;
        } finally {
            reentrantLock.unlock();
        }
    }
}
