package p000;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ov2 {
    /* JADX INFO: renamed from: a */
    public static void m8698a(Notification.ProgressStyle progressStyle, int i) {
        progressStyle.setProgress(i);
    }

    /* JADX INFO: renamed from: b */
    public static void m8699b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    /* JADX INFO: renamed from: c */
    public static void m8700c(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setProgressIndeterminate(z);
    }

    /* JADX INFO: renamed from: d */
    public static void m8701d(Notification.ProgressStyle progressStyle, List<pv2> list) {
        for (pv2 pv2Var : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(pv2Var.f13706a).setColor(pv2Var.f13708c).setId(pv2Var.f13707b));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8702e(Notification.ProgressStyle progressStyle, List<qv2> list) {
        for (qv2 qv2Var : list) {
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(qv2Var.f14415a).setColor(qv2Var.f14417c).setId(qv2Var.f14416b));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8703f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    /* JADX INFO: renamed from: g */
    public static void m8704g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    /* JADX INFO: renamed from: h */
    public static void m8705h(Notification.ProgressStyle progressStyle, boolean z) {
        progressStyle.setStyledByProgress(z);
    }
}
