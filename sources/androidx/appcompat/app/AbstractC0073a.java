package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p000.LayoutInflaterFactory2C3039ya;

/* JADX INFO: renamed from: androidx.appcompat.app.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0073a {

    /* JADX INFO: renamed from: a */
    public BroadcastReceiver f453a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LayoutInflaterFactory2C3039ya f454b;

    public AbstractC0073a(LayoutInflaterFactory2C3039ya layoutInflaterFactory2C3039ya) {
        this.f454b = layoutInflaterFactory2C3039ya;
    }

    /* JADX INFO: renamed from: a */
    public final void m428a() {
        BroadcastReceiver broadcastReceiver = this.f453a;
        if (broadcastReceiver != null) {
            try {
                this.f454b.f19546z.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.f453a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract IntentFilter mo429b();

    /* JADX INFO: renamed from: c */
    public abstract int mo430c();

    /* JADX INFO: renamed from: d */
    public abstract void mo431d();

    /* JADX INFO: renamed from: e */
    public final void m432e() {
        m428a();
        IntentFilter intentFilterMo429b = mo429b();
        if (intentFilterMo429b.countActions() == 0) {
            return;
        }
        if (this.f453a == null) {
            this.f453a = new BroadcastReceiver() { // from class: androidx.appcompat.app.AppCompatDelegateImpl$AutoNightModeManager$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    this.this$1.mo431d();
                }
            };
        }
        this.f454b.f19546z.registerReceiver(this.f453a, intentFilterMo429b);
    }
}
