package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bk2 extends vo0 {

    /* JADX INFO: renamed from: B */
    public final int f1595B;

    /* JADX INFO: renamed from: C */
    public final int f1596C;

    /* JADX INFO: renamed from: D */
    public qj2 f1597D;

    /* JADX INFO: renamed from: E */
    public rj2 f1598E;

    public bk2(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f1595B = 21;
            this.f1596C = 22;
        } else {
            this.f1595B = 22;
            this.f1596C = 21;
        }
    }

    @Override // p000.vo0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        hj2 hj2Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f1597D != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                hj2Var = (hj2) headerViewListAdapter.getWrappedAdapter();
            } else {
                hj2Var = (hj2) adapter;
                headersCount = 0;
            }
            rj2 rj2VarM4525b = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= hj2Var.getCount()) ? null : hj2Var.getItem(i);
            rj2 rj2Var = this.f1598E;
            if (rj2Var != rj2VarM4525b) {
                kj2 kj2Var = hj2Var.f6636a;
                if (rj2Var != null) {
                    this.f1597D.mo1988e(kj2Var, rj2Var);
                }
                this.f1598E = rj2VarM4525b;
                if (rj2VarM4525b != null) {
                    this.f1597D.mo1989h(kj2Var, rj2VarM4525b);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f1595B) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f1596C) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (hj2) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (hj2) adapter).f6636a.m6831c(false);
        return true;
    }

    public void setHoverListener(qj2 qj2Var) {
        this.f1597D = qj2Var;
    }

    @Override // p000.vo0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
