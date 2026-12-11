package p000;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ko5 extends wk5 implements wm5 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ xx5 f9376a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ko5(ao5 ao5Var, xx5 xx5Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.f9376a = xx5Var;
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        zze();
        return true;
    }

    @Override // p000.wm5
    public final void zze() {
        this.f9376a.run();
    }
}
