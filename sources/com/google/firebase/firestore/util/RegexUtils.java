package com.google.firebase.firestore.util;

import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.C0522cg;
import p000.mh2;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RegexUtils {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Value handleMatch(mh2 mh2Var) {
            mh2Var.getClass();
            int i = mh2Var.f10609c;
            if (i > 1) {
                C0522cg.m1952l("At most one capture group is supported");
                return null;
            }
            if (i == 0) {
                String strM7480b = mh2Var.m7480b(0);
                strM7480b.getClass();
                return Values.encodeValue(strM7480b);
            }
            if (mh2Var.m7480b(1) == null) {
                return Values.NULL_VALUE;
            }
            String strM7480b2 = mh2Var.m7480b(1);
            strM7480b2.getClass();
            return Values.encodeValue(strM7480b2);
        }

        private Companion() {
        }
    }
}
