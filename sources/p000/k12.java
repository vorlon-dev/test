package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class k12 extends q12 {

    /* JADX INFO: renamed from: d */
    public final Context f8843d;

    /* JADX INFO: renamed from: e */
    public final PowerManager.WakeLock f8844e;

    /* JADX INFO: renamed from: f */
    public final PowerManager.WakeLock f8845f;

    /* JADX INFO: renamed from: g */
    public boolean f8846g;

    /* JADX INFO: renamed from: h */
    public boolean f8847h;

    public k12(Context context, ComponentName componentName) {
        super(componentName);
        this.f8843d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f8844e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f8845f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // p000.q12
    /* JADX INFO: renamed from: a */
    public final void mo6648a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f13804a);
        if (this.f8843d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f8846g) {
                        this.f8846g = true;
                        if (!this.f8847h) {
                            this.f8844e.acquire(60000L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p000.q12
    /* JADX INFO: renamed from: c */
    public final void mo6649c() {
        synchronized (this) {
            try {
                if (this.f8847h) {
                    if (this.f8846g) {
                        this.f8844e.acquire(60000L);
                    }
                    this.f8847h = false;
                    this.f8845f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.q12
    /* JADX INFO: renamed from: d */
    public final void mo6650d() {
        synchronized (this) {
            try {
                if (!this.f8847h) {
                    this.f8847h = true;
                    this.f8845f.acquire(600000L);
                    this.f8844e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.q12
    /* JADX INFO: renamed from: e */
    public final void mo6651e() {
        synchronized (this) {
            this.f8846g = false;
        }
    }
}
