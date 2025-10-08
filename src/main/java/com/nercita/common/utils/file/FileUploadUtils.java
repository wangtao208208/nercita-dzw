package com.nercita.common.utils.file;

import com.nercita.common.exception.file.FileNameLengthLimitExceededException;
import org.apache.tomcat.util.http.fileupload.FileUploadBase.FileSizeLimitExceededException;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * 文件上传工具类
 *
 * @author wangll
 */
public class FileUploadUtils {
    /**
     * 默认大小 50M
     */
    public static final long DEFAULT_MAX_SIZE = 52428800;

    /**
     * 默认的文件名最大长度
     */
    public static final int DEFAULT_FILE_NAME_LENGTH = 500;

    /**
     * 文件上传
     *
     * @param baseDir 相对应用的基目录
     * @param file    上传的文件
     * @return 返回上传成功的文件名
     * @throws FileSizeLimitExceededException       如果超出最大大小
     * @throws FileNameLengthLimitExceededException 文件名太长
     * @throws IOException                          比如读写文件出错时
     */
    public static final String upload(String baseDir, MultipartFile file)
            throws FileSizeLimitExceededException, FileNameLengthLimitExceededException, IOException {

        int fileNamelength = file.getOriginalFilename().length();
        if (fileNamelength > FileUploadUtils.DEFAULT_FILE_NAME_LENGTH) {
            throw new FileNameLengthLimitExceededException(file.getOriginalFilename(), fileNamelength,
                    FileUploadUtils.DEFAULT_FILE_NAME_LENGTH);
        }

        assertAllowed(file);

        List<MultipartFile> listfiels = new ArrayList<>();
        listfiels.add(file);
      //  return FtpUtils.uploadMultipartFile(listfiels, baseDir);
        return UploadHelper.fileUploades(listfiels, "upload/nongji/");


    }

    /**
     * 上传file对象文件
     *
     * @param baseDir
     * @param file
     * @param fileExt
     * @return
     * @throws IOException
     */
    public static final String uploadFile(String baseDir, File file, String fileExt)
            throws IOException {

        return FtpUtils.uploadFile(file, baseDir, fileExt);
    }

    /**
     * ftp文件下载路径
     *
     * @param response
     * @param fileName
     */
    public static final void download(HttpServletResponse response, String fileName) {
        FtpUtils.downloadFile(response, fileName);
    }

    /**
     * 文件大小校验
     *
     * @param file 上传的文件
     * @return
     * @throws FileSizeLimitExceededException 如果超出最大大小
     */
    public static final void assertAllowed(MultipartFile file) throws FileSizeLimitExceededException {
        long size = file.getSize();
        if (DEFAULT_MAX_SIZE != -1 && size > DEFAULT_MAX_SIZE) {
            throw new FileSizeLimitExceededException("not allowed upload", size, DEFAULT_MAX_SIZE);
        }
    }
}
