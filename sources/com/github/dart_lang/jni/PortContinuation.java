package com.github.dart_lang.jni;

import kotlin.coroutines.Continuation;
import p000.cj0;
import p000.fa0;
import p000.in0;
import p000.kj0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class PortContinuation<T> implements Continuation<T> {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j) {
        this.port = j;
    }

    private native void _resumeWith(long j, Object obj);

    @Override // kotlin.coroutines.Continuation
    public fa0 getContext() {
        kj0 kj0Var = in0.f7320a;
        return cj0.f2297b;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
