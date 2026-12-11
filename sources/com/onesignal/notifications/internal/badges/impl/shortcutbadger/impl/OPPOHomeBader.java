package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p000.InterfaceC2374jn;
import p000.f24;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class OPPOHomeBader implements InterfaceC2374jn {

    /* JADX INFO: renamed from: a */
    public int f3068a = -1;

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: a */
    public final List mo2614a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: b */
    public final void mo2615b(Context context, ComponentName componentName, int i) throws f24 {
        if (this.f3068a == i) {
            return;
        }
        this.f3068a = i;
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("app_badge_count", i);
            context.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
        } catch (Throwable unused) {
            throw new f24("Unable to execute Badge By Content Provider");
        }
    }
}
