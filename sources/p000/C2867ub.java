package p000;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: ub */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2867ub implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16865a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16866b;

    public /* synthetic */ C2867ub(Object obj, int i) {
        this.f16865a = i;
        this.f16866b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.f16865a;
        Object obj = this.f16866b;
        switch (i2) {
            case 0:
                C2952wb c2952wb = (C2952wb) obj;
                C3085zb c3085zb = c2952wb.f18191V;
                c3085zb.setSelection(i);
                if (c3085zb.getOnItemClickListener() != null) {
                    c3085zb.performItemClick(view, i, c2952wb.f18188S.getItemId(i));
                }
                c2952wb.dismiss();
                break;
            default:
                sh2 sh2Var = (sh2) obj;
                p82 p82Var = sh2Var.f15454e;
                if (i < 0) {
                    item = !p82Var.f13237O.isShowing() ? null : p82Var.f13240c.getSelectedItem();
                } else {
                    item = sh2Var.getAdapter().getItem(i);
                }
                sh2.m9845a(sh2Var, item);
                AdapterView.OnItemClickListener onItemClickListener = sh2Var.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = !p82Var.f13237O.isShowing() ? null : p82Var.f13240c.getSelectedView();
                        i = !p82Var.f13237O.isShowing() ? -1 : p82Var.f13240c.getSelectedItemPosition();
                        j = !p82Var.f13237O.isShowing() ? Long.MIN_VALUE : p82Var.f13240c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(p82Var.f13240c, view, i, j);
                }
                p82Var.dismiss();
                break;
        }
    }
}
