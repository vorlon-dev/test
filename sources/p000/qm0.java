package p000;

import android.app.Dialog;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qm0 extends a71 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ a71 f14240a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ rm0 f14241b;

    public qm0(rm0 rm0Var, a71 a71Var) {
        this.f14241b = rm0Var;
        this.f14240a = a71Var;
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: b */
    public final View mo189b(int i) {
        a71 a71Var = this.f14240a;
        if (a71Var.mo190c()) {
            return a71Var.mo189b(i);
        }
        Dialog dialog = this.f14241b.f14888y;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // p000.a71
    /* JADX INFO: renamed from: c */
    public final boolean mo190c() {
        return this.f14240a.mo190c() || this.f14241b.f14878C;
    }
}
