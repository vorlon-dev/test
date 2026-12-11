package p000;

import android.p001os.OutcomeReceiver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class vd0 implements OutcomeReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17595a;

    public final void onError(Throwable th) {
        switch (this.f17595a) {
            case 0:
                th.getClass();
                throw new ClassCastException();
            default:
                th.getClass();
                throw new ClassCastException();
        }
    }

    public final void onResult(Object obj) {
        switch (this.f17595a) {
            case 0:
                obj.getClass();
                throw new ClassCastException();
            default:
                obj.getClass();
                throw new ClassCastException();
        }
    }
}
