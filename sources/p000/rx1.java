package p000;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.view.MenuItem;
import androidx.browser.trusted.TrustedWebActivityService;
import java.io.File;
import java.io.IOException;
import p008j$.nio.file.Files;
import p008j$.nio.file.StandardCopyOption;
import p008j$.p010io.FileRetargetClass;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rx1 {

    /* JADX INFO: renamed from: a */
    public static Context f15064a;

    /* JADX INFO: renamed from: b */
    public static Boolean f15065b;

    /* JADX INFO: renamed from: a */
    public static Notification m9688a(TrustedWebActivityService trustedWebActivityService, NotificationManager notificationManager, Notification notification, String str, String str2) {
        notificationManager.createNotificationChannel(new NotificationChannel(str, str2, 3));
        if (notificationManager.getNotificationChannel(str).getImportance() == 0) {
            return null;
        }
        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(trustedWebActivityService, notification);
        builderRecoverBuilder.setChannelId(str);
        return builderRecoverBuilder.build();
    }

    /* JADX INFO: renamed from: b */
    public static Notification.Builder m9689b(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* JADX INFO: renamed from: c */
    public static Icon m9690c(Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    /* JADX INFO: renamed from: d */
    public static void m9691d(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i = configuration.colorMode & 3;
        int i2 = configuration2.colorMode & 3;
        if (i != i2) {
            configuration3.colorMode |= i2;
        }
        int i3 = configuration.colorMode & 12;
        int i4 = configuration2.colorMode & 12;
        if (i3 != i4) {
            configuration3.colorMode |= i4;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9692e(NotificationManager notificationManager, String str) {
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(str);
        return notificationChannel == null || notificationChannel.getImportance() != 0;
    }

    /* JADX INFO: renamed from: f */
    public static synchronized boolean m9693f(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f15064a;
        if (context2 != null && (bool = f15065b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f15065b = null;
        if (pd6.m8834A()) {
            f15065b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f15065b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f15065b = Boolean.FALSE;
            }
        }
        f15064a = applicationContext;
        return f15065b.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m9694g(File file, File file2) {
        try {
            Files.move(FileRetargetClass.toPath(file), FileRetargetClass.toPath(file2), StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Intent m9695h(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 0);
    }

    /* JADX INFO: renamed from: i */
    public static Intent m9696i(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, 2);
    }

    /* JADX INFO: renamed from: j */
    public static void m9697j(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    /* JADX INFO: renamed from: k */
    public static void m9698k(Notification.Builder builder) {
        builder.setBadgeIconType(0);
    }

    /* JADX INFO: renamed from: l */
    public static void m9699l(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: m */
    public static void m9700m(Notification.Builder builder, int i) {
        builder.setGroupAlertBehavior(i);
    }

    /* JADX INFO: renamed from: n */
    public static void m9701n(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    /* JADX INFO: renamed from: o */
    public static void m9702o(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    /* JADX INFO: renamed from: p */
    public static void m9703p(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    /* JADX INFO: renamed from: q */
    public static void m9704q(Notification.Builder builder) {
        builder.setSettingsText(null);
    }

    /* JADX INFO: renamed from: r */
    public static void m9705r(Notification.Builder builder) {
        builder.setShortcutId(null);
    }

    /* JADX INFO: renamed from: s */
    public static void m9706s(Notification.Builder builder) {
        builder.setTimeoutAfter(0L);
    }

    /* JADX INFO: renamed from: t */
    public static void m9707t(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    /* JADX INFO: renamed from: u */
    public static void m9708u(Context context, Intent intent) {
        context.startForegroundService(intent);
    }
}
