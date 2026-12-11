package p000;

import android.p001os.OutcomeReceiver;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m90 extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final C2891uv f10420a;

    public m90(C2891uv c2891uv) {
        super(false);
        this.f10420a = c2891uv;
    }

    public final void onError(Throwable th) {
        if (compareAndSet(false, true)) {
            this.f10420a.resumeWith(Result.m12273constructorimpl(AbstractC2425a.m6889a(th)));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f10420a.resumeWith(Result.m12273constructorimpl(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}
