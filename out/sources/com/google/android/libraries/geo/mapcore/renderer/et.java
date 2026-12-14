package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5027a = "precision highp float;varying vec4 a;varying vec2 b;uniform mat4 c;uniform mat3 d;attribute vec4 e;attribute vec4 f;attribute vec2 g;void main(){gl_Position=c*e;b=(d*vec3(g,1)).xy;a=f;}";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5028b = "precision mediump float;varying vec4 a;varying vec2 b;uniform sampler2D h;uniform float i;void main(){gl_FragColor=a*texture2D(h,b,i);}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final es f5029c = new es();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final er f5030d = new er();
}
