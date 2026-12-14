package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: classes3.dex */
public interface TreeNode {
    JsonToken asToken();

    JsonParser.NumberType numberType();

    JsonParser traverse();
}
