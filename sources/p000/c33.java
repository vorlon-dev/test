package p000;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class c33 {

    /* JADX INFO: renamed from: a */
    public final Runnable f1994a;

    /* JADX INFO: renamed from: b */
    public final C2869ud f1995b = new C2869ud();

    /* JADX INFO: renamed from: c */
    public u23 f1996c;

    /* JADX INFO: renamed from: d */
    public final OnBackInvokedCallback f1997d;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedDispatcher f1998e;

    /* JADX INFO: renamed from: f */
    public boolean f1999f;

    /* JADX INFO: renamed from: g */
    public boolean f2000g;

    public c33(Runnable runnable) {
        OnBackInvokedCallback onBackInvokedCallbackM11168a;
        this.f1994a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (i >= 34) {
                onBackInvokedCallbackM11168a = z23.f20233a.m11869a(new v23(this, 0), new v23(this, 1), new w23(this, 0), new w23(this, 1));
            } else {
                onBackInvokedCallbackM11168a = x23.f18677a.m11168a(new w23(this, 2));
            }
            this.f1997d = onBackInvokedCallbackM11168a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1809a(f72 f72Var, u23 u23Var) {
        u23Var.getClass();
        w62 lifecycle = f72Var.getLifecycle();
        if (((i72) lifecycle).f7024d == v62.f17489a) {
            return;
        }
        u23Var.addCancellable(new a33(this, lifecycle, u23Var));
        m1813e();
        u23Var.setEnabledChangedCallback$activity_release(new ed0(0, this, c33.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 3));
    }

    /* JADX INFO: renamed from: b */
    public final void m1810b() {
        Object objPrevious;
        u23 u23Var = this.f1996c;
        if (u23Var == null) {
            C2869ud c2869ud = this.f1995b;
            ListIterator<E> listIterator = c2869ud.listIterator(c2869ud.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((u23) objPrevious).isEnabled());
            u23Var = (u23) objPrevious;
        }
        this.f1996c = null;
        if (u23Var != null) {
            u23Var.handleOnBackCancelled();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1811c() {
        Object objPrevious;
        u23 u23Var = this.f1996c;
        if (u23Var == null) {
            C2869ud c2869ud = this.f1995b;
            ListIterator listIterator = c2869ud.listIterator(c2869ud.mo213a());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((u23) objPrevious).isEnabled());
            u23Var = (u23) objPrevious;
        }
        this.f1996c = null;
        if (u23Var != null) {
            u23Var.handleOnBackPressed();
        } else {
            this.f1994a.run();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1812d(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1998e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f1997d) == null) {
            return;
        }
        x23 x23Var = x23.f18677a;
        if (z && !this.f1999f) {
            x23Var.m11169b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1999f = true;
        } else {
            if (z || !this.f1999f) {
                return;
            }
            x23Var.m11170c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1999f = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1813e() {
        boolean z = this.f2000g;
        boolean z2 = false;
        C2869ud c2869ud = this.f1995b;
        if (c2869ud == null || !c2869ud.isEmpty()) {
            Iterator<E> it = c2869ud.iterator();
            while (it.hasNext()) {
                if (((u23) it.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.f2000g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m1812d(z2);
    }
}
