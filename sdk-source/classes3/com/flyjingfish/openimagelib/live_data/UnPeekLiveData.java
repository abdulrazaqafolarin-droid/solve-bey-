package com.flyjingfish.openimagelib.live_data;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class UnPeekLiveData<T> extends ProtectedUnPeekLiveData<T> {

    public static class Builder<T> {
        public boolean a;

        public UnPeekLiveData<T> create() {
            UnPeekLiveData<T> unPeekLiveData = new UnPeekLiveData<>();
            unPeekLiveData.isAllowNullValue = this.a;
            return unPeekLiveData;
        }

        public Builder<T> setAllowNullValue(boolean z2) {
            this.a = z2;
            return this;
        }
    }

    public UnPeekLiveData(T t2) {
        super(t2);
    }

    public void postValue(T t2) {
        super.postValue(t2);
    }

    @Override // com.flyjingfish.openimagelib.live_data.ProtectedUnPeekLiveData
    public void setValue(T t2) {
        super.setValue(t2);
    }

    public UnPeekLiveData() {
    }
}
