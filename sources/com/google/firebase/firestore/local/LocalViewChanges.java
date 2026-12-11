package com.google.firebase.firestore.local;

import com.google.firebase.firestore.core.DocumentViewChange;
import com.google.firebase.firestore.core.ViewSnapshot;
import com.google.firebase.firestore.model.DocumentKey;
import java.util.ArrayList;
import p000.bs1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LocalViewChanges {
    private final bs1 added;
    private final boolean fromCache;
    private final bs1 removed;
    private final int targetId;

    /* JADX INFO: renamed from: com.google.firebase.firestore.local.LocalViewChanges$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C06591 {

        /* JADX INFO: renamed from: $SwitchMap$com$google$firebase$firestore$core$DocumentViewChange$Type */
        static final /* synthetic */ int[] f2724x33862af7;

        static {
            int[] iArr = new int[DocumentViewChange.Type.values().length];
            f2724x33862af7 = iArr;
            try {
                iArr[DocumentViewChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2724x33862af7[DocumentViewChange.Type.REMOVED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public LocalViewChanges(int i, boolean z, bs1 bs1Var, bs1 bs1Var2) {
        this.targetId = i;
        this.fromCache = z;
        this.added = bs1Var;
        this.removed = bs1Var2;
    }

    public static LocalViewChanges fromViewSnapshot(int i, ViewSnapshot viewSnapshot) {
        bs1 bs1Var = new bs1(DocumentKey.comparator(), new ArrayList());
        bs1 bs1Var2 = new bs1(DocumentKey.comparator(), new ArrayList());
        for (DocumentViewChange documentViewChange : viewSnapshot.getChanges()) {
            int i2 = C06591.f2724x33862af7[documentViewChange.getType().ordinal()];
            if (i2 == 1) {
                bs1Var = bs1Var.m1624a(documentViewChange.getDocument().getKey());
            } else if (i2 == 2) {
                bs1Var2 = bs1Var2.m1624a(documentViewChange.getDocument().getKey());
            }
        }
        return new LocalViewChanges(i, viewSnapshot.isFromCache(), bs1Var, bs1Var2);
    }

    public bs1 getAdded() {
        return this.added;
    }

    public bs1 getRemoved() {
        return this.removed;
    }

    public int getTargetId() {
        return this.targetId;
    }

    public boolean isFromCache() {
        return this.fromCache;
    }
}
