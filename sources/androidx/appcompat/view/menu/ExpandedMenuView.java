package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p000.hk2;
import p000.jf4;
import p000.jj2;
import p000.kj2;
import p000.rj2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements jj2, hk2, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public static final int[] f466b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public kj2 f467a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        jf4 jf4VarM6474i = jf4.m6474i(context, attributeSet, f466b, i);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(jf4VarM6474i.m6479f(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(jf4VarM6474i.m6479f(1));
        }
        jf4VarM6474i.m6483k();
    }

    @Override // p000.hk2
    /* JADX INFO: renamed from: a */
    public final void mo438a(kj2 kj2Var) {
        this.f467a = kj2Var;
    }

    @Override // p000.jj2
    /* JADX INFO: renamed from: b */
    public final boolean mo439b(rj2 rj2Var) {
        return this.f467a.m6837q(rj2Var, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo439b((rj2) getAdapter().getItem(i));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
