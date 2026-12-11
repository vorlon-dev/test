package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hj2 extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final kj2 f6636a;

    /* JADX INFO: renamed from: b */
    public int f6637b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f6638c;

    /* JADX INFO: renamed from: d */
    public final boolean f6639d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f6640e;

    /* JADX INFO: renamed from: f */
    public final int f6641f;

    public hj2(kj2 kj2Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.f6639d = z;
        this.f6640e = layoutInflater;
        this.f6636a = kj2Var;
        this.f6641f = i;
        m4524a();
    }

    /* JADX INFO: renamed from: a */
    public final void m4524a() {
        kj2 kj2Var = this.f6636a;
        rj2 rj2Var = kj2Var.f9291w;
        if (rj2Var != null) {
            kj2Var.m6834i();
            ArrayList arrayList = kj2Var.f9278j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((rj2) arrayList.get(i)) == rj2Var) {
                    this.f6637b = i;
                    return;
                }
            }
        }
        this.f6637b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final rj2 getItem(int i) {
        ArrayList arrayListM6835l;
        boolean z = this.f6639d;
        kj2 kj2Var = this.f6636a;
        if (z) {
            kj2Var.m6834i();
            arrayListM6835l = kj2Var.f9278j;
        } else {
            arrayListM6835l = kj2Var.m6835l();
        }
        int i2 = this.f6637b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (rj2) arrayListM6835l.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM6835l;
        boolean z = this.f6639d;
        kj2 kj2Var = this.f6636a;
        if (z) {
            kj2Var.m6834i();
            arrayListM6835l = kj2Var.f9278j;
        } else {
            arrayListM6835l = kj2Var.m6835l();
        }
        return this.f6637b < 0 ? arrayListM6835l.size() : arrayListM6835l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f6640e.inflate(this.f6641f, viewGroup, false);
        }
        int i2 = getItem(i).f14800b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f14800b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f6636a.mo3341m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        gk2 gk2Var = (gk2) view;
        if (this.f6638c) {
            listMenuItemView.setForceShowIcon(true);
        }
        gk2Var.mo433a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m4524a();
        super.notifyDataSetChanged();
    }
}
