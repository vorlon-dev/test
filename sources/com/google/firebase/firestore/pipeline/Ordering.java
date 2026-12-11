package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.MapValue;
import com.google.firestore.p005v1.Value;
import p000.AbstractC2606oe;
import p000.gs0;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Ordering {
    public static final Companion Companion = new Companion(null);
    private final Direction dir;
    private final Expression expr;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public enum Direction {
        ASCENDING(Values.encodeValue("ascending")),
        DESCENDING(Values.encodeValue("descending"));

        private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
        private final Value proto;

        Direction(Value value) {
            this.proto = value;
        }

        public static gs0 getEntries() {
            return $ENTRIES;
        }

        public final Value getProto() {
            return this.proto;
        }
    }

    public Ordering(Expression expression, Direction direction) {
        expression.getClass();
        direction.getClass();
        this.expr = expression;
        this.dir = direction;
    }

    public static final Ordering ascending(Expression expression) {
        return Companion.ascending(expression);
    }

    public static final Ordering descending(Expression expression) {
        return Companion.descending(expression);
    }

    public final String canonicalId$com_google_firebase_firebase_firestore() {
        return this.expr.canonicalId$com_google_firebase_firebase_firestore() + (this.dir == Direction.ASCENDING ? "asc" : "desc");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ordering)) {
            return false;
        }
        Ordering ordering = (Ordering) obj;
        return nz1.m7903b(this.expr, ordering.expr) && this.dir == ordering.dir;
    }

    public final Direction getDir() {
        return this.dir;
    }

    public final Expression getExpr() {
        return this.expr;
    }

    public int hashCode() {
        return this.dir.hashCode() + (this.expr.hashCode() * 31);
    }

    public final Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Value valueBuild = Value.newBuilder().setMapValue(MapValue.newBuilder().putFields("direction", this.dir.getProto()).putFields("expression", this.expr.toProto$com_google_firebase_firebase_firestore(userDataReader))).build();
        valueBuild.getClass();
        return valueBuild;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Ordering ascending(String str) {
            str.getClass();
            return new Ordering(Expression.Companion.field(str), Direction.ASCENDING);
        }

        public final Ordering descending(String str) {
            str.getClass();
            return new Ordering(Expression.Companion.field(str), Direction.DESCENDING);
        }

        private Companion() {
        }

        public final Ordering ascending(Expression expression) {
            expression.getClass();
            return new Ordering(expression, Direction.ASCENDING);
        }

        public final Ordering descending(Expression expression) {
            expression.getClass();
            return new Ordering(expression, Direction.DESCENDING);
        }
    }

    public static final Ordering ascending(String str) {
        return Companion.ascending(str);
    }

    public static final Ordering descending(String str) {
        return Companion.descending(str);
    }
}
