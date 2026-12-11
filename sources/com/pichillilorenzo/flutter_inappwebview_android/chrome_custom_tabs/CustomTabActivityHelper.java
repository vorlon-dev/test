package com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;
import p000.ee0;
import p000.ke0;
import p000.le0;
import p000.ne0;
import p000.qe0;
import p000.sk1;
import p000.te0;
import p000.vl4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class CustomTabActivityHelper implements ServiceConnectionCallback {
    private le0 mClient;
    private qe0 mConnection;
    private ConnectionCallback mConnectionCallback;
    private ee0 mCustomTabsCallback;
    private te0 mCustomTabsSession;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface ConnectionCallback {
        void onCustomTabsConnected();

        void onCustomTabsDisconnected();
    }

    public static boolean isAvailable(Activity activity) {
        return CustomTabsHelper.getPackageNameToUse(activity) != null;
    }

    public static void openCustomTab(Activity activity, Intent intent, Uri uri, Map<String, String> map, Uri uri2, int i) {
        intent.setData(uri);
        if (map != null) {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            intent.putExtra("com.android.browser.headers", bundle);
        }
        if (uri2 != null) {
            intent.putExtra("android.intent.extra.REFERRER", uri2);
        }
        activity.startActivityForResult(intent, i);
    }

    public static void openTrustedWebActivity(Activity activity, vl4 vl4Var, Uri uri, Map<String, String> map, Uri uri2, int i) {
        openCustomTab(activity, vl4Var.f17753a, uri, map, uri2, i);
    }

    public boolean bindCustomTabsService(Activity activity) {
        if (this.mClient != null) {
            return true;
        }
        String packageNameToUse = CustomTabsHelper.getPackageNameToUse(activity);
        if (packageNameToUse == null) {
            return false;
        }
        ServiceConnection serviceConnection = new ServiceConnection(this);
        this.mConnection = serviceConnection;
        return le0.m7184a(activity, packageNameToUse, serviceConnection);
    }

    public te0 getSession() {
        le0 le0Var = this.mClient;
        te0 te0Var = null;
        if (le0Var == null) {
            this.mCustomTabsSession = null;
        } else if (this.mCustomTabsSession == null) {
            ee0 ee0Var = this.mCustomTabsCallback;
            sk1 sk1Var = le0Var.f9845a;
            ke0 ke0Var = new ke0(ee0Var);
            try {
                if (sk1Var.mo492n(ke0Var)) {
                    te0Var = new te0(sk1Var, ke0Var, le0Var.f9846b);
                }
            } catch (RemoteException unused) {
            }
            this.mCustomTabsSession = te0Var;
        }
        return this.mCustomTabsSession;
    }

    public boolean mayLaunchUrl(Uri uri, Bundle bundle, List<Bundle> list) {
        te0 session;
        if (this.mClient == null || (session = getSession()) == null) {
            return false;
        }
        try {
            return session.f16054b.mo488I(session.f16055c, uri, session.m10009a(bundle), list);
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ServiceConnectionCallback
    public void onServiceConnected(le0 le0Var) {
        this.mClient = le0Var;
        le0Var.getClass();
        try {
            le0Var.f9845a.mo490P();
        } catch (RemoteException unused) {
        }
        ConnectionCallback connectionCallback = this.mConnectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onCustomTabsConnected();
        }
    }

    @Override // com.pichillilorenzo.flutter_inappwebview_android.chrome_custom_tabs.ServiceConnectionCallback
    public void onServiceDisconnected() {
        this.mClient = null;
        this.mCustomTabsSession = null;
        ConnectionCallback connectionCallback = this.mConnectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onCustomTabsDisconnected();
        }
    }

    public void setConnectionCallback(ConnectionCallback connectionCallback) {
        this.mConnectionCallback = connectionCallback;
    }

    public void setCustomTabsCallback(ee0 ee0Var) {
        this.mCustomTabsCallback = ee0Var;
    }

    public void unbindCustomTabsService(Activity activity) {
        qe0 qe0Var = this.mConnection;
        if (qe0Var == null) {
            return;
        }
        activity.unbindService(qe0Var);
        this.mClient = null;
        this.mCustomTabsSession = null;
        this.mConnection = null;
    }

    public static void openCustomTab(Activity activity, ne0 ne0Var, Uri uri, Map<String, String> map, Uri uri2, int i) {
        openCustomTab(activity, ne0Var.f11114a, uri, map, uri2, i);
    }
}
