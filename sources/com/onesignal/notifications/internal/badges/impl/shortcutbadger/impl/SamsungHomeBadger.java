package com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.List;
import p000.C2573nq;
import p000.InterfaceC2374jn;
import p000.f24;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class SamsungHomeBadger implements InterfaceC2374jn {

    /* JADX INFO: renamed from: b */
    public static final String[] f3069b = {"_id", Constants.CLASS};

    /* JADX INFO: renamed from: a */
    public final DefaultBadger f3070a = new DefaultBadger();

    /* JADX INFO: renamed from: c */
    public static ContentValues m2616c(ComponentName componentName, int i, boolean z) {
        ContentValues contentValues = new ContentValues();
        if (z) {
            contentValues.put("package", componentName.getPackageName());
            contentValues.put(Constants.CLASS, componentName.getClassName());
        }
        contentValues.put("badgecount", Integer.valueOf(i));
        return contentValues;
    }

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: a */
    public final List mo2614a() {
        return Arrays.asList("com.sec.android.app.launcher", "com.sec.android.app.twlauncher");
    }

    @Override // p000.InterfaceC2374jn
    /* JADX INFO: renamed from: b */
    public final void mo2615b(Context context, ComponentName componentName, int i) throws f24 {
        DefaultBadger defaultBadger = this.f3070a;
        if (defaultBadger != null && C2573nq.m7809a(context, new Intent("android.intent.action.BADGE_COUNT_UPDATE"))) {
            defaultBadger.mo2615b(context, componentName, i);
            return;
        }
        Uri uri = Uri.parse("content://com.sec.badge/apps?notify=true");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f3069b, "package=?", new String[]{componentName.getPackageName()}, null);
            if (cursorQuery != null) {
                String className = componentName.getClassName();
                boolean z = false;
                while (cursorQuery.moveToNext()) {
                    contentResolver.update(uri, m2616c(componentName, i, false), "_id=?", new String[]{String.valueOf(cursorQuery.getInt(0))});
                    if (className.equals(cursorQuery.getString(cursorQuery.getColumnIndex(Constants.CLASS)))) {
                        z = true;
                    }
                }
                if (!z) {
                    contentResolver.insert(uri, m2616c(componentName, i, true));
                }
            }
        } finally {
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        }
    }
}
