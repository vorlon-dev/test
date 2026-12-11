package p000;

import android.p001os.OutcomeReceiver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wd0 implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ OutcomeReceiver f18236a;

    public wd0(OutcomeReceiver outcomeReceiver) {
        this.f18236a = outcomeReceiver;
    }

    public final void onError(Throwable th) {
        th.getClass();
        throw new ClassCastException();
    }

    public final void onResult(Object obj) {
        this.f18236a.onResult((Void) obj);
    }
}
