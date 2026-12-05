package com.flyjingfish.openimagelib;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PhotosViewModel extends AndroidViewModel {
    MutableLiveData<Boolean> closeViewLiveData;
    MutableLiveData<String> onAddItemListenerLiveData;
    MutableLiveData<String> onAddItemLongListenerLiveData;
    MutableLiveData<String> onAddOnSelectMediaListenerLiveData;
    public MutableLiveData<Boolean> onCanLayoutLiveData;
    MutableLiveData<String> onRemoveItemListenerLiveData;
    MutableLiveData<String> onRemoveItemLongListenerLiveData;
    MutableLiveData<String> onRemoveOnSelectMediaListenerLiveData;
    MutableLiveData<Float> onTouchCloseLiveData;
    MutableLiveData<Float> onTouchScaleLiveData;
    public MutableLiveData<Boolean> transitionEndLiveData;

    public PhotosViewModel(@NonNull Application application) {
        super(application);
        this.closeViewLiveData = new MutableLiveData<>();
        this.transitionEndLiveData = new MutableLiveData<>();
        this.onTouchScaleLiveData = new MutableLiveData<>();
        this.onTouchCloseLiveData = new MutableLiveData<>();
        this.onAddItemListenerLiveData = new MutableLiveData<>();
        this.onAddItemLongListenerLiveData = new MutableLiveData<>();
        this.onRemoveItemListenerLiveData = new MutableLiveData<>();
        this.onRemoveItemLongListenerLiveData = new MutableLiveData<>();
        this.onAddOnSelectMediaListenerLiveData = new MutableLiveData<>();
        this.onRemoveOnSelectMediaListenerLiveData = new MutableLiveData<>();
        this.onCanLayoutLiveData = new MutableLiveData<>();
    }
}
