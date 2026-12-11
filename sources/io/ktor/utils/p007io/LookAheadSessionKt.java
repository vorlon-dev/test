package io.ktor.utils.p007io;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LookAheadSessionKt {
    public static final Object lookAhead(ByteReadChannel byteReadChannel, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objInvoke = ba1Var.invoke(new LookAheadSuspendSession(byteReadChannel), continuation);
        return objInvoke == vz1.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }

    public static final Object lookAheadSuspend(ByteReadChannel byteReadChannel, ba1 ba1Var, Continuation<? super Unit> continuation) {
        Object objInvoke = ba1Var.invoke(new LookAheadSuspendSession(byteReadChannel), continuation);
        return objInvoke == vz1.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
    }
}
