package p000;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ba4 extends ActionMode {

    /* JADX INFO: renamed from: a */
    public final Context f1410a;

    /* JADX INFO: renamed from: b */
    public final AbstractC2861u5 f1411b;

    public ba4(Context context, AbstractC2861u5 abstractC2861u5) {
        this.f1410a = context;
        this.f1411b = abstractC2861u5;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f1411b.mo3951a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f1411b.mo3952b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new ik2(this.f1410a, this.f1411b.mo3953c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f1411b.mo3954d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f1411b.mo3955e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f1411b.f16769a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f1411b.mo3957g();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f1411b.f16770b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f1411b.mo3958h();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f1411b.mo3959i();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f1411b.mo3960j(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f1411b.mo3963m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f1411b.f16769a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f1411b.mo3965o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z) {
        this.f1411b.mo3966p(z);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f1411b.mo3962l(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f1411b.mo3964n(i);
    }
}
