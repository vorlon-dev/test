package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: renamed from: h7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1511h7 {

    /* JADX INFO: renamed from: a */
    public ServiceConnectionC3011xp f6395a;

    /* JADX INFO: renamed from: b */
    public tp5 f6396b;

    /* JADX INFO: renamed from: c */
    public boolean f6397c;

    /* JADX INFO: renamed from: d */
    public final Object f6398d = new Object();

    /* JADX INFO: renamed from: e */
    public hk5 f6399e;

    /* JADX INFO: renamed from: f */
    public final Context f6400f;

    /* JADX INFO: renamed from: g */
    public final long f6401g;

    public C1511h7(Context context) {
        lh0.m7228k(context);
        Context applicationContext = context.getApplicationContext();
        this.f6400f = applicationContext != null ? applicationContext : context;
        this.f6397c = false;
        this.f6401g = -1L;
    }

    /* JADX INFO: renamed from: a */
    public static C1469g7 m4436a(Context context) {
        C1511h7 c1511h7 = new C1511h7(context);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c1511h7.m4439c();
            C1469g7 c1469g7M4440e = c1511h7.m4440e();
            m4437d(c1469g7M4440e, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            c1511h7.m4438b();
            return c1469g7M4440e;
        } catch (Throwable th) {
            try {
                m4437d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                c1511h7.m4438b();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m4437d(C1469g7 c1469g7, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            String str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            map.put("app_context", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            if (c1469g7 != null) {
                if (true != c1469g7.f5665b) {
                    str = SessionDescription.SUPPORTED_SDP_VERSION;
                }
                map.put("limit_ad_tracking", str);
                String str2 = c1469g7.f5666c;
                if (str2 != null) {
                    map.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j));
            new g65(map).start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4438b() {
        lh0.m7227j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f6400f == null || this.f6395a == null) {
                    return;
                }
                try {
                    if (this.f6397c) {
                        r60.m9466b().m9468c(this.f6400f, this.f6395a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f6397c = false;
                this.f6396b = null;
                this.f6395a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4439c() {
        lh0.m7227j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f6397c) {
                    m4438b();
                }
                Context context = this.f6400f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iM3058c = de1.f3609b.m3058c(context, 12451000);
                    if (iM3058c != 0 && iM3058c != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC3011xp serviceConnectionC3011xp = new ServiceConnectionC3011xp();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!r60.m9466b().m9467a(context, intent, serviceConnectionC3011xp, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f6395a = serviceConnectionC3011xp;
                        try {
                            IBinder iBinderM11356a = serviceConnectionC3011xp.m11356a();
                            int i = uo5.f17109a;
                            IInterface iInterfaceQueryLocalInterface = iBinderM11356a.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f6396b = iInterfaceQueryLocalInterface instanceof tp5 ? (tp5) iInterfaceQueryLocalInterface : new ln5(iBinderM11356a);
                            this.f6397c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new je1();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final C1469g7 m4440e() {
        C1469g7 c1469g7;
        lh0.m7227j("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f6397c) {
                    synchronized (this.f6398d) {
                        hk5 hk5Var = this.f6399e;
                        if (hk5Var == null || !hk5Var.f6687d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        m4439c();
                        if (!this.f6397c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                lh0.m7228k(this.f6395a);
                lh0.m7228k(this.f6396b);
                try {
                    ln5 ln5Var = (ln5) this.f6396b;
                    ln5Var.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z = true;
                    Parcel parcelM7283b = ln5Var.m7283b(parcelObtain, 1);
                    String string = parcelM7283b.readString();
                    parcelM7283b.recycle();
                    ln5 ln5Var2 = (ln5) this.f6396b;
                    ln5Var2.getClass();
                    Parcel parcelObtain2 = Parcel.obtain();
                    parcelObtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = yl5.f19832a;
                    parcelObtain2.writeInt(1);
                    Parcel parcelM7283b2 = ln5Var2.m7283b(parcelObtain2, 2);
                    if (parcelM7283b2.readInt() == 0) {
                        z = false;
                    }
                    parcelM7283b2.recycle();
                    c1469g7 = new C1469g7(0, string, z);
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f6398d) {
            hk5 hk5Var2 = this.f6399e;
            if (hk5Var2 != null) {
                hk5Var2.f6686c.countDown();
                try {
                    this.f6399e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.f6401g;
            if (j > 0) {
                this.f6399e = new hk5(this, j);
            }
        }
        return c1469g7;
    }

    public final void finalize() throws Throwable {
        m4438b();
        super.finalize();
    }
}
