package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f82 extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public int f4880a = -1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ g82 f4881b;

    public f82(g82 g82Var) {
        this.f4881b = g82Var;
        m3569a();
    }

    /* JADX INFO: renamed from: a */
    public final void m3569a() {
        kj2 kj2Var = this.f4881b.f5688c;
        rj2 rj2Var = kj2Var.f9291w;
        if (rj2Var != null) {
            kj2Var.m6834i();
            ArrayList arrayList = kj2Var.f9278j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((rj2) arrayList.get(i)) == rj2Var) {
                    this.f4880a = i;
                    return;
                }
            }
        }
        this.f4880a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final rj2 getItem(int i) {
        g82 g82Var = this.f4881b;
        kj2 kj2Var = g82Var.f5688c;
        kj2Var.m6834i();
        ArrayList arrayList = kj2Var.f9278j;
        g82Var.getClass();
        int i2 = this.f4880a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (rj2) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        g82 g82Var = this.f4881b;
        kj2 kj2Var = g82Var.f5688c;
        kj2Var.m6834i();
        int size = kj2Var.f9278j.size();
        g82Var.getClass();
        return this.f4880a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f4881b.f5687b.inflate(C1261R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((gk2) view).mo433a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3569a();
        super.notifyDataSetChanged();
    }
}
