package p000;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n24 {
    public static final i24 Companion = new i24();

    /* JADX INFO: renamed from: a */
    public final int f10942a = 3;

    /* JADX INFO: renamed from: a */
    public static boolean m7620a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (nz1.m7903b(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return nz1.m7903b(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7621b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (m7620a((SidecarDisplayFeature) list.get(i), (SidecarDisplayFeature) list2.get(i))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final lw4 m7622c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new lw4(mr0.f10746a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        Companion.getClass();
        i24.m4802d(sidecarDeviceState2, i24.m4800b(sidecarDeviceState));
        return new lw4(m7623d(i24.m4801c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m7623d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wf1 wf1VarM7624e = m7624e((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (wf1VarM7624e != null) {
                arrayList.add(wf1VarM7624e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (r6 == 4) goto L25;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.wf1 m7624e(androidx.window.sidecar.SidecarDisplayFeature r5, androidx.window.sidecar.SidecarDeviceState r6) {
        /*
            r4 = this;
            r5.getClass()
            w44 r0 = p000.x44.Companion
            xp0 r1 = p000.xp0.f19103b
            r0.getClass()
            r0 = 0
            int r4 = r4.f10942a
            if (r4 == 0) goto L84
            nq4 r2 = new nq4
            r2.<init>(r5, r4, r1)
            java.lang.String r4 = "Type must be either TYPE_FOLD or TYPE_HINGE"
            j24 r1 = p000.j24.f8129a
            x44 r4 = r2.mo6605b(r4, r1)
            java.lang.String r1 = "Feature bounds must not be 0"
            k24 r2 = p000.k24.f8916a
            x44 r4 = r4.mo6605b(r1, r2)
            java.lang.String r1 = "TYPE_FOLD must have 0 area"
            l24 r2 = p000.l24.f9622a
            x44 r4 = r4.mo6605b(r1, r2)
            java.lang.String r1 = "Feature be pinned to either left or top"
            m24 r2 = p000.m24.f10320a
            x44 r4 = r4.mo6605b(r1, r2)
            java.lang.Object r4 = r4.mo6604a()
            androidx.window.sidecar.SidecarDisplayFeature r4 = (androidx.window.sidecar.SidecarDisplayFeature) r4
            if (r4 != 0) goto L3d
            goto L83
        L3d:
            int r4 = r4.getType()
            r1 = 2
            r2 = 1
            if (r4 == r2) goto L50
            if (r4 == r1) goto L48
            goto L83
        L48:
            uf1 r4 = p000.vf1.Companion
            r4.getClass()
            vf1 r4 = p000.vf1.f17642c
            goto L57
        L50:
            uf1 r4 = p000.vf1.Companion
            r4.getClass()
            vf1 r4 = p000.vf1.f17641b
        L57:
            i24 r3 = p000.n24.Companion
            r3.getClass()
            int r6 = p000.i24.m4800b(r6)
            if (r6 == 0) goto L83
            if (r6 == r2) goto L83
            if (r6 == r1) goto L6f
            r1 = 3
            c51 r2 = p000.c51.f2051b
            if (r6 == r1) goto L71
            r1 = 4
            if (r6 == r1) goto L83
            goto L71
        L6f:
            c51 r2 = p000.c51.f2052c
        L71:
            wf1 r6 = new wf1
            gq r0 = new gq
            android.graphics.Rect r5 = r5.getRect()
            r5.getClass()
            r0.<init>(r5)
            r6.<init>(r0, r4, r2)
            return r6
        L83:
            return r0
        L84:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.n24.m7624e(androidx.window.sidecar.SidecarDisplayFeature, androidx.window.sidecar.SidecarDeviceState):wf1");
    }
}
