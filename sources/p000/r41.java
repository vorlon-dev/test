package p000;

import android.content.Context;
import android.os.Handler;
import io.flutter.embedding.engine.loader.FlutterLoader;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r41 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14563a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FlutterLoader f14564b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f14565c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String[] f14566d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Handler f14567e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Runnable f14568f;

    public /* synthetic */ r41(FlutterLoader flutterLoader, Context context, String[] strArr, Handler handler, Runnable runnable, int i) {
        this.f14563a = i;
        this.f14564b = flutterLoader;
        this.f14565c = context;
        this.f14566d = strArr;
        this.f14567e = handler;
        this.f14568f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i = this.f14563a;
        Runnable runnable = this.f14568f;
        Handler handler = this.f14567e;
        String[] strArr = this.f14566d;
        Context context = this.f14565c;
        FlutterLoader flutterLoader = this.f14564b;
        switch (i) {
            case 0:
                flutterLoader.lambda$ensureInitializationCompleteAsync$1(context, strArr, handler, runnable);
                break;
            default:
                flutterLoader.lambda$ensureInitializationCompleteAsync$0(context, strArr, handler, runnable);
                break;
        }
    }
}
