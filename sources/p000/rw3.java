package p000;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rw3 extends sw3 implements Iterator, Continuation, h42 {

    /* JADX INFO: renamed from: a */
    public int f15054a;

    /* JADX INFO: renamed from: b */
    public Object f15055b;

    /* JADX INFO: renamed from: c */
    public Continuation f15056c;

    @Override // p000.sw3
    /* JADX INFO: renamed from: b */
    public final Object mo9686b(Object obj, mp3 mp3Var) {
        this.f15055b = obj;
        this.f15054a = 3;
        this.f15056c = mp3Var;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        vz1.getCOROUTINE_SUSPENDED();
        return coroutine_suspended == vz1.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: e */
    public final RuntimeException m9687e() {
        int i = this.f15054a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f15054a);
    }

    @Override // kotlin.coroutines.Continuation
    public final fa0 getContext() {
        return jr0.f8629a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        while (true) {
            i = this.f15054a;
            if (i != 0) {
                break;
            }
            this.f15054a = 5;
            Continuation continuation = this.f15056c;
            continuation.getClass();
            this.f15056c = null;
            continuation.resumeWith(Result.m12273constructorimpl(Unit.INSTANCE));
        }
        if (i == 1) {
            throw null;
        }
        if (i == 2 || i == 3) {
            return true;
        }
        if (i == 4) {
            return false;
        }
        throw m9687e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f15054a;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            qg1.m9207o();
            return null;
        }
        if (i == 2) {
            this.f15054a = 1;
            throw null;
        }
        if (i != 3) {
            throw m9687e();
        }
        this.f15054a = 0;
        Object obj = this.f15055b;
        this.f15055b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        AbstractC2425a.m6890b(obj);
        this.f15054a = 4;
    }
}
