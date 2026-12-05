package com.flyjingfish.openimagelib;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class OpenFragmentDataViewModel extends AndroidViewModel {
    public MutableLiveData<OpenFragmentData> openDataMutableLiveData;

    public OpenFragmentDataViewModel(@NonNull Application application) {
        super(application);
        this.openDataMutableLiveData = new MutableLiveData<>();
    }
}
