package com.wusuowei.miniouploadfile.model;


import lombok.Data;
import lombok.Getter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Data
@Accessors(chain = true)
public class FileUploadInfo {

    //@NotBlank(message = "文件名不能为空")
    private String fileName;

    // @NotNull(message = "文件大小不能为空")
    private Double fileSize;

    // @NotBlank(message = "Content-Type不能为空")
    private String contentType;

    //  @NotNull(message = "分片数量不能为空")
    private Integer partCount;

    // @NotBlank(message = "uploadId 不能为空")
    private String uploadId;

    // 桶名称
    //private String bucketName;

    //md5
    private String fileMd5;

    //文件类型
    private String fileType;

    //已上传的分片索引+1
    private List<Integer> chunkUploadedList;

    //TODO
    //是否完成
    private Boolean completed = false;

    //完成上传的url
    private String url="";

    public FileUploadInfo() {
    }

}

