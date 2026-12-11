package io.flutter.plugins.urllauncher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000.i15;
import p000.jp4;
import p000.le0;
import p000.me0;
import p000.mr0;
import p000.n91;
import p000.ne0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UrlLauncher implements UrlLauncherApi {
    private static final String TAG = "UrlLauncher";
    private Activity activity;
    private final Context applicationContext;
    private final n91 getHandlerComponentName;
    public static final Companion Companion = new Companion(null);
    private static final Set<String> CORS_SAFELISTED_HEADERS = i15.m4789u("accept", "accept-language", "content-language", "content-type");

    public UrlLauncher(Context context, n91 n91Var) {
        context.getClass();
        n91Var.getClass();
        this.applicationContext = context;
        this.getHandlerComponentName = n91Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$0(Context context, Intent intent) {
        intent.getClass();
        ComponentName componentNameResolveActivity = intent.resolveActivity(context.getPackageManager());
        if (componentNameResolveActivity != null) {
            return componentNameResolveActivity.toShortString();
        }
        return null;
    }

    private final Activity ensureActivity() {
        Activity activity = this.activity;
        if (activity != null) {
            return activity;
        }
        throw new FlutterError("NO_ACTIVITY", "Launching a URL requires a foreground activity.", null);
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncherApi
    public boolean canLaunchUrl(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        uri.getClass();
        String str2 = (String) this.getHandlerComponentName.invoke(new Intent("android.intent.action.VIEW", uri));
        return (str2 == null || str2.equals("{com.android.fallback/com.android.fallback.Fallback}")) ? false : true;
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncherApi
    public void closeWebView() {
        this.applicationContext.sendBroadcast(new Intent(WebViewActivity.ACTION_CLOSE));
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncherApi
    public boolean launchUrl(String str, Map<String, String> map, boolean z) {
        str.getClass();
        map.getClass();
        Activity activityEnsureActivity = ensureActivity();
        Uri uri = Uri.parse(str);
        uri.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.putExtra("com.android.browser.headers", Companion.m5381x29f7ec52(map));
        if (z && Build.VERSION.SDK_INT >= 30) {
            intent.addFlags(1024);
        }
        try {
            activityEnsureActivity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncherApi
    public boolean openUrlInApp(String str, boolean z, WebViewOptions webViewOptions, BrowserOptions browserOptions) {
        str.getClass();
        webViewOptions.getClass();
        browserOptions.getClass();
        Activity activityEnsureActivity = ensureActivity();
        Companion companion = Companion;
        Bundle bundleM5381x29f7ec52 = companion.m5381x29f7ec52(webViewOptions.getHeaders());
        if (z && !companion.m5380x86136cf6(webViewOptions.getHeaders())) {
            Uri uri = Uri.parse(str);
            uri.getClass();
            if (companion.m5382x2cd68aa9(activityEnsureActivity, uri, bundleM5381x29f7ec52, browserOptions)) {
                return true;
            }
        }
        try {
            activityEnsureActivity.startActivity(WebViewActivity.Companion.createIntent(activityEnsureActivity, str, webViewOptions.getEnableJavaScript(), webViewOptions.getEnableDomStorage(), bundleM5381x29f7ec52));
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public final void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // io.flutter.plugins.urllauncher.UrlLauncherApi
    public boolean supportsCustomTabs() {
        return le0.m7185b(this.applicationContext, mr0.f10746a, false) != null;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: containsRestrictedHeader$io_flutter_plugins_urllauncher_url_launcher_android_release */
        public final boolean m5380x86136cf6(Map<String, String> map) {
            map.getClass();
            Set<String> setKeySet = map.keySet();
            if (setKeySet != null && setKeySet.isEmpty()) {
                return false;
            }
            for (String str : setKeySet) {
                Set set = UrlLauncher.CORS_SAFELISTED_HEADERS;
                Locale locale = Locale.US;
                locale.getClass();
                String lowerCase = str.toLowerCase(locale);
                lowerCase.getClass();
                if (!set.contains(lowerCase)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: extractBundle$io_flutter_plugins_urllauncher_url_launcher_android_release */
        public final Bundle m5381x29f7ec52(Map<String, String> map) {
            map.getClass();
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            return bundle;
        }

        /* JADX INFO: renamed from: openCustomTab$io_flutter_plugins_urllauncher_url_launcher_android_release */
        public final boolean m5382x2cd68aa9(Context context, Uri uri, Bundle bundle, BrowserOptions browserOptions) {
            context.getClass();
            uri.getClass();
            bundle.getClass();
            browserOptions.getClass();
            me0 me0Var = new me0();
            me0Var.f10525a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", browserOptions.getShowTitle() ? 1 : 0);
            ne0 ne0VarM7472a = me0Var.m7472a();
            Intent intent = ne0VarM7472a.f11114a;
            intent.putExtra("com.android.browser.headers", bundle);
            try {
                intent.setData(uri);
                context.startActivity(intent, ne0VarM7472a.f11115b);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UrlLauncher(Context context) {
        this(context, new jp4(context, 0));
        context.getClass();
    }
}
