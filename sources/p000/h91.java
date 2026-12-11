package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class h91 implements ma4 {
    public static final b91 Companion = new b91();

    /* JADX INFO: renamed from: a */
    public final Context f6432a;

    /* JADX INFO: renamed from: b */
    public final String f6433b;

    /* JADX INFO: renamed from: c */
    public final ia4 f6434c;

    /* JADX INFO: renamed from: d */
    public final boolean f6435d;

    /* JADX INFO: renamed from: e */
    public final boolean f6436e;

    /* JADX INFO: renamed from: f */
    public final bb4 f6437f;

    /* JADX INFO: renamed from: v */
    public boolean f6438v;

    public h91(Context context, String str, ia4 ia4Var, boolean z, boolean z2) {
        ia4Var.getClass();
        this.f6432a = context;
        this.f6433b = str;
        this.f6434c = ia4Var;
        this.f6435d = z;
        this.f6436e = z2;
        this.f6437f = new bb4(new g91(this, 0));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        bb4 bb4Var = this.f6437f;
        if (bb4Var.isInitialized()) {
            ((f91) bb4Var.getValue()).close();
        }
    }

    @Override // p000.ma4
    public final a91 getWritableDatabase() {
        return ((f91) this.f6437f.getValue()).m3574b(true);
    }

    @Override // p000.ma4
    public final void setWriteAheadLoggingEnabled(boolean z) {
        bb4 bb4Var = this.f6437f;
        if (bb4Var.isInitialized()) {
            f91 f91Var = (f91) bb4Var.getValue();
            f91Var.getClass();
            f91Var.setWriteAheadLoggingEnabled(z);
        }
        this.f6438v = z;
    }
}
