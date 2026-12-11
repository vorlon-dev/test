package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import java.util.List;
import java.util.NoSuchElementException;
import p000.C2872ug;
import p000.dk1;
import p000.ek1;
import p000.lf3;
import p000.pk1;
import p000.rk1;
import p000.ue0;
import p000.w24;
import p000.zr0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CustomTabsService extends Service {
    public static final String ACTION_CUSTOM_TABS_CONNECTION = "android.support.customtabs.action.CustomTabsService";
    public static final String CATEGORY_AUTH_TAB = "androidx.browser.auth.category.AuthTab";
    public static final String CATEGORY_COLOR_SCHEME_CUSTOMIZATION = "androidx.browser.customtabs.category.ColorSchemeCustomization";
    public static final String CATEGORY_EPHEMERAL_BROWSING = "androidx.browser.customtabs.category.EphemeralBrowsing";
    public static final String CATEGORY_NAVBAR_COLOR_CUSTOMIZATION = "androidx.browser.customtabs.category.NavBarColorCustomization";
    public static final String CATEGORY_SET_NETWORK = "androidx.browser.customtabs.category.SetNetwork";
    public static final String CATEGORY_TRUSTED_WEB_ACTIVITY_IMMERSIVE_MODE = "androidx.browser.trusted.category.ImmersiveMode";
    public static final String CATEGORY_WEB_SHARE_TARGET_V2 = "androidx.browser.trusted.category.WebShareTargetV2";
    public static final int FILE_PURPOSE_TRUSTED_WEB_ACTIVITY_SPLASH_IMAGE = 1;
    public static final String KEY_SUCCESS = "androidx.browser.customtabs.SUCCESS";
    public static final String KEY_URL = "android.support.customtabs.otherurls.URL";
    public static final int RELATION_HANDLE_ALL_URLS = 2;
    public static final int RELATION_USE_AS_ORIGIN = 1;
    public static final int RESULT_FAILURE_DISALLOWED = -1;
    public static final int RESULT_FAILURE_MESSAGING_ERROR = -3;
    public static final int RESULT_FAILURE_REMOTE_ERROR = -2;
    public static final int RESULT_SUCCESS = 0;
    private static final String TAG = "CustomTabsService";
    public static final String TRUSTED_WEB_ACTIVITY_CATEGORY = "androidx.browser.trusted.category.TrustedWebActivities";
    final w24 mDeathRecipientMap = new w24(0);
    private rk1 mBinder = new BinderC0074a(this);

    public boolean cleanUpSession(ue0 ue0Var) {
        try {
            synchronized (this.mDeathRecipientMap) {
                try {
                    pk1 pk1Var = ue0Var.f16931a;
                    IBinder iBinderAsBinder = pk1Var == null ? null : pk1Var.asBinder();
                    if (iBinderAsBinder == null) {
                        return false;
                    }
                    iBinderAsBinder.unlinkToDeath((IBinder.DeathRecipient) this.mDeathRecipientMap.get(iBinderAsBinder), 0);
                    this.mDeathRecipientMap.remove(iBinderAsBinder);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public abstract Bundle extraCommand(String str, Bundle bundle);

    public boolean isEngagementSignalsApiAvailable(ue0 ue0Var, Bundle bundle) {
        return false;
    }

    public abstract boolean mayLaunchUrl(ue0 ue0Var, Uri uri, Bundle bundle, List<Bundle> list);

    public abstract boolean newSession(ue0 ue0Var);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    public abstract int postMessage(ue0 ue0Var, String str, Bundle bundle);

    public abstract boolean receiveFile(ue0 ue0Var, Uri uri, int i, Bundle bundle);

    public boolean registerAuthTabSession(C2872ug c2872ug) {
        return false;
    }

    public abstract boolean requestPostMessageChannel(ue0 ue0Var, Uri uri);

    public boolean requestPostMessageChannel(ue0 ue0Var, Uri uri, Uri uri2, Bundle bundle) {
        return requestPostMessageChannel(ue0Var, uri);
    }

    public boolean setEngagementSignalsCallback(ue0 ue0Var, zr0 zr0Var, Bundle bundle) {
        return false;
    }

    public abstract boolean updateVisuals(ue0 ue0Var, Bundle bundle);

    public abstract boolean validateRelationship(ue0 ue0Var, int i, Uri uri, Bundle bundle);

    public abstract boolean warmup(long j);

    public void prefetch(ue0 ue0Var, List<Uri> list, lf3 lf3Var) {
    }

    public boolean cleanUpSession(C2872ug c2872ug) {
        try {
            synchronized (this.mDeathRecipientMap) {
                try {
                    ek1 ek1Var = c2872ug.f16997a;
                    IBinder iBinder = ek1Var == null ? null : ((dk1) ek1Var).f3753a;
                    if (iBinder == null) {
                        return false;
                    }
                    iBinder.unlinkToDeath((IBinder.DeathRecipient) this.mDeathRecipientMap.get(iBinder), 0);
                    this.mDeathRecipientMap.remove(iBinder);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (NoSuchElementException unused) {
            return false;
        }
    }

    public void prefetch(ue0 ue0Var, Uri uri, lf3 lf3Var) {
    }
}
