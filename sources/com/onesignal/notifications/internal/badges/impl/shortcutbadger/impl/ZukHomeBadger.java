package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import p000.InterfaceC2374jn;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class ZukHomeBadger implements InterfaceC2374jn {

    /* JADX INFO: renamed from: a */
    public final Uri f3074a = Uri.parse("content://com.android.badge/badge");

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: a */
    public final List mo2614a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: b */
    public final void mo2615b(Context context, ComponentName componentName, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i);
        context.getContentResolver().call(this.f3074a, "setAppBadgeCount", (String) null, bundle);
    }
}
