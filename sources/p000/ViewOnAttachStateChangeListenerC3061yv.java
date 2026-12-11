package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: yv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC3061yv implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20030a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20031b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC3061yv(Object obj, int i) {
        this.f20030a = i;
        this.f20031b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f20030a) {
            case 1:
                View view2 = (View) this.f20031b;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = cs4.f3237a;
                view2.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.f20030a;
        Object obj = this.f20031b;
        switch (i) {
            case 0:
                ViewOnKeyListenerC0448aw viewOnKeyListenerC0448aw = (ViewOnKeyListenerC0448aw) obj;
                ViewTreeObserver viewTreeObserver = viewOnKeyListenerC0448aw.f1139M;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        viewOnKeyListenerC0448aw.f1139M = view.getViewTreeObserver();
                    }
                    viewOnKeyListenerC0448aw.f1139M.removeGlobalOnLayoutListener(viewOnKeyListenerC0448aw.f1149x);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                break;
            default:
                o54 o54Var = (o54) obj;
                ViewTreeObserver viewTreeObserver2 = o54Var.f11613D;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        o54Var.f11613D = view.getViewTreeObserver();
                    }
                    o54Var.f11613D.removeGlobalOnLayoutListener(o54Var.f11626x);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m11757a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m11758b(View view) {
    }

    /* JADX INFO: renamed from: c */
    private final void m11759c(View view) {
    }
}
