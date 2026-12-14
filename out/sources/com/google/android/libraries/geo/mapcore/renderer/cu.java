package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class cu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4821a = "precision highp float;varying vec4 a;varying vec2 b;attribute vec3 c;attribute vec2 d;uniform vec2 e,f;void main(){gl_Position.x=c.x/e.x*2.-1.;gl_Position.y=c.y/e.y*-2.+1.;gl_Position.z=0.;gl_Position.w=1.;b=d*f;a=vec4(c.z);}";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4822b = "precision mediump float;varying vec4 a;varying vec2 b;uniform sampler2D g;void main(){gl_FragColor=a*texture2D(g,b);}";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ct f4823c = new ct();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cs f4824d = new cs();
}
