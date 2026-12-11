package p000;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ez5 extends wk5 implements cr5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f4706a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez5(a16 a16Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.f4706a = atomicReference;
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(o26.CREATOR);
        zk5.m12014d(parcel);
        mo1212p(arrayListCreateTypedArrayList);
        return true;
    }

    @Override // p000.cr5
    /* JADX INFO: renamed from: p */
    public final void mo1212p(List list) {
        AtomicReference atomicReference = this.f4706a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
