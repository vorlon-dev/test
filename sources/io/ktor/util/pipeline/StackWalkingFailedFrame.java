package io.ktor.util.pipeline;

import io.ktor.util.StackFramesJvmKt;
import kotlin.coroutines.Continuation;
import p000.C1337dz;
import p000.fa0;
import p000.fm3;
import p000.jr0;
import p000.ra0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StackWalkingFailedFrame implements ra0, Continuation<?> {
    public static final StackWalkingFailedFrame INSTANCE = new StackWalkingFailedFrame();

    private StackWalkingFailedFrame() {
    }

    @Override // p000.ra0
    public ra0 getCallerFrame() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public fa0 getContext() {
        return jr0.f8629a;
    }

    public StackTraceElement getStackTraceElement() {
        C1337dz c1337dzM3701a = fm3.m3701a(StackWalkingFailed.class);
        StackWalkingFailed stackWalkingFailed = StackWalkingFailed.INSTANCE;
        return StackFramesJvmKt.createStackTraceElement(c1337dzM3701a, "failedToCaptureStackFrame", "StackWalkingFailed.kt", 8);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        StackWalkingFailed.INSTANCE.failedToCaptureStackFrame();
    }
}
