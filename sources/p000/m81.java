package p000;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class m81 implements mk4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f10408a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f10409b;

    public m81(View view, ArrayList arrayList) {
        this.f10408a = view;
        this.f10409b = arrayList;
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: a */
    public final void mo4343a(nk4 nk4Var) {
        nk4Var.m7786w(this);
        nk4Var.m7773a(this);
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: c */
    public final void mo4340c(nk4 nk4Var) {
        nk4Var.m7786w(this);
        this.f10408a.setVisibility(8);
        ArrayList arrayList = this.f10409b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: b */
    public final void mo4339b() {
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: d */
    public final void mo4341d() {
    }

    @Override // p000.mk4
    /* JADX INFO: renamed from: e */
    public final void mo4342e() {
    }
}
