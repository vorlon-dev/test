package p000;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.ContentInfo;
import com.google.firebase.C0618a;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class x70 implements w70, y70 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18756a;

    /* JADX INFO: renamed from: b */
    public Object f18757b;

    /* JADX INFO: renamed from: c */
    public int f18758c;

    /* JADX INFO: renamed from: d */
    public int f18759d;

    /* JADX INFO: renamed from: e */
    public Comparable f18760e;

    /* JADX INFO: renamed from: f */
    public Object f18761f;

    public x70(x70 x70Var) {
        this.f18756a = 1;
        ClipData clipData = (ClipData) x70Var.f18757b;
        clipData.getClass();
        this.f18757b = clipData;
        int i = x70Var.f18758c;
        if (i < 0) {
            Locale locale = Locale.US;
            C0522cg.m1952l("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (i > 5) {
            Locale locale2 = Locale.US;
            C0522cg.m1952l("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.f18758c = i;
        int i2 = x70Var.f18759d;
        if ((i2 & 1) != i2) {
            C0522cg.m1950j("Requested flags 0x", Integer.toHexString(i2), ", but only 0x", Integer.toHexString(1), " are allowed");
            throw null;
        }
        this.f18759d = i2;
        this.f18760e = (Uri) x70Var.f18760e;
        this.f18761f = (Bundle) x70Var.f18761f;
    }

    /* JADX INFO: renamed from: e */
    public static String m11178e(C0618a c0618a) {
        c0618a.m2200a();
        x11 x11Var = c0618a.f2643c;
        String str = x11Var.f18664e;
        if (str != null) {
            return str;
        }
        c0618a.m2200a();
        String str2 = x11Var.f18661b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(ServerSentEventKt.COLON);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    @Override // p000.w70
    /* JADX INFO: renamed from: a */
    public void mo10591a(Uri uri) {
        this.f18760e = uri;
    }

    @Override // p000.y70
    /* JADX INFO: renamed from: b */
    public ContentInfo mo10592b() {
        return null;
    }

    @Override // p000.w70
    public z70 build() {
        return new z70(new x70(this));
    }

    @Override // p000.y70
    /* JADX INFO: renamed from: c */
    public ClipData mo10593c() {
        return (ClipData) this.f18757b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized String m11179d() {
        try {
            if (((String) this.f18760e) == null) {
                m11183i();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (String) this.f18760e;
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m11180f() {
        PackageInfo packageInfoM11181g;
        try {
            if (this.f18758c == 0 && (packageInfoM11181g = m11181g("com.google.android.gms")) != null) {
                this.f18758c = packageInfoM11181g.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f18758c;
    }

    /* JADX INFO: renamed from: g */
    public PackageInfo m11181g(String str) {
        try {
            return ((Context) this.f18757b).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Failed to find package " + e);
            return null;
        }
    }

    @Override // p000.y70
    public int getFlags() {
        return this.f18759d;
    }

    @Override // p000.y70
    public int getSource() {
        return this.f18758c;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x006a A[Catch: all -> 0x0027, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007a A[Catch: all -> 0x0027, TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x000a, B:10:0x001d, B:15:0x0029, B:17:0x002f, B:19:0x0041, B:21:0x0047, B:24:0x004c, B:26:0x005f, B:28:0x0065, B:31:0x006a, B:33:0x0077, B:35:0x007c, B:34:0x007a), top: B:42:0x0001 }] */
    /* JADX INFO: renamed from: h */
    public boolean m11182h() {
        int i;
        List<ResolveInfo> listQueryBroadcastReceivers;
        synchronized (this) {
            i = this.f18759d;
            if (i == 0) {
                PackageManager packageManager = ((Context) this.f18757b).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i = 0;
                } else if (pd6.m8834A()) {
                    Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent.setPackage("com.google.android.gms");
                    listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
                    if (listQueryBroadcastReceivers != null) {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (pd6.m8834A()) {
                            this.f18759d = 2;
                        } else {
                            this.f18759d = 1;
                        }
                        i = this.f18759d;
                    } else {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (pd6.m8834A()) {
                            this.f18759d = 2;
                        } else {
                            this.f18759d = 1;
                        }
                        i = this.f18759d;
                    }
                } else {
                    Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
                    intent2.setPackage("com.google.android.gms");
                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
                        Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
                        intent3.setPackage("com.google.android.gms");
                        listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
                        if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.size() <= 0) {
                            Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                            if (pd6.m8834A()) {
                                this.f18759d = 2;
                            } else {
                                this.f18759d = 1;
                            }
                            i = this.f18759d;
                        } else {
                            this.f18759d = 2;
                            i = 2;
                        }
                    } else {
                        this.f18759d = 1;
                        i = 1;
                    }
                }
            }
        }
        return i != 0;
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m11183i() {
        PackageInfo packageInfoM11181g = m11181g(((Context) this.f18757b).getPackageName());
        if (packageInfoM11181g != null) {
            this.f18760e = Integer.toString(packageInfoM11181g.versionCode);
            this.f18761f = packageInfoM11181g.versionName;
        }
    }

    @Override // p000.w70
    public void setExtras(Bundle bundle) {
        this.f18761f = bundle;
    }

    @Override // p000.w70
    public void setFlags(int i) {
        this.f18759d = i;
    }

    public String toString() {
        String strValueOf;
        String str;
        switch (this.f18756a) {
            case 1:
                Uri uri = (Uri) this.f18760e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f18757b).getDescription());
                sb.append(", source=");
                int i = this.f18758c;
                if (i == 0) {
                    strValueOf = "SOURCE_APP";
                } else if (i == 1) {
                    strValueOf = "SOURCE_CLIPBOARD";
                } else if (i == 2) {
                    strValueOf = "SOURCE_INPUT_METHOD";
                } else if (i == 3) {
                    strValueOf = "SOURCE_DRAG_AND_DROP";
                } else if (i != 4) {
                    strValueOf = i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
                } else {
                    strValueOf = "SOURCE_AUTOFILL";
                }
                sb.append(strValueOf);
                sb.append(", flags=");
                int i2 = this.f18759d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return vc4.m10665r(sb, ((Bundle) this.f18761f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public x70(Context context) {
        this.f18756a = 2;
        this.f18759d = 0;
        this.f18757b = context;
    }

    public /* synthetic */ x70() {
        this.f18756a = 0;
    }
}
