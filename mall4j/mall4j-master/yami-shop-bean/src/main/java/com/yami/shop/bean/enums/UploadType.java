/*
 * 
 *
 * 
 *
 * 
 *
 * 
 */

package com.yami.shop.bean.enums;

/**

 * 文件上传方式 1.本地文件上传 2.七牛云
 */
public enum UploadType {

    /**
     * 本地文件上传
     */
    LOCAL(1),

    /**
     * 七牛云
     */
    QINIU(2);

    private Integer num;

    public Integer value() {
        return num;
    }

    UploadType(Integer num) {
        this.num = num;
    }

    public static UploadType instance(Integer value) {
        UploadType[] enums = values();
        for (UploadType statusEnum : enums) {
            if (statusEnum.value().equals(value)) {
                return statusEnum;
            }
        }
        return null;
    }
}
