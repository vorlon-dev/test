package p000;

import android.view.View;
import android.view.ViewGroup;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class jt4 extends ok4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f8694a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f8695b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ View f8696c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ iw0 f8697d;

    public jt4(iw0 iw0Var, ViewGroup viewGroup, View view, View view2) {
        this.f8697d = iw0Var;
        this.f8694a = viewGroup;
        this.f8695b = view;
        this.f8696c = view2;
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: b */
    public final void mo4339b() {
        this.f8694a.getOverlay().remove(this.f8695b);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        this.f8696c.setTag(C1261R.id.save_overlay_view, null);
        this.f8694a.getOverlay().remove(this.f8695b);
        nk4Var.m7786w(this);
    }

    @Override // p000.ok4, p000.mk4
    /* JADX INFO: renamed from: e */
    public final void mo4342e() {
        View view = this.f8695b;
        if (view.getParent() == null) {
            this.f8694a.getOverlay().add(view);
        } else {
            this.f8697d.cancel();
        }
    }
}
