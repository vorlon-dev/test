package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Pipeline;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p000.h10;
import p000.jd1;
import p000.lu2;
import p000.nz1;
import p000.or0;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SearchStage extends Stage<SearchStage> {
    public static final Companion Companion = new Companion(null);
    private final Selectable[] addFields;
    private final String languageCode;
    private final Long limit;
    private final Long offset;
    private final BooleanExpression query;
    private final Long retrievalDepth;
    private final Ordering[] sort;

    public /* synthetic */ SearchStage(BooleanExpression booleanExpression, String str, Long l, Ordering[] orderingArr, Long l2, Long l3, Selectable[] selectableArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(booleanExpression, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : orderingArr, (i & 16) != 0 ? null : l2, (i & 32) != 0 ? null : l3, (i & 64) != 0 ? null : selectableArr, (i & 128) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    public static final SearchStage withQuery(BooleanExpression booleanExpression) {
        return Companion.withQuery(booleanExpression);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return or0.f12860a;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStage)) {
            return false;
        }
        SearchStage searchStage = (SearchStage) obj;
        return nz1.m7903b(this.query, searchStage.query) && nz1.m7903b(this.languageCode, searchStage.languageCode) && nz1.m7903b(this.retrievalDepth, searchStage.retrievalDepth) && Arrays.equals(this.sort, searchStage.sort) && nz1.m7903b(this.offset, searchStage.offset) && nz1.m7903b(this.limit, searchStage.limit) && Arrays.equals(this.addFields, searchStage.addFields) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), searchStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        int iHashCode = this.query.hashCode() * 31;
        String str = this.languageCode;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Long l = this.retrievalDepth;
        int iHashCode3 = (iHashCode2 + (l != null ? l.hashCode() : 0)) * 31;
        Ordering[] orderingArr = this.sort;
        int iHashCode4 = (iHashCode3 + (orderingArr != null ? Arrays.hashCode(orderingArr) : 0)) * 31;
        Long l2 = this.offset;
        int iHashCode5 = (iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31;
        Long l3 = this.limit;
        int iHashCode6 = (iHashCode5 + (l3 != null ? l3.hashCode() : 0)) * 31;
        Selectable[] selectableArr = this.addFields;
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((iHashCode6 + (selectableArr != null ? Arrays.hashCode(selectableArr) : 0)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public SearchStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new SearchStage(this.query, this.languageCode, this.retrievalDepth, this.sort, this.offset, this.limit, this.addFields, internalOptions);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public Pipeline.Stage toProtoStage$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        InternalOptions internalOptionsWith$com_google_firebase_firebase_firestore = getOptions$com_google_firebase_firebase_firestore().with$com_google_firebase_firebase_firestore("query", this.query.toProto$com_google_firebase_firebase_firestore(userDataReader));
        String str = this.languageCode;
        if (str != null) {
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("language_code", Values.encodeValue(str));
        }
        Long l = this.retrievalDepth;
        if (l != null) {
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("retrieval_depth", Values.encodeValue(l.longValue()));
        }
        Ordering[] orderingArr = this.sort;
        if (orderingArr != null) {
            ArrayList arrayList = new ArrayList(orderingArr.length);
            for (Ordering ordering : orderingArr) {
                arrayList.add(ordering.toProto$com_google_firebase_firebase_firestore(userDataReader));
            }
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("sort", arrayList);
        }
        Long l2 = this.offset;
        if (l2 != null) {
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("offset", Values.encodeValue(l2.longValue()));
        }
        Long l3 = this.limit;
        if (l3 != null) {
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("limit", Values.encodeValue(l3.longValue()));
        }
        Selectable[] selectableArr = this.addFields;
        if (selectableArr != null) {
            internalOptionsWith$com_google_firebase_firebase_firestore = internalOptionsWith$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("add_fields", Values.encodeValue((Map<String, Value>) StageKt.associateWithoutDuplications(selectableArr, userDataReader)));
        }
        return Stage.Companion.toProtoStage$com_google_firebase_firebase_firestore(getName$com_google_firebase_firebase_firestore(), args$com_google_firebase_firebase_firestore(userDataReader), internalOptionsWith$com_google_firebase_firebase_firestore, userDataReader);
    }

    public final SearchStage withAddFields(Selectable selectable, Selectable... selectableArr) {
        selectable.getClass();
        selectableArr.getClass();
        return new SearchStage(this.query, this.languageCode, this.retrievalDepth, this.sort, this.offset, this.limit, (Selectable[]) h10.m4374P0(jd1.m6413S(selectable), selectableArr).toArray(new Selectable[0]), getOptions$com_google_firebase_firebase_firestore());
    }

    public final SearchStage withLanguageCode(String str) {
        str.getClass();
        return new SearchStage(this.query, str, this.retrievalDepth, this.sort, this.offset, this.limit, this.addFields, getOptions$com_google_firebase_firebase_firestore());
    }

    public final SearchStage withLimit(long j) {
        return new SearchStage(this.query, this.languageCode, this.retrievalDepth, this.sort, this.offset, Long.valueOf(j), this.addFields, getOptions$com_google_firebase_firebase_firestore());
    }

    public final SearchStage withOffset(long j) {
        return new SearchStage(this.query, this.languageCode, this.retrievalDepth, this.sort, Long.valueOf(j), this.limit, this.addFields, getOptions$com_google_firebase_firebase_firestore());
    }

    public final SearchStage withRetrievalDepth(long j) {
        return new SearchStage(this.query, this.languageCode, Long.valueOf(j), this.sort, this.offset, this.limit, this.addFields, getOptions$com_google_firebase_firebase_firestore());
    }

    public final SearchStage withSort(Ordering ordering, Ordering... orderingArr) {
        ordering.getClass();
        orderingArr.getClass();
        return new SearchStage(this.query, this.languageCode, this.retrievalDepth, (Ordering[]) h10.m4374P0(jd1.m6413S(ordering), orderingArr).toArray(new Ordering[0]), this.offset, this.limit, this.addFields, getOptions$com_google_firebase_firebase_firestore());
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final SearchStage withQuery(BooleanExpression booleanExpression) {
            booleanExpression.getClass();
            return new SearchStage(booleanExpression, null, null, null, null, null, null, null, 254, null);
        }

        private Companion() {
        }

        public final SearchStage withQuery(String str) {
            str.getClass();
            return withQuery(Expression.Companion.documentMatches(str));
        }
    }

    public static final SearchStage withQuery(String str) {
        return Companion.withQuery(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStage(BooleanExpression booleanExpression, String str, Long l, Ordering[] orderingArr, Long l2, Long l3, Selectable[] selectableArr, InternalOptions internalOptions) {
        super("search", internalOptions, null);
        booleanExpression.getClass();
        internalOptions.getClass();
        this.query = booleanExpression;
        this.languageCode = str;
        this.retrievalDepth = l;
        this.sort = orderingArr;
        this.offset = l2;
        this.limit = l3;
        this.addFields = selectableArr;
    }
}
