package p000;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e71 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4130a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f4131b;

    /* JADX INFO: renamed from: c */
    public final Object f4132c;

    public e71(p24 p24Var, Activity activity) {
        p24Var.getClass();
        this.f4131b = p24Var;
        this.f4132c = new WeakReference(activity);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.f4130a;
        Object obj = this.f4131b;
        Object obj2 = this.f4132c;
        switch (i) {
            case 0:
                y71 y71Var = (y71) obj;
                t61 t61Var = y71Var.f19461c;
                y71Var.m11518k();
                v44.m10562i((ViewGroup) t61Var.mView.getParent(), ((f71) obj2).f4865a).m10569h();
                break;
            default:
                view.getClass();
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) obj2).get();
                p24.Companion.getClass();
                IBinder iBinderM7946a = o24.m7946a(activity);
                if (activity != null && iBinderM7946a != null) {
                    ((p24) obj).m8728c(iBinderM7946a, activity);
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f4130a) {
            case 0:
                break;
            default:
                view.getClass();
                break;
        }
    }

    public e71(f71 f71Var, y71 y71Var) {
        this.f4132c = f71Var;
        this.f4131b = y71Var;
    }

    /* JADX INFO: renamed from: a */
    private final void m3324a(View view) {
    }
}
