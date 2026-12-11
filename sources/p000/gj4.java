package p000;

import android.content.Context;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gj4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final C2353j5 f5950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ij4 f5951b;

    public gj4(ij4 ij4Var) {
        this.f5951b = ij4Var;
        Context context = ij4Var.f7248a.getContext();
        CharSequence charSequence = ij4Var.f7255h;
        C2353j5 c2353j5 = new C2353j5();
        c2353j5.f8170e = 4096;
        c2353j5.f8172g = 4096;
        c2353j5.f8177l = null;
        c2353j5.f8178m = null;
        c2353j5.f8179n = false;
        c2353j5.f8180o = false;
        c2353j5.f8181p = 16;
        c2353j5.f8174i = context;
        c2353j5.f8166a = charSequence;
        this.f5950a = c2353j5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ij4 ij4Var = this.f5951b;
        Window.Callback callback = ij4Var.f7258k;
        if (callback == null || !ij4Var.f7259l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f5950a);
    }
}
