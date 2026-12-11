package p000;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bj4 implements ek2 {

    /* JADX INFO: renamed from: a */
    public kj2 f1574a;

    /* JADX INFO: renamed from: b */
    public rj2 f1575b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Toolbar f1576c;

    public bj4(Toolbar toolbar) {
        this.f1576c = toolbar;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: b */
    public final boolean mo1266b(e84 e84Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: d */
    public final boolean mo1500d(rj2 rj2Var) {
        Toolbar toolbar = this.f1576c;
        KeyEvent.Callback callback = toolbar.f614x;
        if (callback instanceof d10) {
            ((tj2) ((d10) callback)).f16144a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f614x);
        toolbar.removeView(toolbar.f613w);
        toolbar.f614x = null;
        ArrayList arrayList = toolbar.f590T;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f1575b = null;
        toolbar.requestLayout();
        rj2Var.f14798C = false;
        rj2Var.f14812n.m6836p(false);
        toolbar.m483v();
        return true;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: f */
    public final void mo1269f() {
        if (this.f1575b != null) {
            kj2 kj2Var = this.f1574a;
            if (kj2Var != null) {
                int size = kj2Var.f9274f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f1574a.getItem(i) == this.f1575b) {
                        return;
                    }
                }
            }
            mo1500d(this.f1575b);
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
        Toolbar toolbar = this.f1576c;
        toolbar.m468c();
        ViewParent parent = toolbar.f613w.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f613w);
            }
            toolbar.addView(toolbar.f613w);
        }
        View actionView = rj2Var.getActionView();
        toolbar.f614x = actionView;
        this.f1575b = rj2Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f614x);
            }
            cj4 cj4VarM462h = Toolbar.m462h();
            cj4VarM462h.f2303a = (toolbar.f573C & 112) | 8388611;
            cj4VarM462h.f2304b = 2;
            toolbar.f614x.setLayoutParams(cj4VarM462h);
            toolbar.addView(toolbar.f614x);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((cj4) childAt.getLayoutParams()).f2304b != 2 && childAt != toolbar.f594a) {
                toolbar.removeViewAt(childCount);
                toolbar.f590T.add(childAt);
            }
        }
        toolbar.requestLayout();
        rj2Var.f14798C = true;
        rj2Var.f14812n.m6836p(false);
        KeyEvent.Callback callback = toolbar.f614x;
        if (callback instanceof d10) {
            ((tj2) ((d10) callback)).f16144a.onActionViewExpanded();
        }
        toolbar.m483v();
        return true;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: i */
    public final void mo1502i(Context context, kj2 kj2Var) {
        rj2 rj2Var;
        kj2 kj2Var2 = this.f1574a;
        if (kj2Var2 != null && (rj2Var = this.f1575b) != null) {
            kj2Var2.mo3336d(rj2Var);
        }
        this.f1574a = kj2Var;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: c */
    public final void mo1267c(kj2 kj2Var, boolean z) {
    }
}
