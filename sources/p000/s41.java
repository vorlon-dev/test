package p000;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class s41 {

    /* JADX INFO: renamed from: d */
    public static final ExecutorService f15183d = Executors.newSingleThreadExecutor(new ThreadFactoryC2778a());

    /* JADX INFO: renamed from: a */
    public Context f15184a;

    /* JADX INFO: renamed from: b */
    public MethodChannel f15185b;

    /* JADX INFO: renamed from: c */
    public BinaryMessenger f15186c;

    /* JADX INFO: renamed from: s41$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public class ThreadFactoryC2778a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "OneSignalFlutterBg");
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m9738i(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9739b(BinaryMessenger binaryMessenger, String str, MethodChannel.MethodCallHandler methodCallHandler) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
        methodChannel.setMethodCallHandler(methodCallHandler);
        if (this.f15185b != null) {
            return;
        }
        this.f15186c = binaryMessenger;
        this.f15185b = methodChannel;
    }

    /* JADX INFO: renamed from: c */
    public final void m9740c(String str, HashMap map) {
        m9738i(new x41(this, str, map));
    }

    /* JADX INFO: renamed from: d */
    public final void m9741d(BinaryMessenger binaryMessenger, String str, MethodChannel.MethodCallHandler methodCallHandler) {
        if (binaryMessenger == null || binaryMessenger == this.f15186c) {
            return;
        }
        this.f15186c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
        this.f15185b = methodChannel;
        methodChannel.setMethodCallHandler(methodCallHandler);
    }

    /* JADX INFO: renamed from: e */
    public final void m9742e(MethodChannel.Result result, String str) {
        m9738i(new u41(this, result, "OneSignal", str, null));
    }

    /* JADX INFO: renamed from: f */
    public final void m9743f(MethodChannel.Result result) {
        m9738i(new v41(this, result));
    }

    /* JADX INFO: renamed from: g */
    public final void m9744g(MethodChannel.Result result, Object obj) {
        m9738i(new t41(this, result, obj));
    }

    /* JADX INFO: renamed from: h */
    public final void m9745h(MethodChannel.Result result, Runnable runnable) {
        f15183d.execute(new w41(this, runnable, result));
    }
}
