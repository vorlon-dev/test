package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: pa */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2648pa extends q65 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f13268e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f13269f;

    public /* synthetic */ C2648pa(Object obj, int i) {
        this.f13268e = i;
        this.f13269f = obj;
    }

    @Override // p000.q65, p000.ys4
    /* JADX INFO: renamed from: b */
    public void mo3259b() {
        int i = this.f13268e;
        Object obj = this.f13269f;
        switch (i) {
            case 0:
                ((RunnableC2598oa) obj).f11679b.f19507K.setVisibility(0);
                break;
            case 1:
                LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = (LayoutInflaterFactory2C3039ya) obj;
                layoutInflaterFactory2C3039ya.f19507K.setVisibility(0);
                if (layoutInflaterFactory2C3039ya.f19507K.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C3039ya.f19507K.getParent();
                    WeakHashMap weakHashMap = cs4.f3237a;
                    view.requestApplyInsets();
                }
                break;
        }
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: c */
    public final void mo3260c() {
        int i = this.f13268e;
        Object obj = this.f13269f;
        switch (i) {
            case 0:
                LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya = ((RunnableC2598oa) obj).f11679b;
                layoutInflaterFactory2C3039ya.f19507K.setAlpha(1.0f);
                layoutInflaterFactory2C3039ya.f19510N.m11088d(null);
                layoutInflaterFactory2C3039ya.f19510N = null;
                break;
            case 1:
                LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya2 = (LayoutInflaterFactory2C3039ya) obj;
                layoutInflaterFactory2C3039ya2.f19507K.setAlpha(1.0f);
                layoutInflaterFactory2C3039ya2.f19510N.m11088d(null);
                layoutInflaterFactory2C3039ya2.f19510N = null;
                break;
            default:
                LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya3 = (LayoutInflaterFactory2C3039ya) ((kx4) obj).f9528b;
                layoutInflaterFactory2C3039ya3.f19507K.setVisibility(8);
                PopupWindow popupWindow = layoutInflaterFactory2C3039ya3.f19508L;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (layoutInflaterFactory2C3039ya3.f19507K.getParent() instanceof View) {
                    View view = (View) layoutInflaterFactory2C3039ya3.f19507K.getParent();
                    WeakHashMap weakHashMap = cs4.f3237a;
                    view.requestApplyInsets();
                }
                layoutInflaterFactory2C3039ya3.f19507K.m446e();
                layoutInflaterFactory2C3039ya3.f19510N.m11088d(null);
                layoutInflaterFactory2C3039ya3.f19510N = null;
                ViewGroup viewGroup = layoutInflaterFactory2C3039ya3.f19512P;
                WeakHashMap weakHashMap2 = cs4.f3237a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
