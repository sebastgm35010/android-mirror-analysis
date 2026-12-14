package com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4128a = "precision highp float;varying vec2 a;varying vec4 b;uniform mat4 c;uniform mat3 d;uniform ivec2 e[4];uniform float f;attribute vec4 g;attribute vec2 h;attribute float i;vec4 m(ivec2 j){vec4 k;float l=float(j.x);k.r=mod(l,256.);l-=k.r;k.a=l/256.;if(k.a!=0.){l=float(j.y);k.b=mod(l,256.);l-=k.b;k.g=l/256.;}return k/255.;}void main(){ivec2 j=e[int(i)];b=m(j);if(b.a==0.){gl_Position=vec4(0);return;}gl_Position=c*g;a=(d*vec3(h,1)).xy;b*=f;}";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4129b = "precision mediump float;varying vec2 a;varying vec4 b;uniform sampler2D j;void main(){gl_FragColor=b*texture2D(j,a);}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final at f4130c = new at();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final as f4131d = new as();
}
