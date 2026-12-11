package p000;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.media3.common.PlaybackException;
import java.util.Objects;

/* JADX INFO: renamed from: ta */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2827ta {
    /* JADX INFO: renamed from: a */
    public static OnBackInvokedDispatcher m9994a(Activity activity) {
        return activity.getOnBackInvokedDispatcher();
    }

    /* JADX INFO: renamed from: b */
    public static OnBackInvokedCallback m9995b(Object obj, LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya) {
        Objects.requireNonNull(layoutInflaterFactory2C3039ya);
        C2784sa c2784sa = new C2784sa(layoutInflaterFactory2C3039ya, 0);
        C2727r2.m9442a(obj).registerOnBackInvokedCallback(PlaybackException.CUSTOM_ERROR_CODE_BASE, c2784sa);
        return c2784sa;
    }

    /* JADX INFO: renamed from: c */
    public static void m9996c(Object obj, Object obj2) {
        C2727r2.m9442a(obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
