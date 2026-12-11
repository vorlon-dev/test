package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: na */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2557na {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC2514ma f11050a = new ExecutorC2514ma(new wm0(1));

    /* JADX INFO: renamed from: b */
    public static final int f11051b = -100;

    /* JADX INFO: renamed from: c */
    public static da2 f11052c = null;

    /* JADX INFO: renamed from: d */
    public static da2 f11053d = null;

    /* JADX INFO: renamed from: e */
    public static Boolean f11054e = null;

    /* JADX INFO: renamed from: f */
    public static boolean f11055f = false;

    /* JADX INFO: renamed from: v */
    public static final C1567ie f11056v = new C1567ie(0);

    /* JADX INFO: renamed from: w */
    public static final Object f11057w = new Object();

    /* JADX INFO: renamed from: x */
    public static final Object f11058x = new Object();

    /* JADX INFO: renamed from: c */
    public static boolean m7687c(Context context) {
        if (f11054e == null) {
            try {
                Bundle bundle = AppLocalesMetadataHolderService.getServiceInfo(context).metaData;
                if (bundle != null) {
                    f11054e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f11054e = Boolean.FALSE;
            }
        }
        return f11054e.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static void m7688g(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya) {
        synchronized (f11057w) {
            try {
                C1567ie c1567ie = f11056v;
                c1567ie.getClass();
                C0519ce c0519ce = new C0519ce(c1567ie);
                while (c0519ce.hasNext()) {
                    AbstractC2557na abstractC2557na = (AbstractC2557na) ((WeakReference) c0519ce.next()).get();
                    if (abstractC2557na == layoutInflaterFactory2C3039ya || abstractC2557na == null) {
                        c0519ce.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo7689a();

    /* JADX INFO: renamed from: b */
    public abstract void mo7690b();

    /* JADX INFO: renamed from: d */
    public abstract void mo7691d();

    /* JADX INFO: renamed from: e */
    public abstract void mo7692e();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo7693h(int i);

    /* JADX INFO: renamed from: i */
    public abstract void mo7694i(int i);

    /* JADX INFO: renamed from: j */
    public abstract void mo7695j(View view);

    /* JADX INFO: renamed from: l */
    public abstract void mo7696l(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: m */
    public abstract void mo7697m(CharSequence charSequence);

    /* JADX INFO: renamed from: n */
    public abstract AbstractC2861u5 mo7698n(InterfaceC2822t5 interfaceC2822t5);
}
