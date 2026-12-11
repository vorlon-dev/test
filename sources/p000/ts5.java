package p000;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ts5 {

    /* JADX INFO: renamed from: a */
    public final String f16480a;

    /* JADX INFO: renamed from: b */
    public final boolean f16481b;

    /* JADX INFO: renamed from: c */
    public boolean f16482c;

    /* JADX INFO: renamed from: d */
    public boolean f16483d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bt5 f16484e;

    public ts5(bt5 bt5Var, String str, boolean z) {
        this.f16484e = bt5Var;
        lh0.m7225h(str);
        this.f16480a = str;
        this.f16481b = z;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10123a() {
        if (!this.f16482c) {
            this.f16482c = true;
            this.f16483d = this.f16484e.m1640S().getBoolean(this.f16480a, this.f16481b);
        }
        return this.f16483d;
    }

    /* JADX INFO: renamed from: b */
    public final void m10124b(boolean z) {
        SharedPreferences.Editor editorEdit = this.f16484e.m1640S().edit();
        editorEdit.putBoolean(this.f16480a, z);
        editorEdit.apply();
        this.f16483d = z;
    }
}
