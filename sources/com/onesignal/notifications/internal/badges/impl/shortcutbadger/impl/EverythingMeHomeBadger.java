package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;
import p000.InterfaceC2374jn;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class EverythingMeHomeBadger implements InterfaceC2374jn {
    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: a */
    public final List mo2614a() {
        return Arrays.asList("me.everything.launcher");
    }

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: b */
    public final void mo2615b(Context context, ComponentName componentName, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("package_name", componentName.getPackageName());
        contentValues.put("activity_name", componentName.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        context.getContentResolver().insert(Uri.parse("content://me.everything.badger/apps"), contentValues);
    }
}
