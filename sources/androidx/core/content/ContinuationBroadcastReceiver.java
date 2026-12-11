package androidx.core.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import p000.ba1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class ContinuationBroadcastReceiver extends BroadcastReceiver {
    private Continuation<?> continuation;
    private final ba1 onReceiveChecked;

    public ContinuationBroadcastReceiver(Continuation<?> continuation, ba1 ba1Var) {
        this.onReceiveChecked = ba1Var;
        this.continuation = continuation;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            this.onReceiveChecked.invoke(this, intent);
        } catch (Throwable th) {
            Continuation<?> continuation = this.continuation;
            if (continuation == null) {
                throw th;
            }
            continuation.resumeWith(Result.m12273constructorimpl(new Result.Failure(th)));
            this.continuation = null;
        }
    }
}
