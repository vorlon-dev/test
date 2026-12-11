package p000;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

/* JADX INFO: renamed from: cc */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0517cc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2163a;

    /* JADX INFO: renamed from: b */
    public final int f2164b;

    /* JADX INFO: renamed from: c */
    public final Object f2165c;

    /* JADX INFO: renamed from: d */
    public final Object f2166d;

    public /* synthetic */ RunnableC0517cc(int i, Object obj, int i2, Bundle bundle) {
        this.f2163a = i2;
        this.f2166d = obj;
        this.f2164b = i;
        this.f2165c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2163a;
        int i2 = this.f2164b;
        Object obj = this.f2166d;
        Object obj2 = this.f2165c;
        switch (i) {
            case 0:
                ((TextView) obj2).setTypeface((Typeface) obj, i2);
                break;
            case 1:
                ((ke0) obj).f9135b.onNavigationEvent(i2, (Bundle) obj2);
                break;
            case 2:
                ((sp3) obj).onReceiveResult(i2, (Bundle) obj2);
                break;
            default:
                ((eb4) obj2).m3353a((Intent) obj, i2);
                break;
        }
    }

    public /* synthetic */ RunnableC0517cc(Object obj, int i, int i2, Object obj2) {
        this.f2163a = i2;
        this.f2165c = obj;
        this.f2166d = obj2;
        this.f2164b = i;
    }
}
