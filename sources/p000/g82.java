package p000;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class g82 implements ek2, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Context f5686a;

    /* JADX INFO: renamed from: b */
    public LayoutInflater f5687b;

    /* JADX INFO: renamed from: c */
    public kj2 f5688c;

    /* JADX INFO: renamed from: d */
    public ExpandedMenuView f5689d;

    /* JADX INFO: renamed from: e */
    public dk2 f5690e;

    /* JADX INFO: renamed from: f */
    public f82 f5691f;

    public g82(ContextWrapper contextWrapper) {
        this.f5686a = contextWrapper;
        this.f5687b = LayoutInflater.from(contextWrapper);
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: b */
    public final boolean mo1266b(e84 e84Var) {
        boolean zHasVisibleItems = e84Var.hasVisibleItems();
        Context context = e84Var.f9269a;
        if (!zHasVisibleItems) {
            return false;
        }
        lj2 lj2Var = new lj2();
        lj2Var.f9983a = e84Var;
        C2990x7 c2990x7 = new C2990x7(context);
        C2824t7 c2824t7 = (C2824t7) c2990x7.f18755c;
        g82 g82Var = new g82(c2824t7.f15912a);
        lj2Var.f9985c = g82Var;
        g82Var.f5690e = lj2Var;
        e84Var.m6830b(g82Var, context);
        g82 g82Var2 = lj2Var.f9985c;
        if (g82Var2.f5691f == null) {
            g82Var2.f5691f = new f82(g82Var2);
        }
        c2824t7.f15924m = g82Var2.f5691f;
        c2824t7.f15925n = lj2Var;
        View view = e84Var.f9283o;
        if (view != null) {
            c2824t7.f15916e = view;
        } else {
            c2824t7.f15914c = e84Var.f9282n;
            c2824t7.f15915d = e84Var.f9281m;
        }
        c2824t7.f15923l = lj2Var;
        DialogInterfaceC3036y7 dialogInterfaceC3036y7M11175c = c2990x7.m11175c();
        lj2Var.f9984b = dialogInterfaceC3036y7M11175c;
        dialogInterfaceC3036y7M11175c.setOnDismissListener(lj2Var);
        WindowManager.LayoutParams attributes = lj2Var.f9984b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        lj2Var.f9984b.show();
        dk2 dk2Var = this.f5690e;
        if (dk2Var == null) {
            return true;
        }
        dk2Var.mo3128g(e84Var);
        return true;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: c */
    public final void mo1267c(kj2 kj2Var, boolean z) {
        dk2 dk2Var = this.f5690e;
        if (dk2Var != null) {
            dk2Var.mo3127c(kj2Var, z);
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: d */
    public final boolean mo1500d(rj2 rj2Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: e */
    public final void mo1268e(dk2 dk2Var) {
        throw null;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: f */
    public final void mo1269f() {
        f82 f82Var = this.f5691f;
        if (f82Var != null) {
            f82Var.notifyDataSetChanged();
        }
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: g */
    public final boolean mo1270g() {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: h */
    public final boolean mo1501h(rj2 rj2Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: i */
    public final void mo1502i(Context context, kj2 kj2Var) {
        if (this.f5686a != null) {
            this.f5686a = context;
            if (this.f5687b == null) {
                this.f5687b = LayoutInflater.from(context);
            }
        }
        this.f5688c = kj2Var;
        f82 f82Var = this.f5691f;
        if (f82Var != null) {
            f82Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f5688c.m6837q(this.f5691f.getItem(i), this, 0);
    }
}
