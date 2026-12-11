package p000;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.zen.music.zenmusic.ZenApp;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: ja */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2358ja implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8295a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f8296b;

    public /* synthetic */ RunnableC2358ja(Context context, int i) {
        this.f8295a = i;
        this.f8296b = context;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008d  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        da2 da2Var;
        Object systemService;
        Context context;
        int i = this.f8295a;
        Context context2 = this.f8296b;
        switch (i) {
            case 0:
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (i2 >= 33) {
                            C1567ie c1567ie = AbstractC2557na.f11056v;
                            c1567ie.getClass();
                            C0519ce c0519ce = new C0519ce(c1567ie);
                            while (true) {
                                if (c0519ce.hasNext()) {
                                    AbstractC2557na abstractC2557na = (AbstractC2557na) ((WeakReference) c0519ce.next()).get();
                                    if (abstractC2557na != null && (context = ((LayoutInflaterFactory2C3039ya) abstractC2557na).f19546z) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                da2Var = new da2(new ea2(AbstractC2453la.m7116a(systemService)));
                            } else {
                                da2Var = da2.f3545b;
                            }
                        } else {
                            da2Var = AbstractC2557na.f11052c;
                            if (da2Var == null) {
                                da2Var = da2.f3545b;
                            }
                        }
                        if (da2Var.f3546a.f4176a.isEmpty()) {
                            String strM2998n0 = dc0.m2998n0(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                AbstractC2453la.m7117b(systemService2, AbstractC2406ka.m6705a(strM2998n0));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                AbstractC2557na.f11055f = true;
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC2358ja(context2, 2));
                break;
            case 2:
                ym4.m11681N(context2, new ExecutorC2605od(1), ym4.f19842b, false);
                break;
            default:
                ZenApp.onCreate$lambda$0(context2);
                break;
        }
    }
}
