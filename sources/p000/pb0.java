package p000;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pb0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13298a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tb0 f13299b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f13300c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f13301d;

    public /* synthetic */ pb0(tb0 tb0Var, String str, String str2, int i) {
        this.f13298a = i;
        this.f13299b = tb0Var;
        this.f13300c = str;
        this.f13301d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f13298a;
        String str = this.f13301d;
        String str2 = this.f13300c;
        tb0 tb0Var = this.f13299b;
        switch (i) {
            case 0:
                mb0 mb0Var = tb0Var.f16007h;
                mb0Var.getClass();
                try {
                    ((u11) mb0Var.f10442d.f10654d).m10236h(str2, str);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = mb0Var.f10439a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            default:
                tb0Var.f16007h.m7446k(str2, str);
                return;
        }
    }
}
