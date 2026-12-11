package io.ktor.client.plugins.observer;

import kotlin.coroutines.Continuation;
import p000.bf2;
import p000.fa0;
import p000.jr0;
import p000.xh2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ResponseObserverContextJvmKt {
    public static final Object getResponseObserverContext(Continuation<? super fa0> continuation) {
        if (continuation.getContext().get(bf2.f1498a) == null) {
            return jr0.f8629a;
        }
        xh2.m11303i();
        return null;
    }
}
