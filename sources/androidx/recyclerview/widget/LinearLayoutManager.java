package androidx.recyclerview.widget;

import android.content.Context;
import android.util.AttributeSet;
import p000.C0522cg;
import p000.gk5;
import p000.n32;
import p000.q65;
import p000.xl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends gk5 {

    /* JADX INFO: renamed from: o */
    public final int f970o;

    /* JADX INFO: renamed from: p */
    public final q65 f971p;

    /* JADX INFO: renamed from: q */
    public final boolean f972q;

    /* JADX INFO: renamed from: r */
    public boolean f973r = false;

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f970o = 1;
        this.f972q = false;
        xl3 xl3VarM4214o = gk5.m4214o(context, attributeSet, i, i2);
        int i3 = xl3VarM4214o.f19051a;
        if (i3 != 0 && i3 != 1) {
            C0522cg.m1952l(n32.m7629e(i3, "invalid orientation:"));
            throw null;
        }
        if (i3 != this.f970o || this.f971p == null) {
            this.f971p = q65.m9081i(this, i3);
            this.f970o = i3;
        }
        boolean z = xl3VarM4214o.f19053c;
        if (z != this.f972q) {
            this.f972q = z;
        }
        mo1143T(xl3VarM4214o.f19054d);
    }

    /* JADX INFO: renamed from: T */
    public void mo1143T(boolean z) {
        if (this.f973r == z) {
            return;
        }
        this.f973r = z;
    }
}
