LOCAL_PATH := $(call my-dir)

#---------------------------------------------------------------

include $(CLEAR_VARS)
LOCAL_MODULE := pdbeatdetection
LOCAL_C_INCLUDES := $(LOCAL_PATH)/C:/Users/moreno/Desktop/gatechtravisbeatdetection-master/pd-0.45-4/src
LOCAL_CFLAGS := -DPD
LOCAL_SRC_FILES := pdbeatdetection.c
LOCAL_LDLIBS := -L$(LOCAL_PATH)/C:/Users/moreno/Desktop/pdlib-joneill2s-pd-for-android/PdCore/libs/armeabi -lpdnative
include $(BUILD_SHARED_LIBRARY)