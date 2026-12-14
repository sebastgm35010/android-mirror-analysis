package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class dh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4891a = "precision highp float;varying vec4 a;varying vec2 b;uniform mat4 c,d;uniform vec3 e;attribute vec3 f;attribute vec2 g;attribute vec3 h;void main(){gl_Position=d*c*vec4(f,1);float i=clamp(abs(dot(e,h)),0.,1.)*.3+.7;a=vec4(i,i,i,1);b=vec2(g.x,1.-g.y);}";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4892b = "precision mediump float;varying vec4 a;varying vec2 b;uniform sampler2D i;void main(){vec4 j=texture2D(i,b);gl_FragColor=j*a;}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dg f4893c = new dg();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final df f4894d = new df();
}
