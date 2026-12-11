package io.ktor.util.pipeline;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.fa0;
import p000.ra0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SuspendFunctionGun$continuation$1 implements Continuation<Unit>, ra0 {
    private int currentIndex = Integer.MIN_VALUE;
    final /* synthetic */ SuspendFunctionGun<TSubject, TContext> this$0;

    public SuspendFunctionGun$continuation$1(SuspendFunctionGun<TSubject, TContext> suspendFunctionGun) {
        this.this$0 = suspendFunctionGun;
    }

    private final Continuation<?> peekContinuation() {
        if (this.currentIndex == Integer.MIN_VALUE) {
            this.currentIndex = ((SuspendFunctionGun) this.this$0).lastSuspensionIndex;
        }
        if (this.currentIndex < 0) {
            this.currentIndex = Integer.MIN_VALUE;
            return null;
        }
        try {
            Continuation<?>[] continuationArr = ((SuspendFunctionGun) this.this$0).suspensions;
            int i = this.currentIndex;
            Continuation<?> continuation = continuationArr[i];
            if (continuation == null) {
                return StackWalkingFailedFrame.INSTANCE;
            }
            this.currentIndex = i - 1;
            return continuation;
        } catch (Throwable unused) {
            return StackWalkingFailedFrame.INSTANCE;
        }
    }

    @Override // p000.ra0
    public ra0 getCallerFrame() {
        Continuation<?> continuationPeekContinuation = peekContinuation();
        if (continuationPeekContinuation instanceof ra0) {
            return (ra0) continuationPeekContinuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public fa0 getContext() {
        Continuation continuation = ((SuspendFunctionGun) this.this$0).suspensions[((SuspendFunctionGun) this.this$0).lastSuspensionIndex];
        if (continuation != this && continuation != null) {
            return continuation.getContext();
        }
        int i = ((SuspendFunctionGun) this.this$0).lastSuspensionIndex - 1;
        while (i >= 0) {
            int i2 = i - 1;
            Continuation continuation2 = ((SuspendFunctionGun) this.this$0).suspensions[i];
            if (continuation2 != this && continuation2 != null) {
                return continuation2.getContext();
            }
            i = i2;
        }
        C0522cg.m1953m("Not started");
        return null;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        boolean zM12279isFailureimpl = Result.m12279isFailureimpl(obj);
        SuspendFunctionGun<TSubject, TContext> suspendFunctionGun = this.this$0;
        if (!zM12279isFailureimpl) {
            suspendFunctionGun.loop(false);
            return;
        }
        Throwable thM12276exceptionOrNullimpl = Result.m12276exceptionOrNullimpl(obj);
        thM12276exceptionOrNullimpl.getClass();
        suspendFunctionGun.resumeRootWith(Result.m12273constructorimpl(new Result.Failure(thM12276exceptionOrNullimpl)));
    }

    public final void setCurrentIndex(int i) {
        this.currentIndex = i;
    }
}
