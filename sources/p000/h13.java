package p000;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class h13 extends PopupWindow {

    /* JADX INFO: renamed from: a */
    public final g13 f6284a;

    /* JADX INFO: renamed from: b */
    public Boolean f6285b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h13(View view, int i, int i2, boolean z, g13 g13Var) {
        super(view, i, i2, z);
        g13Var.getClass();
        this.f6284a = g13Var;
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        Boolean bool = this.f6285b;
        ut1.C2887b c2887b = (ut1.C2887b) this.f6284a;
        c2887b.getClass();
        if (nz1.m7903b(bool, Boolean.TRUE)) {
            return;
        }
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "PopupWindowListener.onDismiss called by the system.", null);
        nu4 nu4Var = ut1.this.f17185s;
        if (nu4Var != null) {
            nu4Var.m7867a();
        }
    }
}
