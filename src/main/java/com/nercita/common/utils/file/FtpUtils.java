package com.nercita.common.utils.file;

import net.coobird.thumbnailator.Thumbnails;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * @Auther: wangll
 * @Date: 2019-01-27 14:42
 * @Description:
 */
//@Component
public class FtpUtils {

    private static final String BASE_Dir = "resources";
    private static String hostName;
    private static Integer port;
    private static String userName;
    private static String password;
    private static String rootDirectory;
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

    @Value("${ftp.hostName}")
    private void setHostName(String hostName) {
        FtpUtils.hostName = hostName;
    }

    @Value("${ftp.port}")
    public void setPort(Integer port) {
        FtpUtils.port = port;
    }

    @Value("${ftp.userName}")
    public void setUserName(String userName) {
        FtpUtils.userName = userName;
    }

    @Value("${ftp.password}")
    public void setPassword(String password) {
        FtpUtils.password = password;
    }

    @Value("${ftp.rootDirectory}")
    public void setRootDirectory(String rootDirectory) {
        FtpUtils.rootDirectory = rootDirectory;
    }

    /**
     * 初始化Ftp配置
     *
     * @return
     * @throws
     * @author 王龙龙
     * @date 2017年7月29日
     */
    @Autowired
    private static FTPClient getFtpClient() {
        FTPClient client = new FTPClient();
        try {
            client.setControlEncoding("UTF-8");
            client.connect(hostName, port);
            client.login(userName, password);
            client.enterLocalPassiveMode();
            client.changeWorkingDirectory(rootDirectory);
            client.setDataTimeout(30000);

            return client;
        } catch (Exception e) {
            System.out.println("Ftp服务器连接失败！");
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 调用Ftp文件上传方法（MultipartFile方式）
     *
     * @param listfile
     * @param baseDir
     * @return
     * @throws
     * @author 王龙龙
     * @date 2017年7月29日
     */
    public static String uploadMultipartFile(List<MultipartFile> listfile, String baseDir) throws IOException {
        String fileUrls = "";
        if (listfile != null) {
            baseDir = createPath(baseDir);

            FTPClient client = getFtpClient();
            // 生成FTP目录
            makeDir(baseDir, client);
            for (MultipartFile file : listfile) {

                String fileName = file.getOriginalFilename();
                String fileExt = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
                fileName = encodingFilename(fileExt);
                InputStream inputStream = file.getInputStream();

                boolean flag = saveFile(inputStream, fileName, client);

                File uploadfile = new File(fileName);
                if (flag && useLoop(fileExt)) {
                    try {
                        /******************************** BEGIN 生成缩略图(需优化) *************************/
                        // 生成缩略图
                        if (!uploadfile.exists()) {
                            uploadfile.mkdirs();
                        }
                        file.transferTo(uploadfile);

                        OutputStream os = new ByteArrayOutputStream();
                        Thumbnails.of(uploadfile).size(200, 200).toOutputStream(os);
                        ByteArrayInputStream is = parse(os);
                        /******************************** END 生成缩略图(需优化) *************************/
                        // 生成FTP目录
                        makeDir("thumb", client);
                        saveFile(is, fileName, client);
                        // 指向初始目录 删除临时文件
                        client.changeWorkingDirectory(baseDir);
                    } catch (Exception e) {

                    }
                }
                if (flag) {
                    uploadfile.delete();
                    fileUrls += "/" + baseDir + fileName + ",";
                }
            }
        }
        if (fileUrls.length() > 0) {
            fileUrls = fileUrls.substring(0, fileUrls.length() - 1);
        }

        return fileUrls;
    }


    /**
     * 根据file对象上传文件
     *
     * @param file
     * @param baseDir
     * @param fileExt
     * @return
     * @throws IOException
     */
    public static String uploadFile(File file, String baseDir, String fileExt) throws IOException {

        String fileUrl = "";
        baseDir = createPath(baseDir);
        FTPClient client = getFtpClient();

        // 生成FTP目录
        makeDir(baseDir, client);

        String fileName = encodingFilename(fileExt);
        InputStream inputStream = new FileInputStream(file);

        boolean flag = saveFile(inputStream, fileName, client);
        if (flag) {
            file.delete();
            fileUrl = baseDir + fileName;
        }
        return fileUrl;
    }

    private static void makeDir(String filePath, FTPClient client) {
        // 切换到上传目录 ,filePath需已存在
        try {
            if (!client.changeWorkingDirectory(filePath)) {
                // 如果目录不存在创建目录
                String[] dirs = filePath.split("/");
                if (!client.changeWorkingDirectory(filePath)) {
                    for (String dir : dirs) {
                        if (null == dir || "".equals(dir)) {
                            continue;
                        }
                        client.makeDirectory(dir);
                        client.changeWorkingDirectory(dir);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("创建FTP文件目录出错：" + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 获取基本路径
     *
     * @param baseDir
     * @return
     */
    private static String createPath(String baseDir) {
        String ymd = sdf.format(new Date());
        baseDir = BASE_Dir + "/" + baseDir + "/" + ymd + "/";
        return baseDir;
    }

    /**
     * 保存ftp文件
     *
     * @param inStream
     * @param fileName
     * @param client
     * @return
     * @throws
     * @author 王龙龙
     * @date 2017年7月29日
     */
    private static boolean saveFile(InputStream inStream, String fileName, FTPClient client) {
        boolean result = false;
        try {
            client.setFileType(FTPClient.BINARY_FILE_TYPE);
            client.setBufferSize(1024 * 1024 * 10);
            client.enterLocalPassiveMode();
            client.setFileTransferMode(FTP.STREAM_TRANSFER_MODE);

            result = client.storeFile(fileName, inStream);
        } catch (Exception e) {
            System.out.println("保存FTP文件错误：" + e.getMessage());
            e.printStackTrace();
        } finally {
            if (inStream != null) {
                try {
                    inStream.close();
                } catch (Exception e) {
                    System.out.println("关闭FTP流错误：" + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        return result;
    }

    /**
     * 下载FTP文件
     *
     * @param response
     * @param fileName
     * @return
     * @throws
     * @author 王龙龙
     * @date 2017年7月29日
     */
    public static void downloadFile(HttpServletResponse response, String fileName) {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("multipart/form-data;charset=UTF-8");
        try {
            String path = fileName.substring(0, fileName.lastIndexOf("/") + 1);
            FTPClient client = getFtpClient();
            client.changeWorkingDirectory(path);
            FTPFile[] fs = client.listFiles();
            String newName = fileName.replace(path, "");
            for (FTPFile ff : fs) {
                if (ff.getName().equals(newName)) {
                    response.setCharacterEncoding("utf-8");
                    response.setContentType("multipart/form-data");
                    response.setHeader("Content-Disposition", "attachment;fileName=" + newName);
                    OutputStream os = response.getOutputStream();
                    client.retrieveFile(ff.getName(), os);
                    os.flush();
                    os.close();
                    break;
                }
            }
            client.logout();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * outputStream转inputStream
     *
     * @param out
     * @return
     */
    public static ByteArrayInputStream parse(OutputStream out) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            baos = (ByteArrayOutputStream) out;
            ByteArrayInputStream swapStream = new ByteArrayInputStream(baos.toByteArray());
            return swapStream;
        } catch (Exception e) {

        }
        return null;
    }

    /**
     * 编码文件名
     */
    private static final String encodingFilename(String extension) {
        return new Md5Hash("" + System.nanoTime()).toHex() + "." + extension;
    }

    private static boolean useLoop(String targetValue) {
        String[] arr = {"png", "jpg", "jpeg", "gif", "bmp"};
        for (String s : arr) {
            if (s.equals(targetValue.trim().toLowerCase())) {
                return true;
            }
        }
        return false;
    }
}