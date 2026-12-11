package p000;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m82 extends DataSetObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ p82 f10410a;

    public m82(p82 p82Var) {
        this.f10410a = p82Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        p82 p82Var = this.f10410a;
        if (p82Var.f13237O.isShowing()) {
            p82Var.show();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f10410a.dismiss();
    }
}
