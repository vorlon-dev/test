package p000;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: bc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C0472bc {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1436a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1437b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WeakReference f1438c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1475gc f1439d;

    public C0472bc(C1475gc c1475gc, int i, int i2, WeakReference weakReference) {
        this.f1439d = c1475gc;
        this.f1436a = i;
        this.f1437b = i2;
        this.f1438c = weakReference;
    }

    /* JADX INFO: renamed from: a */
    public final void m1398a() {
        new Handler(Looper.getMainLooper()).post(new RunnableC2554n7(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m1399b(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.f1436a) != -1) {
            typeface = AbstractC1434fc.m3594a(typeface, i, (this.f1437b & 2) != 0);
        }
        C1475gc c1475gc = this.f1439d;
        if (c1475gc.f5773m) {
            c1475gc.f5772l = typeface;
            TextView textView = (TextView) this.f1438c.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = c1475gc.f5770j;
                if (zIsAttachedToWindow) {
                    textView.post(new RunnableC0517cc(textView, i2, 0, typeface));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}
