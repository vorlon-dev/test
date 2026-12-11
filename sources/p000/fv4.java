package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fv4 extends AbstractC2861u5 implements ij2 {

    /* JADX INFO: renamed from: c */
    public final Context f5420c;

    /* JADX INFO: renamed from: d */
    public final kj2 f5421d;

    /* JADX INFO: renamed from: e */
    public kx4 f5422e;

    /* JADX INFO: renamed from: f */
    public WeakReference f5423f;

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ gv4 f5424v;

    public fv4(gv4 gv4Var, Context context, kx4 kx4Var) {
        this.f5424v = gv4Var;
        this.f5420c = context;
        this.f5422e = kx4Var;
        kj2 kj2Var = new kj2(context);
        kj2Var.f9280l = 1;
        this.f5421d = kj2Var;
        kj2Var.f9273e = this;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: a */
    public final void mo3951a() {
        gv4 gv4Var = this.f5424v;
        if (gv4Var.f6189i != this) {
            return;
        }
        boolean z = gv4Var.f6196p;
        boolean z2 = gv4Var.f6197q;
        if (z || z2) {
            gv4Var.f6190j = this;
            gv4Var.f6191k = this.f5422e;
        } else {
            this.f5422e.mo6988e(this);
        }
        this.f5422e = null;
        gv4Var.m4335v(false);
        ActionBarContextView actionBarContextView = gv4Var.f6186f;
        if (actionBarContextView.f513z == null) {
            actionBarContextView.m446e();
        }
        gv4Var.f6183c.setHideOnContentScrollEnabled(gv4Var.f6202v);
        gv4Var.f6189i = null;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: b */
    public final View mo3952b() {
        WeakReference weakReference = this.f5423f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: c */
    public final kj2 mo3953c() {
        return this.f5421d;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: d */
    public final MenuInflater mo3954d() {
        return new fa4(this.f5420c);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: e */
    public final CharSequence mo3955e() {
        return this.f5424v.f6186f.getSubtitle();
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    public final void mo3956f(kj2 kj2Var) {
        if (this.f5422e == null) {
            return;
        }
        mo3958h();
        C2643p5 c2643p5 = this.f5424v.f6186f.f506d;
        if (c2643p5 != null) {
            c2643p5.m8739l();
        }
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: g */
    public final CharSequence mo3957g() {
        return this.f5424v.f6186f.getTitle();
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: h */
    public final void mo3958h() {
        if (this.f5424v.f6189i != this) {
            return;
        }
        kj2 kj2Var = this.f5421d;
        kj2Var.m6843w();
        try {
            this.f5422e.mo6990g(this, kj2Var);
        } finally {
            kj2Var.m6842v();
        }
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: i */
    public final boolean mo3959i() {
        return this.f5424v.f6186f.f501H;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: j */
    public final void mo3960j(View view) {
        this.f5424v.f6186f.setCustomView(view);
        this.f5423f = new WeakReference(view);
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public final boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        kx4 kx4Var = this.f5422e;
        if (kx4Var != null) {
            return ((InterfaceC2822t5) kx4Var.f9527a).mo6986c(this, menuItem);
        }
        return false;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: l */
    public final void mo3962l(int i) {
        mo3963m(this.f5424v.f6181a.getResources().getString(i));
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: m */
    public final void mo3963m(CharSequence charSequence) {
        this.f5424v.f6186f.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: n */
    public final void mo3964n(int i) {
        mo3965o(this.f5424v.f6181a.getResources().getString(i));
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: o */
    public final void mo3965o(CharSequence charSequence) {
        this.f5424v.f6186f.setTitle(charSequence);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: p */
    public final void mo3966p(boolean z) {
        this.f16770b = z;
        this.f5424v.f6186f.setTitleOptional(z);
    }
}
