package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import com.zen.music.zenmusic.C1261R;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class tv2 implements su2 {

    /* JADX INFO: renamed from: a */
    public final Context f16518a;

    /* JADX INFO: renamed from: b */
    public final Notification.Builder f16519b;

    /* JADX INFO: renamed from: c */
    public final bv2 f16520c;

    /* JADX INFO: renamed from: d */
    public final Bundle f16521d = new Bundle();

    /* JADX INFO: renamed from: e */
    public final int f16522e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.os.Bundle[]] */
    /* JADX WARN: Type inference failed for: r15v1, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v25, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v33, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence[]] */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v22, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r9v30, types: [android.os.Bundle] */
    public tv2(bv2 bv2Var) {
        ?? r18;
        int i;
        ?? r10;
        int i2;
        ArrayList arrayList;
        xu2 xu2VarM3467c;
        this.f16520c = bv2Var;
        Context context = bv2Var.f1767a;
        ArrayList arrayList2 = bv2Var.f1766B;
        ArrayList<va3> arrayList3 = bv2Var.f1769c;
        ArrayList arrayList4 = bv2Var.f1770d;
        this.f16518a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f16519b = rx1.m9689b(context, bv2Var.f1789w);
        } else {
            this.f16519b = new Notification.Builder(context);
        }
        Notification notification = bv2Var.f1765A;
        ?? r11 = 0;
        int i3 = 2;
        int i4 = 0;
        this.f16519b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(bv2Var.f1771e).setContentText(bv2Var.f1772f).setContentInfo(null).setContentIntent(bv2Var.f1773g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(bv2Var.f1775i).setProgress(bv2Var.f1780n, bv2Var.f1781o, bv2Var.f1782p);
        Notification.Builder builder = this.f16519b;
        IconCompat iconCompat = bv2Var.f1774h;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m506h(context));
        this.f16519b.setSubText(bv2Var.f1779m).setUsesChronometer(false).setPriority(bv2Var.f1776j);
        sv2 sv2Var = bv2Var.f1778l;
        if (sv2Var instanceof ev2) {
            ev2 ev2Var = (ev2) sv2Var;
            PendingIntent pendingIntent = ev2Var.f4607d;
            Integer num = ev2Var.f4611h;
            xu2 xu2VarM3467c2 = pendingIntent == null ? ev2Var.m3467c(C1261R.drawable.ic_call_decline, C1261R.string.call_notification_hang_up_action, num, C1261R.color.call_notification_decline_color, ev2Var.f4608e) : ev2Var.m3467c(C1261R.drawable.ic_call_decline, C1261R.string.call_notification_decline_action, num, C1261R.color.call_notification_decline_color, pendingIntent);
            PendingIntent pendingIntent2 = ev2Var.f4606c;
            if (pendingIntent2 == null) {
                xu2VarM3467c = null;
            } else {
                boolean z = ev2Var.f4609f;
                xu2VarM3467c = ev2Var.m3467c(z ? C1261R.drawable.ic_call_answer_video : C1261R.drawable.ic_call_answer, z ? C1261R.string.call_notification_answer_video_action : C1261R.string.call_notification_answer_action, ev2Var.f4610g, C1261R.color.call_notification_answer_color, pendingIntent2);
            }
            ArrayList arrayList5 = new ArrayList(3);
            arrayList5.add(xu2VarM3467c2);
            ArrayList<xu2> arrayList6 = ev2Var.mBuilder.f1768b;
            if (arrayList6 != null) {
                for (xu2 xu2Var : arrayList6) {
                    xu2Var.getClass();
                    if (!xu2Var.f19189a.getBoolean("key_action_priority")) {
                        arrayList5.add(xu2Var);
                        i3--;
                    }
                    if (xu2VarM3467c != null && i3 == 1) {
                        arrayList5.add(xu2VarM3467c);
                        i3--;
                    }
                }
            }
            if (xu2VarM3467c != null && i3 >= 1) {
                arrayList5.add(xu2VarM3467c);
            }
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                m10157a((xu2) it.next());
            }
        } else {
            Iterator it2 = bv2Var.f1768b.iterator();
            while (it2.hasNext()) {
                m10157a((xu2) it2.next());
            }
        }
        Bundle bundle = bv2Var.f1786t;
        if (bundle != null) {
            this.f16521d.putAll(bundle);
        }
        this.f16519b.setShowWhen(bv2Var.f1777k);
        this.f16519b.setLocalOnly(bv2Var.f1785s);
        this.f16519b.setGroup(bv2Var.f1783q);
        this.f16519b.setSortKey(null);
        this.f16519b.setGroupSummary(bv2Var.f1784r);
        this.f16522e = bv2Var.f1790x;
        this.f16519b.setCategory(null);
        this.f16519b.setColor(bv2Var.f1787u);
        this.f16519b.setVisibility(bv2Var.f1788v);
        this.f16519b.setPublicVersion(null);
        this.f16519b.setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                for (va3 va3Var : arrayList3) {
                    CharSequence charSequence = va3Var.f17559a;
                    String str = va3Var.f17561c;
                    if (str == null) {
                        str = charSequence != null ? "name:" + ((Object) charSequence) : "";
                    }
                    arrayList.add(str);
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C1567ie c1567ie = new C1567ie(arrayList2.size() + arrayList.size());
                    c1567ie.addAll(arrayList);
                    c1567ie.addAll(arrayList2);
                    arrayList2 = new ArrayList(c1567ie);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                this.f16519b.addPerson((String) it3.next());
            }
        }
        if (arrayList4.size() > 0) {
            if (bv2Var.f1786t == null) {
                bv2Var.f1786t = new Bundle();
            }
            Bundle bundle2 = bv2Var.f1786t.getBundle("android.car.EXTENSIONS");
            ?? bundle3 = bundle2 == null ? new Bundle() : bundle2;
            ?? bundle4 = new Bundle((Bundle) bundle3);
            ?? bundle5 = new Bundle();
            int i5 = 0;
            while (i5 < arrayList4.size()) {
                String string = Integer.toString(i5);
                xu2 xu2Var2 = (xu2) arrayList4.get(i5);
                ?? bundle6 = new Bundle();
                if (xu2Var2.f19190b == null && (i2 = xu2Var2.f19194f) != 0) {
                    xu2Var2.f19190b = IconCompat.m502d(r11, "", i2);
                }
                IconCompat iconCompat2 = xu2Var2.f19190b;
                ?? r19 = r11;
                Bundle bundle7 = xu2Var2.f19189a;
                bundle6.putInt("icon", iconCompat2 != null ? iconCompat2.m503e() : i4);
                bundle6.putCharSequence(LinkHeader.Parameters.Title, xu2Var2.f19195g);
                bundle6.putParcelable("actionIntent", xu2Var2.f19196h);
                Bundle bundle8 = bundle7 != null ? new Bundle(bundle7) : new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", xu2Var2.f19192d);
                bundle6.putBundle("extras", bundle8);
                kn3[] kn3VarArr = xu2Var2.f19191c;
                if (kn3VarArr == null) {
                    r10 = r19;
                } else {
                    r10 = new Bundle[kn3VarArr.length];
                    if (kn3VarArr.length > 0) {
                        kn3 kn3Var = kn3VarArr[0];
                        new Bundle();
                        throw r19;
                    }
                }
                bundle6.putParcelableArray("remoteInputs", r10);
                bundle6.putBoolean("showsUserInterface", xu2Var2.f19193e);
                bundle6.putInt("semanticAction", 0);
                bundle5.putBundle(string, bundle6);
                i5++;
                i4 = 0;
                r11 = r19;
            }
            r18 = r11;
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            if (bv2Var.f1786t == null) {
                bv2Var.f1786t = new Bundle();
            }
            bv2Var.f1786t.putBundle("android.car.EXTENSIONS", bundle3);
            this.f16521d.putBundle("android.car.EXTENSIONS", bundle4);
        } else {
            r18 = 0;
        }
        this.f16519b.setExtras(bv2Var.f1786t);
        this.f16519b.setRemoteInputHistory(r18);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            rx1.m9698k(this.f16519b);
            rx1.m9704q(this.f16519b);
            rx1.m9705r(this.f16519b);
            rx1.m9706s(this.f16519b);
            rx1.m9700m(this.f16519b, bv2Var.f1790x);
            if (!TextUtils.isEmpty(bv2Var.f1789w)) {
                this.f16519b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i6 >= 28) {
            for (va3 va3Var2 : arrayList3) {
                Notification.Builder builder2 = this.f16519b;
                va3Var2.getClass();
                p80.m8765a(builder2, p80.m8786v(va3Var2));
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            AbstractC3041yc.m11578g(this.f16519b, bv2Var.f1792z);
            AbstractC3041yc.m11579h(this.f16519b);
        }
        if (i7 >= 31 && (i = bv2Var.f1791y) != 0) {
            jn0.m6552c(this.f16519b, i);
        }
        if (i7 >= 36) {
            AbstractC3071z2.m11868g(this.f16519b);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m10157a(xu2 xu2Var) {
        int i;
        if (xu2Var.f19190b == null && (i = xu2Var.f19194f) != 0) {
            xu2Var.f19190b = IconCompat.m502d(null, "", i);
        }
        IconCompat iconCompat = xu2Var.f19190b;
        boolean z = xu2Var.f19192d;
        Bundle bundle = xu2Var.f19189a;
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompat != null ? iconCompat.m506h(null) : null, xu2Var.f19195g, xu2Var.f19196h);
        kn3[] kn3VarArr = xu2Var.f19191c;
        if (kn3VarArr != null) {
            RemoteInput[] remoteInputArr = new RemoteInput[kn3VarArr.length];
            if (kn3VarArr.length > 0) {
                kn3 kn3Var = kn3VarArr[0];
                throw null;
            }
            for (RemoteInput remoteInput : remoteInputArr) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", z);
        builder.setAllowGeneratedReplies(z);
        bundle2.putInt("android.support.action.semanticAction", 0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            p80.m8784t(builder);
        }
        if (i2 >= 29) {
            AbstractC3041yc.m11580i(builder);
        }
        if (i2 >= 31) {
            jn0.m6551b(builder);
        }
        bundle2.putBoolean("android.support.action.showsUserInterface", xu2Var.f19193e);
        builder.addExtras(bundle2);
        this.f16519b.addAction(builder.build());
    }
}
