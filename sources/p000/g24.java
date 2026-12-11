package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.AdwHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.ApexHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.AsusHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.DefaultBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.EverythingMeHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.HuaweiHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NewHtcHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NovaHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.OPPOHomeBader;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.SamsungHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.SonyHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.VivoHomeBadger;
import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.ZukHomeBadger;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g24 {

    /* JADX INFO: renamed from: a */
    public static final LinkedList f5562a;

    /* JADX INFO: renamed from: b */
    public static InterfaceC2374jn f5563b;

    /* JADX INFO: renamed from: c */
    public static ComponentName f5564c;

    static {
        LinkedList linkedList = new LinkedList();
        f5562a = linkedList;
        linkedList.add(AdwHomeBadger.class);
        linkedList.add(ApexHomeBadger.class);
        linkedList.add(NewHtcHomeBadger.class);
        linkedList.add(NovaHomeBadger.class);
        linkedList.add(SonyHomeBadger.class);
        linkedList.add(AsusHomeBadger.class);
        linkedList.add(HuaweiHomeBadger.class);
        linkedList.add(OPPOHomeBader.class);
        linkedList.add(SamsungHomeBadger.class);
        linkedList.add(ZukHomeBadger.class);
        linkedList.add(VivoHomeBadger.class);
        linkedList.add(EverythingMeHomeBadger.class);
    }

    private g24() {
    }

    /* JADX INFO: renamed from: a */
    public static void m4007a(Context context, int i) {
        InterfaceC2374jn interfaceC2374jn;
        if (f5563b == null) {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage != null) {
                f5564c = launchIntentForPackage.getComponent();
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
                if (resolveInfoResolveActivity != null && !resolveInfoResolveActivity.activityInfo.name.toLowerCase().contains("resolver")) {
                    String str = resolveInfoResolveActivity.activityInfo.packageName;
                    Iterator it = f5562a.iterator();
                    while (it.hasNext()) {
                        try {
                            interfaceC2374jn = (InterfaceC2374jn) ((Class) it.next()).newInstance();
                        } catch (Exception unused) {
                            interfaceC2374jn = null;
                        }
                        if (interfaceC2374jn != null && interfaceC2374jn.mo2614a().contains(str)) {
                            f5563b = interfaceC2374jn;
                            break;
                        }
                    }
                    if (f5563b == null) {
                        String str2 = Build.MANUFACTURER;
                        if (str2.equalsIgnoreCase("ZUK")) {
                            f5563b = new ZukHomeBadger();
                        } else if (str2.equalsIgnoreCase("OPPO")) {
                            f5563b = new OPPOHomeBader();
                        } else if (str2.equalsIgnoreCase("VIVO")) {
                            f5563b = new VivoHomeBadger();
                        } else {
                            f5563b = new DefaultBadger();
                        }
                    }
                }
            } else {
                Log.e("ShortcutBadger", "Unable to find launch intent for package " + context.getPackageName());
            }
            throw new f24("No default launcher available");
        }
        try {
            f5563b.mo2615b(context, f5564c, i);
        } catch (Exception e) {
            throw new f24("Unable to execute badge", e);
        }
    }
}
