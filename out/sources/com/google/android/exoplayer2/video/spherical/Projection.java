package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }

        public SubMesh getSubMesh(int i7) {
            return this.subMeshes[i7];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int i7, float[] fArr, float[] fArr2, int i8) {
            this.textureId = i7;
            Assertions.checkArgument(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i8;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    public Projection(Mesh mesh, int i7) {
        this(mesh, mesh, i7);
    }

    public static Projection createEquirectangular(int i7) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i7);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i7) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i7;
        this.singleMesh = mesh == mesh2;
    }

    public static Projection createEquirectangular(float f7, int i7, int i8, float f8, float f9, int i9) {
        int i10;
        int i11;
        int i12;
        float[] fArr;
        int i13;
        int i14 = i7;
        int i15 = i8;
        Assertions.checkArgument(f7 > 0.0f);
        Assertions.checkArgument(i14 >= 1);
        Assertions.checkArgument(i15 >= 1);
        Assertions.checkArgument(f8 > 0.0f && f8 <= 180.0f);
        Assertions.checkArgument(f9 > 0.0f && f9 <= 360.0f);
        float radians = (float) Math.toRadians(f8);
        float radians2 = (float) Math.toRadians(f9);
        float f10 = radians / i14;
        float f11 = radians2 / i15;
        int i16 = i15 + 1;
        int i17 = ((i16 * 2) + 2) * i14;
        float[] fArr2 = new float[i17 * 3];
        float[] fArr3 = new float[i17 * 2];
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        while (i18 < i14) {
            float f12 = radians / 2.0f;
            float f13 = (i18 * f10) - f12;
            int i21 = i18 + 1;
            float f14 = (i21 * f10) - f12;
            int i22 = 0;
            while (i22 < i16) {
                float f15 = f13;
                int i23 = i21;
                int i24 = 2;
                int i25 = 0;
                while (i25 < i24) {
                    float f16 = i22 * f11;
                    float f17 = f11;
                    int i26 = i22;
                    double d7 = f7;
                    float f18 = f10;
                    double d8 = (f16 + 3.1415927f) - (radians2 / 2.0f);
                    int i27 = i25;
                    double d9 = i25 == 0 ? f15 : f14;
                    float[] fArr4 = fArr3;
                    float f19 = f14;
                    fArr2[i19] = -((float) (Math.sin(d8) * d7 * Math.cos(d9)));
                    float f20 = radians;
                    float f21 = radians2;
                    fArr2[i19 + 1] = (float) (d7 * Math.sin(d9));
                    int i28 = i19 + 3;
                    fArr2[i19 + 2] = (float) (d7 * Math.cos(d8) * Math.cos(d9));
                    fArr4[i20] = f16 / f21;
                    int i29 = i20 + 2;
                    fArr4[i20 + 1] = ((i18 + i27) * f18) / f20;
                    if (i26 == 0 && i27 == 0) {
                        i10 = i8;
                        i11 = i26;
                        i12 = i27;
                    } else {
                        i10 = i8;
                        i11 = i26;
                        i12 = i27;
                        if (i11 != i10 || i12 != 1) {
                            fArr = fArr4;
                            i13 = 2;
                            i20 = i29;
                            i19 = i28;
                        }
                        i25 = i12 + 1;
                        i15 = i10;
                        i22 = i11;
                        fArr3 = fArr;
                        radians = f20;
                        i16 = i16;
                        f11 = f17;
                        radians2 = f21;
                        f14 = f19;
                        i24 = i13;
                        f10 = f18;
                    }
                    System.arraycopy(fArr2, i19, fArr2, i28, 3);
                    i19 += 6;
                    fArr = fArr4;
                    i13 = 2;
                    System.arraycopy(fArr, i20, fArr, i29, 2);
                    i20 += 4;
                    i25 = i12 + 1;
                    i15 = i10;
                    i22 = i11;
                    fArr3 = fArr;
                    radians = f20;
                    i16 = i16;
                    f11 = f17;
                    radians2 = f21;
                    f14 = f19;
                    i24 = i13;
                    f10 = f18;
                }
                float f22 = radians2;
                int i30 = i22;
                int i31 = i15;
                int i32 = i30 + 1;
                i21 = i23;
                f10 = f10;
                radians2 = f22;
                f14 = f14;
                f13 = f15;
                i15 = i31;
                i22 = i32;
            }
            i14 = i7;
            i18 = i21;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr2, fArr3, 1)), i9);
    }
}
