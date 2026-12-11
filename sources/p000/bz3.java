package p000;

import android.util.Log;
import com.zen.music.zenmusic.MainActivity;
import com.zen.music.zenmusic.ZenWallPlugin;
import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bz3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1902a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f1903b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1904c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f1905d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f1906e;

    public /* synthetic */ bz3(ez3 ez3Var, tc0 tc0Var, nt0 nt0Var, boolean z) {
        this.f1904c = ez3Var;
        this.f1905d = tc0Var;
        this.f1906e = nt0Var;
        this.f1903b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f1902a;
        Object obj = this.f1906e;
        Object obj2 = this.f1905d;
        Object obj3 = this.f1904c;
        boolean z = this.f1903b;
        switch (i) {
            case 0:
                ez3 ez3Var = (ez3) obj3;
                tc0 tc0Var = (tc0) obj2;
                nt0 nt0Var = (nt0) obj;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ez3Var.f4700b.m332e(tc0Var, nt0Var.f11352a, z);
                break;
            default:
                ZenWallPlugin.register$lambda$0$0(z, (String) obj3, (MainActivity) obj2, (MethodChannel.Result) obj);
                break;
        }
    }

    public /* synthetic */ bz3(boolean z, String str, MainActivity mainActivity, MethodChannel.Result result) {
        this.f1903b = z;
        this.f1904c = str;
        this.f1905d = mainActivity;
        this.f1906e = result;
    }
}
