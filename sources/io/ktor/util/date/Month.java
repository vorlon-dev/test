package io.ktor.util.date;

import java.util.Iterator;
import p000.AbstractC2606oe;
import p000.gs0;
import p000.hs0;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public enum Month {
    JANUARY("Jan"),
    FEBRUARY("Feb"),
    MARCH("Mar"),
    APRIL("Apr"),
    MAY("May"),
    JUNE("Jun"),
    JULY("Jul"),
    AUGUST("Aug"),
    SEPTEMBER("Sep"),
    OCTOBER("Oct"),
    NOVEMBER("Nov"),
    DECEMBER("Dec");

    private final String value;
    private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());
    public static final Companion Companion = new Companion(null);

    Month(String str) {
        this.value = str;
    }

    public static gs0 getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Month from(String str) {
            Object next;
            str.getClass();
            Iterator<E> it = Month.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!nz1.m7903b(((Month) next).getValue(), str));
            Month month = (Month) next;
            if (month != null) {
                return month;
            }
            throw new IllegalStateException("Invalid month: ".concat(str).toString());
        }

        private Companion() {
        }

        public final Month from(int i) {
            return (Month) ((hs0) Month.getEntries()).get(i);
        }
    }
}
