package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: qb */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2696qb implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14030a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14031b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2696qb(Object obj, int i) {
        this.f14030a = i;
        this.f14031b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.f14030a;
        Object obj = this.f14031b;
        switch (i) {
            case 0:
                C3085zb c3085zb = (C3085zb) obj;
                if (!c3085zb.getInternalPopup().mo9788a()) {
                    c3085zb.f20410f.mo9796k(c3085zb.getTextDirection(), c3085zb.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c3085zb.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                C2952wb c2952wb = (C2952wb) obj;
                C3085zb c3085zb2 = c2952wb.f18191V;
                if (c3085zb2.isAttachedToWindow() && c3085zb2.getGlobalVisibleRect(c2952wb.f18189T)) {
                    c2952wb.m10973r();
                    c2952wb.show();
                } else {
                    c2952wb.dismiss();
                }
                break;
            case 2:
                ViewOnKeyListenerC0448aw viewOnKeyListenerC0448aw = (ViewOnKeyListenerC0448aw) obj;
                ArrayList arrayList = viewOnKeyListenerC0448aw.f1148w;
                if (viewOnKeyListenerC0448aw.mo1265a() && arrayList.size() > 0 && !((C3109zv) arrayList.get(0)).f20759a.f13236N) {
                    View view = viewOnKeyListenerC0448aw.f1130D;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((C3109zv) it.next()).f20759a.show();
                        }
                    } else {
                        viewOnKeyListenerC0448aw.dismiss();
                    }
                    break;
                }
                break;
            default:
                o54 o54Var = (o54) obj;
                ck2 ck2Var = o54Var.f11625w;
                if (o54Var.mo1265a() && !ck2Var.f13236N) {
                    View view2 = o54Var.f11611B;
                    if (view2 != null && view2.isShown()) {
                        ck2Var.show();
                    } else {
                        o54Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
