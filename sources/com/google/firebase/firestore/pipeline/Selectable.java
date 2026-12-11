package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.FieldPath;
import p000.a73;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Selectable extends Expression {
    public static final Companion Companion = new Companion(null);

    public abstract String getAlias$com_google_firebase_firebase_firestore();

    public abstract Expression getExpr$com_google_firebase_firebase_firestore();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Selectable toSelectable(Object obj) {
            obj.getClass();
            if (obj instanceof Selectable) {
                return (Selectable) obj;
            }
            if (obj instanceof String) {
                return Expression.Companion.field((String) obj);
            }
            if (obj instanceof FieldPath) {
                return Expression.Companion.field((FieldPath) obj);
            }
            a73.m208s(obj, "Unknown Selectable type: ");
            return null;
        }

        private Companion() {
        }
    }
}
