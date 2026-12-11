package p000;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gz5 extends wk5 implements hr5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f6260a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ a16 f6261b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gz5(a16 a16Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.f6260a = atomicReference;
        this.f6261b = a16Var;
    }

    @Override // p000.hr5
    /* JADX INFO: renamed from: K */
    public final void mo3443K(f36 f36Var) {
        AtomicReference atomicReference = this.f6260a;
        synchronized (atomicReference) {
            cs5 cs5Var = ((gu5) this.f6261b.f19021a).f6170f;
            gu5.m4323m(cs5Var);
            cs5Var.f3244C.m12036b(Integer.valueOf(f36Var.f4760a.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(f36Var);
            atomicReference.notifyAll();
        }
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        f36 f36Var = (f36) zk5.m12011a(parcel, f36.CREATOR);
        zk5.m12014d(parcel);
        mo3443K(f36Var);
        return true;
    }
}
