package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import p000.C0522cg;
import p000.a34;
import p000.gk5;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: s */
    public final int f969s;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f969s = -1;
        new SparseIntArray();
        new SparseIntArray();
        SparseIntArray sparseIntArray = new SparseIntArray();
        new SparseIntArray();
        new Rect();
        int i3 = gk5.m4214o(context, attributeSet, i, i2).f19052b;
        if (i3 == this.f969s) {
            return;
        }
        if (i3 < 1) {
            C0522cg.m1952l(n32.m7629e(i3, "Span count should be at least 1. Provided "));
            throw null;
        }
        this.f969s = i3;
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: T */
    public final void mo1143T(boolean z) {
        if (z) {
            a34.m138k("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.mo1143T(false);
        }
    }
}
