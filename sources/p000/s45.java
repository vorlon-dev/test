package p000;

import android.app.AlertDialog;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s45 extends p35 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlertDialog f15192a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ t45 f15193b;

    public s45(t45 t45Var, AlertDialog alertDialog) {
        this.f15192a = alertDialog;
        this.f15193b = t45Var;
    }

    @Override // p000.p35
    /* JADX INFO: renamed from: a */
    public final void mo1323a() {
        r25 r25Var = (r25) this.f15193b.f15865c;
        r25Var.f14536b.set(null);
        r25Var.m9448b();
        AlertDialog alertDialog = this.f15192a;
        if (alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }
}
