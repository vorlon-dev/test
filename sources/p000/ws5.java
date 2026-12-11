package p000;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ws5 {

    /* JADX INFO: renamed from: a */
    public final String f18537a;

    /* JADX INFO: renamed from: b */
    public final long f18538b;

    /* JADX INFO: renamed from: c */
    public boolean f18539c;

    /* JADX INFO: renamed from: d */
    public long f18540d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ bt5 f18541e;

    public ws5(bt5 bt5Var, String str, long j) {
        Objects.requireNonNull(bt5Var);
        this.f18541e = bt5Var;
        lh0.m7225h(str);
        this.f18537a = str;
        this.f18538b = j;
    }

    /* JADX INFO: renamed from: a */
    public final long m11090a() {
        if (!this.f18539c) {
            this.f18539c = true;
            this.f18540d = this.f18541e.m1640S().getLong(this.f18537a, this.f18538b);
        }
        return this.f18540d;
    }

    /* JADX INFO: renamed from: b */
    public final void m11091b(long j) {
        SharedPreferences.Editor editorEdit = this.f18541e.m1640S().edit();
        editorEdit.putLong(this.f18537a, j);
        editorEdit.apply();
        this.f18540d = j;
    }
}
