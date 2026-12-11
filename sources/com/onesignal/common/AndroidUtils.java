package com.onesignal.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.webkit.ProxyConfig;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.Arrays;
import java.util.regex.Pattern;
import p000.ck1;
import p000.gc2;
import p000.gs0;
import p000.hs0;
import p000.i10;
import p000.nz1;
import p000.o74;
import p000.qd2;
import p000.si0;
import p000.v74;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class AndroidUtils {

    /* JADX INFO: renamed from: a */
    public static final AndroidUtils f3031a = new AndroidUtils();

    /* JADX INFO: renamed from: b */
    public static final int f3032b = Build.VERSION.SDK_INT;

    private AndroidUtils() {
    }

    /* JADX INFO: renamed from: a */
    public static String m2591a(Context context) {
        Integer numValueOf;
        context.getClass();
        try {
            numValueOf = Integer.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2592b(Context context, String str) {
        context.getClass();
        Bundle bundleM2593c = m2593c(context);
        if (bundleM2593c != null) {
            return bundleM2593c.getBoolean(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m2593c(Context context) {
        context.getClass();
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            applicationInfo.getClass();
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Manifest application info not found", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m2594d(Context context, String str, String str2) {
        context.getClass();
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(str, "string", context.getPackageName());
        return identifier != 0 ? resources.getString(identifier) : str2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m2595e(String str, boolean z, ck1 ck1Var) {
        str.getClass();
        try {
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context.getClass();
            PackageManager packageManager = context.getPackageManager();
            Context context2 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context2.getClass();
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 4096);
            packageInfo.getClass();
            String[] strArr = packageInfo.requestedPermissions;
            strArr.getClass();
            if (i10.m4763p0(Arrays.copyOf(strArr, strArr.length)).contains(str)) {
                if (!z) {
                    return true;
                }
                Context context3 = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
                context3.getClass();
                if (ym4.m11690e(context3, str) != -1) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2596f(Activity activity) {
        activity.getClass();
        boolean z = activity.getWindow().getDecorView().getApplicationWindowToken() != null;
        View decorView = activity.getWindow().getDecorView();
        decorView.getClass();
        return z && (decorView.getRootWindowInsets() != null);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m2597g() {
        return nz1.m7903b(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    /* JADX INFO: renamed from: h */
    public static boolean m2598h(String str) {
        if (str == null) {
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[0-9]");
        patternCompile.getClass();
        return !patternCompile.matcher(str).matches();
    }

    /* JADX INFO: renamed from: i */
    public static Intent m2599i(Uri uri) {
        Intent intentMakeMainSelectorActivity;
        EnumC1088a enumC1088a = null;
        if (uri.getScheme() != null) {
            EnumC1088a.a aVar = EnumC1088a.Companion;
            String scheme = uri.getScheme();
            aVar.getClass();
            for (EnumC1088a enumC1088a2 : EnumC1088a.values()) {
                if (v74.m10599M0(enumC1088a2.text, scheme, true)) {
                    enumC1088a = enumC1088a2;
                    break;
                }
            }
        }
        if (enumC1088a == null) {
            enumC1088a = EnumC1088a.HTTP;
            String string = uri.toString();
            string.getClass();
            if (!o74.m7975V0(string, "://", false)) {
                uri = Uri.parse("http://" + uri);
                uri.getClass();
            }
        }
        int i = AbstractC1089a.f3033a[enumC1088a.ordinal()];
        if (i != 1) {
            intentMakeMainSelectorActivity = (i == 2 || i != 3) ? new Intent("android.intent.action.VIEW", uri) : new Intent("android.intent.action.VIEW", uri);
        } else {
            intentMakeMainSelectorActivity = Intent.makeMainSelectorActivity("android.intent.action.MAIN", "android.intent.category.APP_BROWSER");
            intentMakeMainSelectorActivity.getClass();
            intentMakeMainSelectorActivity.setData(uri);
        }
        intentMakeMainSelectorActivity.addFlags(268435456);
        return intentMakeMainSelectorActivity;
    }

    public final boolean opaqueHasClass(Class<?> cls) {
        cls.getClass();
        return true;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onesignal.common.AndroidUtils$a[], still in use, count: 1, list:
  (r0v1 com.onesignal.common.AndroidUtils$a[]) from 0x002c: CONSTRUCTOR (r0v1 com.onesignal.common.AndroidUtils$a[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:45) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.onesignal.common.AndroidUtils$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC1088a {
        DATA("data"),
        HTTPS(ProxyConfig.MATCH_HTTPS),
        HTTP(ProxyConfig.MATCH_HTTP);

        private static final /* synthetic */ gs0 $ENTRIES;
        public static final a Companion = new a(null);
        private final String text;

        static {
            $ENTRIES = new hs0(new EnumC1088a[]{r0, r1, r2});
        }

        private EnumC1088a(String str) {
            super(str, i);
            this.text = str;
        }

        public static EnumC1088a valueOf(String str) {
            return (EnumC1088a) Enum.valueOf(EnumC1088a.class, str);
        }

        public static EnumC1088a[] values() {
            return (EnumC1088a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: com.onesignal.common.AndroidUtils$a$a */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class a {
            public /* synthetic */ a(si0 si0Var) {
                this();
            }

            private a() {
            }
        }
    }
}
