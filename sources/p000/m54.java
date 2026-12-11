package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m54 extends AbstractC2861u5 implements ij2 {

    /* JADX INFO: renamed from: c */
    public Context f10351c;

    /* JADX INFO: renamed from: d */
    public ActionBarContextView f10352d;

    /* JADX INFO: renamed from: e */
    public kx4 f10353e;

    /* JADX INFO: renamed from: f */
    public WeakReference f10354f;

    /* JADX INFO: renamed from: v */
    public boolean f10355v;

    /* JADX INFO: renamed from: w */
    public kj2 f10356w;

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: a */
    public final void mo3951a() {
        if (this.f10355v) {
            return;
        }
        this.f10355v = true;
        this.f10353e.mo6988e(this);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: b */
    public final View mo3952b() {
        WeakReference weakReference = this.f10354f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: c */
    public final kj2 mo3953c() {
        return this.f10356w;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: d */
    public final MenuInflater mo3954d() {
        return new fa4(this.f10352d.getContext());
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: e */
    public final CharSequence mo3955e() {
        return this.f10352d.getSubtitle();
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: f */
    public final void mo3956f(kj2 kj2Var) {
        mo3958h();
        C2643p5 c2643p5 = this.f10352d.f506d;
        if (c2643p5 != null) {
            c2643p5.m8739l();
        }
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: g */
    public final CharSequence mo3957g() {
        return this.f10352d.getTitle();
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: h */
    public final void mo3958h() {
        this.f10353e.mo6990g(this, this.f10356w);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: i */
    public final boolean mo3959i() {
        return this.f10352d.f501H;
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: j */
    public final void mo3960j(View view) {
        this.f10352d.setCustomView(view);
        this.f10354f = view != null ? new WeakReference(view) : null;
    }

    @Override // p000.ij2
    /* JADX INFO: renamed from: k */
    public final boolean mo3961k(kj2 kj2Var, MenuItem menuItem) {
        return ((InterfaceC2822t5) this.f10353e.f9527a).mo6986c(this, menuItem);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: l */
    public final void mo3962l(int i) {
        mo3963m(this.f10351c.getString(i));
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: m */
    public final void mo3963m(CharSequence charSequence) {
        this.f10352d.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: n */
    public final void mo3964n(int i) {
        mo3965o(this.f10351c.getString(i));
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: o */
    public final void mo3965o(CharSequence charSequence) {
        this.f10352d.setTitle(charSequence);
    }

    @Override // p000.AbstractC2861u5
    /* JADX INFO: renamed from: p */
    public final void mo3966p(boolean z) {
        this.f16770b = z;
        this.f10352d.setTitleOptional(z);
    }
}
