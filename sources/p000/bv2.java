package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bv2 {

    /* JADX INFO: renamed from: A */
    public final Notification f1765A;

    /* JADX INFO: renamed from: B */
    public final ArrayList f1766B;

    /* JADX INFO: renamed from: a */
    public final Context f1767a;

    /* JADX INFO: renamed from: e */
    public CharSequence f1771e;

    /* JADX INFO: renamed from: f */
    public CharSequence f1772f;

    /* JADX INFO: renamed from: g */
    public PendingIntent f1773g;

    /* JADX INFO: renamed from: h */
    public IconCompat f1774h;

    /* JADX INFO: renamed from: i */
    public int f1775i;

    /* JADX INFO: renamed from: j */
    public int f1776j;

    /* JADX INFO: renamed from: l */
    public sv2 f1778l;

    /* JADX INFO: renamed from: m */
    public CharSequence f1779m;

    /* JADX INFO: renamed from: n */
    public int f1780n;

    /* JADX INFO: renamed from: o */
    public int f1781o;

    /* JADX INFO: renamed from: p */
    public boolean f1782p;

    /* JADX INFO: renamed from: q */
    public String f1783q;

    /* JADX INFO: renamed from: r */
    public boolean f1784r;

    /* JADX INFO: renamed from: t */
    public Bundle f1786t;

    /* JADX INFO: renamed from: w */
    public String f1789w;

    /* JADX INFO: renamed from: z */
    public final boolean f1792z;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1768b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ArrayList f1769c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public final ArrayList f1770d = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f1777k = true;

    /* JADX INFO: renamed from: s */
    public boolean f1785s = false;

    /* JADX INFO: renamed from: u */
    public int f1787u = 0;

    /* JADX INFO: renamed from: v */
    public int f1788v = 0;

    /* JADX INFO: renamed from: x */
    public int f1790x = 0;

    /* JADX INFO: renamed from: y */
    public int f1791y = 0;

    public bv2(Context context, String str) {
        Notification notification = new Notification();
        this.f1765A = notification;
        this.f1767a = context;
        this.f1789w = str;
        notification.when = System.currentTimeMillis();
        this.f1765A.audioStreamType = -1;
        this.f1776j = 0;
        this.f1766B = new ArrayList();
        this.f1792z = true;
    }

    /* JADX INFO: renamed from: b */
    public static CharSequence m1652b(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    /* JADX INFO: renamed from: a */
    public final Notification m1653a() {
        Notification notificationBuild;
        Bundle bundle;
        RemoteViews remoteViewsMakeHeadsUpContentView;
        RemoteViews remoteViewsMakeBigContentView;
        tv2 tv2Var = new tv2(this);
        bv2 bv2Var = tv2Var.f16520c;
        sv2 sv2Var = bv2Var.f1778l;
        if (sv2Var != null) {
            sv2Var.apply(tv2Var);
        }
        RemoteViews remoteViewsMakeContentView = sv2Var != null ? sv2Var.makeContentView(tv2Var) : null;
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = tv2Var.f16519b;
        if (i >= 26) {
            notificationBuild = builder.build();
        } else {
            Notification notificationBuild2 = builder.build();
            int i2 = tv2Var.f16522e;
            if (i2 != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && i2 == 2) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && i2 == 1) {
                    notificationBuild2.sound = null;
                    notificationBuild2.vibrate = null;
                    notificationBuild2.defaults &= -4;
                }
            }
            notificationBuild = notificationBuild2;
        }
        if (remoteViewsMakeContentView != null) {
            notificationBuild.contentView = remoteViewsMakeContentView;
        }
        if (sv2Var != null && (remoteViewsMakeBigContentView = sv2Var.makeBigContentView(tv2Var)) != null) {
            notificationBuild.bigContentView = remoteViewsMakeBigContentView;
        }
        if (sv2Var != null && (remoteViewsMakeHeadsUpContentView = bv2Var.f1778l.makeHeadsUpContentView(tv2Var)) != null) {
            notificationBuild.headsUpContentView = remoteViewsMakeHeadsUpContentView;
        }
        if (sv2Var != null && (bundle = notificationBuild.extras) != null) {
            sv2Var.addCompatExtras(bundle);
        }
        return notificationBuild;
    }

    /* JADX INFO: renamed from: c */
    public final void m1654c(int i) {
        Notification notification = this.f1765A;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m1655d(int i, boolean z) {
        Notification notification = this.f1765A;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m1656e(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f1767a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(C1261R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(C1261R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f629k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f631b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f1774h = iconCompat;
    }

    /* JADX INFO: renamed from: f */
    public final void m1657f(Uri uri) {
        Notification notification = this.f1765A;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
    }

    /* JADX INFO: renamed from: g */
    public final void m1658g(sv2 sv2Var) {
        if (this.f1778l != sv2Var) {
            this.f1778l = sv2Var;
            if (sv2Var != null) {
                sv2Var.setBuilder(this);
            }
        }
    }
}
