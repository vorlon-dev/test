package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.BitSet;
import p000.C0522cg;
import p000.gk5;
import p000.jc4;
import p000.q65;
import p000.xl3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends gk5 {

    /* JADX INFO: renamed from: o */
    public final int f974o;

    /* JADX INFO: renamed from: p */
    public final jc4[] f975p;

    /* JADX INFO: renamed from: q */
    public final q65 f976q;

    /* JADX INFO: renamed from: r */
    public final q65 f977r;

    /* JADX INFO: renamed from: s */
    public final int f978s;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.f974o = -1;
        new Rect();
        xl3 xl3VarM4214o = gk5.m4214o(context, attributeSet, i, i2);
        int i3 = xl3VarM4214o.f19051a;
        if (i3 != 0 && i3 != 1) {
            C0522cg.m1952l("invalid orientation.");
            throw null;
        }
        if (i3 != this.f978s) {
            this.f978s = i3;
            q65 q65Var = this.f976q;
            this.f976q = this.f977r;
            this.f977r = q65Var;
        }
        int i4 = xl3VarM4214o.f19052b;
        if (i4 != this.f974o) {
            this.f974o = i4;
            new BitSet(this.f974o);
            this.f975p = new jc4[this.f974o];
            for (int i5 = 0; i5 < this.f974o; i5++) {
                jc4[] jc4VarArr = this.f975p;
                jc4 jc4Var = new jc4(28);
                new ArrayList();
                jc4VarArr[i5] = jc4Var;
            }
        }
        this.f976q = q65.m9081i(this, this.f978s);
        this.f977r = q65.m9081i(this, 1 - this.f978s);
    }
}
