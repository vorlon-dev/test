package p000;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wj2 implements h24, ek2, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f18388a;

    /* JADX INFO: renamed from: k */
    public static int m11029k(ListAdapter listAdapter, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: d */
    public final boolean mo1500d(rj2 rj2Var) {
        return false;
    }

    @Override // p000.ek2
    /* JADX INFO: renamed from: h */
    public final boolean mo1501h(rj2 rj2Var) {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo1271j(kj2 kj2Var);

    /* JADX INFO: renamed from: l */
    public abstract void mo1272l(View view);

    /* JADX INFO: renamed from: m */
    public abstract void mo1273m(boolean z);

    /* JADX INFO: renamed from: o */
    public abstract void mo1275o(int i);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (hj2) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (hj2) listAdapter).f6636a.m6837q((MenuItem) listAdapter.getItem(i), this, !(this instanceof ViewOnKeyListenerC0448aw) ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo1276p(int i);

    /* JADX INFO: renamed from: q */
    public abstract void mo1277q(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: r */
    public abstract void mo1278r(boolean z);

    /* JADX INFO: renamed from: s */
    public abstract void mo1279s(int i);

    @Override // p000.ek2
    /* JADX INFO: renamed from: i */
    public final void mo1502i(Context context, kj2 kj2Var) {
    }
}
