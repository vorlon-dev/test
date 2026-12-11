package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.media3.common.C0104C;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFlutterPlugin;
import com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl;
import com.pichillilorenzo.flutter_inappwebview_android.types.CustomTabsSecondaryToolbar;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.urllauncher.WebViewActivity;
import io.ktor.http.LinkHeader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.ke0;
import p000.sk1;
import p000.te0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ChromeCustomTabsChannelDelegate extends ChannelDelegateImpl {
    private ChromeCustomTabsActivity chromeCustomTabsActivity;

    public ChromeCustomTabsChannelDelegate(ChromeCustomTabsActivity chromeCustomTabsActivity, MethodChannel methodChannel) {
        super(methodChannel);
        this.chromeCustomTabsActivity = chromeCustomTabsActivity;
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, com.pichillilorenzo.flutter_inappwebview_android.types.Disposable
    public void dispose() {
        super.dispose();
        this.chromeCustomTabsActivity = null;
    }

    public void onClosed() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onClosed", new HashMap());
    }

    public void onCompletedInitialLoad() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onCompletedInitialLoad", new HashMap());
    }

    public void onGreatestScrollPercentageIncreased(int i) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("scrollPercentage", Integer.valueOf(i));
        channel.invokeMethod("onGreatestScrollPercentageIncreased", map);
    }

    public void onItemActionPerform(int i, String str, String str2) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put(TtmlNode.ATTR_ID, Integer.valueOf(i));
        map.put(WebViewActivity.URL_EXTRA, str);
        map.put(LinkHeader.Parameters.Title, str2);
        channel.invokeMethod("onItemActionPerform", map);
    }

    public void onMessageChannelReady() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onMessageChannelReady", new HashMap());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.pichillilorenzo.flutter_inappwebview_android.types.ChannelDelegateImpl, io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        te0 te0Var;
        InAppWebViewFlutterPlugin inAppWebViewFlutterPlugin;
        Activity activity;
        int iMo497y;
        String str = methodCall.method;
        str.getClass();
        boolean zMo493q = false;
        byte b = -1;
        switch (str.hashCode()) {
            case -1526944655:
                if (str.equals("isEngagementSignalsApiAvailable")) {
                    b = 0;
                }
                break;
            case -675108676:
                if (str.equals("launchUrl")) {
                    b = 1;
                }
                break;
            case -334843312:
                if (str.equals("updateSecondaryToolbar")) {
                    b = 2;
                }
                break;
            case 50870385:
                if (str.equals("updateActionButton")) {
                    b = 3;
                }
                break;
            case 94756344:
                if (str.equals("close")) {
                    b = 4;
                }
                break;
            case 1256059502:
                if (str.equals("validateRelationship")) {
                    b = 5;
                }
                break;
            case 1392239787:
                if (str.equals("requestPostMessageChannel")) {
                    b = 6;
                }
                break;
            case 1490029383:
                if (str.equals("postMessage")) {
                    b = 7;
                }
                break;
            case 2000053463:
                if (str.equals("mayLaunchUrl")) {
                    b = 8;
                }
                break;
        }
        Bundle bundle = null;
        switch (b) {
            case 0:
                ChromeCustomTabsActivity chromeCustomTabsActivity = this.chromeCustomTabsActivity;
                if (chromeCustomTabsActivity == null || (te0Var = chromeCustomTabsActivity.customTabsSession) == null) {
                    result.success(Boolean.FALSE);
                    return;
                }
                try {
                    try {
                        result.success(Boolean.valueOf(te0Var.f16054b.mo489L(te0Var.f16055c, te0Var.m10009a(new Bundle()))));
                        return;
                    } catch (SecurityException e) {
                        throw new UnsupportedOperationException("This method isn't supported by the Custom Tabs implementation.", e);
                    }
                } catch (Throwable unused) {
                    result.success(Boolean.FALSE);
                    return;
                }
            case 1:
                if (this.chromeCustomTabsActivity == null) {
                    result.success(Boolean.FALSE);
                    return;
                }
                String str2 = (String) methodCall.argument(WebViewActivity.URL_EXTRA);
                if (str2 == null) {
                    result.success(Boolean.FALSE);
                    return;
                } else {
                    this.chromeCustomTabsActivity.launchUrl(str2, (Map) methodCall.argument("headers"), (String) methodCall.argument("referrer"), (List) methodCall.argument("otherLikelyURLs"));
                    result.success(Boolean.TRUE);
                    return;
                }
            case 2:
                if (this.chromeCustomTabsActivity == null) {
                    result.success(Boolean.FALSE);
                    return;
                } else {
                    this.chromeCustomTabsActivity.updateSecondaryToolbar(CustomTabsSecondaryToolbar.fromMap((Map) methodCall.argument("secondaryToolbar")));
                    result.success(Boolean.TRUE);
                    return;
                }
            case 3:
                if (this.chromeCustomTabsActivity == null) {
                    result.success(Boolean.FALSE);
                    return;
                } else {
                    this.chromeCustomTabsActivity.updateActionButton((byte[]) methodCall.argument("icon"), (String) methodCall.argument("description"));
                    result.success(Boolean.TRUE);
                    return;
                }
            case 4:
                ChromeCustomTabsActivity chromeCustomTabsActivity2 = this.chromeCustomTabsActivity;
                if (chromeCustomTabsActivity2 == null) {
                    result.success(Boolean.FALSE);
                    return;
                }
                chromeCustomTabsActivity2.onStop();
                this.chromeCustomTabsActivity.onDestroy();
                this.chromeCustomTabsActivity.close();
                ChromeSafariBrowserManager chromeSafariBrowserManager = this.chromeCustomTabsActivity.manager;
                if (chromeSafariBrowserManager != null && (inAppWebViewFlutterPlugin = chromeSafariBrowserManager.plugin) != null && (activity = inAppWebViewFlutterPlugin.activity) != null) {
                    Intent intent = new Intent(activity, activity.getClass());
                    intent.addFlags(C0104C.BUFFER_FLAG_NOT_DEPENDED_ON);
                    intent.addFlags(C0104C.BUFFER_FLAG_LAST_SAMPLE);
                    activity.startActivity(intent);
                }
                this.chromeCustomTabsActivity.dispose();
                result.success(Boolean.TRUE);
                return;
            case 5:
                ChromeCustomTabsActivity chromeCustomTabsActivity3 = this.chromeCustomTabsActivity;
                if (chromeCustomTabsActivity3 == null || chromeCustomTabsActivity3.customTabsSession == null) {
                    result.success(Boolean.FALSE);
                    return;
                }
                Integer num = (Integer) methodCall.argument("relation");
                String str3 = (String) methodCall.argument(TtmlNode.ATTR_TTS_ORIGIN);
                te0 te0Var2 = this.chromeCustomTabsActivity.customTabsSession;
                int iIntValue = num.intValue();
                Uri uri = Uri.parse(str3);
                te0Var2.getClass();
                if (iIntValue >= 1 && iIntValue <= 2) {
                    try {
                        zMo493q = te0Var2.f16054b.mo493q(te0Var2.f16055c, iIntValue, uri, te0Var2.m10009a(null));
                        break;
                    } catch (RemoteException unused2) {
                    }
                }
                result.success(Boolean.valueOf(zMo493q));
                return;
            case 6:
                ChromeCustomTabsActivity chromeCustomTabsActivity4 = this.chromeCustomTabsActivity;
                if (chromeCustomTabsActivity4 == null || chromeCustomTabsActivity4.customTabsSession == null) {
                    result.success(Boolean.FALSE);
                    return;
                }
                String str4 = (String) methodCall.argument("sourceOrigin");
                String str5 = (String) methodCall.argument("targetOrigin");
                te0 te0Var3 = this.chromeCustomTabsActivity.customTabsSession;
                Uri uri2 = Uri.parse(str4);
                Uri uri3 = str5 != null ? Uri.parse(str5) : null;
                Bundle bundle2 = new Bundle();
                ke0 ke0Var = te0Var3.f16055c;
                sk1 sk1Var = te0Var3.f16054b;
                try {
                    Bundle bundle3 = new Bundle();
                    if (uri3 != null) {
                        bundle3.putParcelable("target_origin", uri3);
                    }
                    if (!bundle3.isEmpty()) {
                        bundle = bundle3;
                    }
                    if (bundle != null) {
                        bundle2.putAll(bundle);
                        zMo493q = sk1Var.mo496w(ke0Var, uri2, bundle2);
                    } else {
                        zMo493q = sk1Var.mo487H(ke0Var, uri2);
                    }
                } catch (RemoteException unused3) {
                }
                result.success(Boolean.valueOf(zMo493q));
                return;
            case 7:
                ChromeCustomTabsActivity chromeCustomTabsActivity5 = this.chromeCustomTabsActivity;
                if (chromeCustomTabsActivity5 == null || chromeCustomTabsActivity5.customTabsSession == null) {
                    result.success(-3);
                    return;
                }
                String str6 = (String) methodCall.argument("message");
                te0 te0Var4 = this.chromeCustomTabsActivity.customTabsSession;
                Bundle bundleM10009a = te0Var4.m10009a(new Bundle());
                synchronized (te0Var4.f16053a) {
                    try {
                        try {
                            iMo497y = te0Var4.f16054b.mo497y(te0Var4.f16055c, str6, bundleM10009a);
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (RemoteException unused4) {
                        iMo497y = -2;
                    }
                }
                result.success(Integer.valueOf(iMo497y));
                return;
            case 8:
                if (this.chromeCustomTabsActivity != null) {
                    result.success(Boolean.valueOf(this.chromeCustomTabsActivity.mayLaunchUrl((String) methodCall.argument(WebViewActivity.URL_EXTRA), (List) methodCall.argument("otherLikelyURLs"))));
                    return;
                } else {
                    result.success(Boolean.FALSE);
                    return;
                }
            default:
                result.notImplemented();
                return;
        }
    }

    public void onNavigationEvent(int i) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("navigationEvent", Integer.valueOf(i));
        channel.invokeMethod("onNavigationEvent", map);
    }

    public void onOpened() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onOpened", new HashMap());
    }

    public void onPostMessage(String str) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("message", str);
        channel.invokeMethod("onPostMessage", map);
    }

    public void onRelationshipValidationResult(int i, Uri uri, boolean z) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("relation", Integer.valueOf(i));
        map.put("requestedOrigin", uri.toString());
        map.put("result", Boolean.valueOf(z));
        channel.invokeMethod("onRelationshipValidationResult", map);
    }

    public void onSecondaryItemActionPerform(String str, String str2) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("name", str);
        map.put(WebViewActivity.URL_EXTRA, str2);
        channel.invokeMethod("onSecondaryItemActionPerform", map);
    }

    public void onServiceConnected() {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        channel.invokeMethod("onServiceConnected", new HashMap());
    }

    public void onSessionEnded(boolean z) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("didUserInteract", Boolean.valueOf(z));
        channel.invokeMethod("onSessionEnded", map);
    }

    public void onVerticalScrollEvent(boolean z) {
        MethodChannel channel = getChannel();
        if (channel == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("isDirectionUp", Boolean.valueOf(z));
        channel.invokeMethod("onVerticalScrollEvent", map);
    }
}
