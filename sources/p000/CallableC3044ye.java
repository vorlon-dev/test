package p000;

import android.util.Log;
import androidx.media3.exoplayer.rtsp.RtspHeaders;
import androidx.webkit.internal.JavaScriptReplyProxyImpl;
import androidx.webkit.internal.WebViewRenderProcessImpl;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.firestore.remote.GrpcCallProvider;
import com.google.firebase.firestore.util.AsyncQueue;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* JADX INFO: renamed from: ye */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CallableC3044ye implements Callable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19627b;

    public /* synthetic */ CallableC3044ye(Object obj, int i) {
        this.f19626a = i;
        this.f19627b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f19626a;
        boolean z = false;
        z = false;
        Object obj = this.f19627b;
        switch (i) {
            case 0:
                return AsyncQueue.lambda$enqueue$2((Runnable) obj);
            case 1:
                mb0 mb0Var = ((tb0) obj).f16007h;
                mb0Var.getClass();
                gd0.m4141a();
                se3 se3Var = mb0Var.f10441c;
                kz0 kz0Var = (kz0) se3Var.f15405c;
                String str = (String) se3Var.f15404b;
                kz0Var.getClass();
                if (!new File((File) kz0Var.f9546c, str).exists()) {
                    if (mb0Var.m7442g() != null && mb0Var.f10448j.m10634c()) {
                    }
                    return Boolean.valueOf(z);
                }
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                }
                kz0 kz0Var2 = (kz0) se3Var.f15405c;
                kz0Var2.getClass();
                new File((File) kz0Var2.f9546c, str).delete();
                z = true;
                return Boolean.valueOf(z);
            case 2:
                return ((GrpcCallProvider) obj).lambda$initChannelTask$6();
            case 3:
                WorkDatabase workDatabase = (WorkDatabase) ((kl5) obj).f9339b;
                Long lM9820j = workDatabase.mo1173p().m9820j("next_alarm_manager_id");
                int iLongValue = lM9820j != null ? (int) lM9820j.longValue() : 0;
                workDatabase.mo1173p().m9821k(new re3("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case 4:
                return JavaScriptReplyProxyImpl.lambda$forInvocationHandler$0((JsReplyProxyBoundaryInterface) obj);
            case 5:
                C2527ml c2527ml = (C2527ml) ((bm0) obj).f1637c;
                ll5 ll5Var = (ll5) c2527ml.f10677w;
                j04 j04Var = (j04) c2527ml.f10674e;
                String str2 = ll5Var.f10065b;
                gd0.m4142b();
                try {
                    HashMap mapM7271b = ll5.m7271b(j04Var);
                    lx4 lx4Var = new lx4(str2, mapM7271b);
                    lx4Var.m7327E(RtspHeaders.USER_AGENT, "Crashlytics Android SDK/20.1.1");
                    lx4Var.m7327E("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    ll5.m7270a(lx4Var, j04Var);
                    String strConcat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", strConcat, null);
                    }
                    String str3 = "Settings query params were: " + mapM7271b;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return ll5Var.m7272d(lx4Var.m7347y());
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e);
                    return null;
                }
            default:
                return WebViewRenderProcessImpl.lambda$forInvocationHandler$0((WebViewRendererBoundaryInterface) obj);
        }
    }
}
