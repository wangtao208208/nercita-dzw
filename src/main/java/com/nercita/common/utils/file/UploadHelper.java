package com.nercita.common.utils.file;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.List;

public class UploadHelper {
    public static final String UPLOAD_BASE_PATH = UploadHelper.class.getResource("/").getPath();

    public static final String[] IMAGE_SUFFIXES = new String[]{"jpg", "png", "gif", "bmp"};

    public static String ISOtoGBK(String inputStr) {
        try {
            if (inputStr == null || inputStr.equals("")) {
                return "";
            } else if (inputStr.equals(new String(inputStr.getBytes(), "GBK"))) {
                return inputStr;
            } else {
                return new String(inputStr.trim().getBytes("ISO-8859-1"), "GBK");

            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String ISOtoUTF8(String inputStr) {
        try {
            if (inputStr == null || inputStr.equals("")) {
                return "";
            } else if (inputStr.equals(new String(inputStr.getBytes(), "UTF-8"))) {
                return inputStr;
            } else {
                return new String(inputStr.trim().getBytes("ISO-8859-1"), "UTF-8");

            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String GBKtoISO(String inputStr) {
        try {
            if (inputStr == null || inputStr.equals("")) {
                return "";
            } else if (inputStr.equals(new String(inputStr.getBytes(), "ISO-8859-1"))) {
                return inputStr;
            } else {
                return new String(inputStr.trim().getBytes("GBK"), "ISO-8859-1");

            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String GBKtoUTF8(String inputStr) {
        try {
            if (inputStr == null || inputStr.equals("")) {
                return "";
            } else if (inputStr.equals(new String(inputStr.getBytes(), "UTF-8"))) {
                return inputStr;
            } else if (inputStr.equals(new String(inputStr.getBytes("UTF-8"), "UTF-8"))) {
                return inputStr;
            } else {
                return new String(gbk2utf8(inputStr), "UTF-8");
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return "";
    }

    private static byte[] gbk2utf8(String chenese) {
        char c[] = chenese.toCharArray();
        byte[] fullByte = new byte[3 * c.length];
        for (int i = 0; i < c.length; i++) {
            int m = c[i];
            String word = Integer.toBinaryString(m);

            StringBuffer sb = new StringBuffer();
            int len = 16 - word.length();
            for (int j = 0; j < len; j++) {
                sb.append("0");
            }
            sb.append(word);
            sb.insert(0, "1110");
            sb.insert(8, "10");
            sb.insert(16, "10");

            String s1 = sb.substring(0, 8);
            String s2 = sb.substring(8, 16);
            String s3 = sb.substring(16);

            byte b0 = Integer.valueOf(s1, 2).byteValue();
            byte b1 = Integer.valueOf(s2, 2).byteValue();
            byte b2 = Integer.valueOf(s3, 2).byteValue();
            byte[] bf = new byte[3];
            bf[0] = b0;
            fullByte[i * 3] = bf[0];
            bf[1] = b1;
            fullByte[i * 3 + 1] = bf[1];
            bf[2] = b2;
            fullByte[i * 3 + 2] = bf[2];

        }
        return fullByte;
    }

    /**
     * 判断当前上传文件是否为图片
     *
     * @param 上传文件
     * @return
     */
    public static boolean isImageFile(MultipartFile file) {

        if (file == null || file.getSize() <= 0) {
            return false;
        }

        String suffix = getSuffix(file);

        boolean flag = false;
        for (String s : UploadHelper.IMAGE_SUFFIXES) {
            if (suffix.equalsIgnoreCase(s)) {
                flag = true;
                break;
            }
        }

        return flag;
    }

    /**
     * 获取上传文件的后缀
     *
     * @param 上传文件
     * @return
     */
    public static String getSuffix(MultipartFile file) {

        String originalFilename = file.getOriginalFilename();
        int index = originalFilename.lastIndexOf(".");

        if (index < 0) {
            return "";
        }

        String suffix = originalFilename.substring(index + 1).toLowerCase();
        return suffix;
    }

    /**
     * 判断上传文件是否超过最大大小
     *
     * @param 上传文件
     * @param 最大文件大小
     * @return
     */
    public static boolean checkSize(MultipartFile file, long maxSize) {

        long fileSize = file.getSize();
        return fileSize < maxSize;
    }

    /**
     * 保存图像文件
     *
     * @param file
     * @param basePath
     * @return
     */
    public static String saveImageFile(MultipartFile file, String basePath) {

        if (!isImageFile(file)) {
            return "";
        }

        String fileName = UploadHelper.saveFile(file, basePath);
        return fileName;
    }

    /**
     * 报错上传文件
     *
     * @param file
     * @param 上报目录
     * @return
     */
    public static String saveFile(MultipartFile file, String basePath) {

        String suffix = getSuffix(file);
        String saveFilename = String.format("%s.%s", String.valueOf(System.currentTimeMillis()), suffix);

        String savePath = basePath + File.separator + saveFilename;

        try {
            file.transferTo(new File(savePath));
            System.out.println("文件保存至" + savePath);
            return saveFilename;

        } catch (Exception e) {
            System.out.println("++++++upload error:" + e.getMessage());
            return null;
        }
    }

    /**
     * 下载方法
     *
     * @param request
     * @param name
     * @param oldfile
     * @return
     * @author husk
     */
    public static String[] filedownUrl(MultipartHttpServletRequest request, String fileName, String name,
                                       String oldfile) {

        if (oldfile != null && !"".equals(oldfile.trim())) {
            File oldFile =
                    new File(request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator + oldfile);// ԭ
            // ļ
            if (oldFile.exists()) {
                oldFile.delete();
            }
        }
        MultipartFile multipartFile = request.getFile(name);
        String nowName[] = null;
        if (multipartFile != null && multipartFile.getOriginalFilename() != null && !"".equals(multipartFile.getOriginalFilename().trim())) {
            try {
                File outFile =
                        new File(request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator);// ·
                if (!outFile.exists()) {
                    outFile.mkdirs();
                }

                nowName = new String[2];

                String filename = multipartFile.getOriginalFilename();
                nowName[0] = filename;

                filename = filename.substring(filename.lastIndexOf("."), filename.length());

                String downPath =
                        request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator + System.currentTimeMillis() + filename;
                nowName[1] = System.currentTimeMillis() + filename;

                OutputStream out = new FileOutputStream(downPath);
                InputStream input = multipartFile.getInputStream();

                byte[] by = new byte[1024];

                while (input.read(by) != -1) {
                    out.write(by);
                }
                out.flush();
                out.close();
                input.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return nowName;
    }

    /**
     * @param request
     * @param fileName
     * @param name
     * @param oldfile
     * @Description:文件下载通用方法
     * @author zhangmy
     * @version V1.0
     * @date 2016年8月5日 下午3:28:03
     */
    public static String[] fileUpload(MultipartHttpServletRequest request, String fileName, String name,
                                      String oldfile) {
        System.out.println(fileName + "..." + name + "..." + oldfile + "...");
        if (oldfile != null && !"".equals(oldfile.trim())) {// 如果不为空就是修改 找到
            // 并删除这个文件再上传
            File oldFile =
                    new File(request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator + oldfile);
            if (oldFile.exists()) {
                oldFile.delete();
            }
        }
        MultipartFile multipartFile = request.getFile(name);
        String nowName[] = null;
        if (multipartFile != null && multipartFile.getOriginalFilename() != null && !"".equals(multipartFile.getOriginalFilename().trim())) {
            try {
                File outFile =
                        new File(request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator);
                if (!outFile.exists()) {
                    outFile.mkdirs();
                }
                nowName = new String[4];

                String filename = multipartFile.getOriginalFilename();
                Long filesize = multipartFile.getSize();// 上传文件大小
                nowName[0] = filename;
                // 表中参数
                String hzm = filename.substring(filename.lastIndexOf(".") + 1, filename.length());// 不带点后缀名
                String qdhzm = filename.substring(0, filename.indexOf("."));// 去掉.和后缀名
                filename = filename.substring(filename.lastIndexOf("."), filename.length());// 带点后缀名
                String downPath =
                        request.getSession().getServletContext().getRealPath(File.separator + "file/" + fileName) + File.separator + qdhzm + "-" + System.currentTimeMillis() + filename;
                nowName[1] = "file/" + fileName + "/" + qdhzm + "-" + System.currentTimeMillis() + filename; // 文件存储路径
                nowName[2] = filesize.toString();// 上传文件大小
                nowName[3] = hzm;// 后缀名
                OutputStream out = new FileOutputStream(downPath);
                InputStream input = multipartFile.getInputStream();
                byte[] by = new byte[1024];
                while (input.read(by) != -1) {
                    out.write(by);
                }
                out.flush();
                out.close();
                input.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return nowName;
    }

    /**
     * @param response
     * @param request
     * @param fileName
     * @param fileUrl
     * @throws IOException
     * @Description:标准下载
     * @author zhangmy
     * @version V1.0
     * @date 2016年8月5日 下午5:42:01
     */
    public static void fileDownload(HttpServletResponse response, HttpServletRequest request, String fileName,
                                    String fileUrl) throws IOException {
        if (new File(fileUrl).exists()) {
            BufferedInputStream bis = new BufferedInputStream(new FileInputStream(fileUrl));
            ;
            BufferedOutputStream bos = new BufferedOutputStream(response.getOutputStream());
            String downloadName = fileName + fileUrl.substring(fileUrl.lastIndexOf("."), fileUrl.length());
            try {
                response.setContentType("text/html;charset=UTF-8");
                response.setContentType("application/download");
                request.setCharacterEncoding("UTF-8");
                long fileLength = new File(fileUrl).length();
                // new String(downloadName.getBytes("GB2312"), "ISO_8859_1")
                // 是为了处理中文乱码的问题
                response.setHeader("Content-Disposition", "attachment;filename=" + new String(downloadName.getBytes(
                        "GB2312"), "ISO_8859_1"));
                response.setHeader("Content-Length", String.valueOf(fileLength));
                byte[] buff = new byte[2048];
                int bytesRead;
                while (-1 != (bytesRead = bis.read(buff, 0, buff.length))) {
                    bos.write(buff, 0, bytesRead);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                bis.close();
                bos.close();
            }
        }
    }

    /**
     * 标准文件上传（根路径为classpath）
     *
     * @param file     文件名称
     * @param filePath 文件项目内指定路径
     * @return 文件项目内指定路径及名称
     * @author zhangmy
     * @date 2020-4-1
     * @deprecated 由于路径指定问题，本方法慎用！！！ 推荐使用：fileUpload(MultipartFile file, String basePath, String filePath)
     */
    public static String fileUpload(MultipartFile file, String filePath) {
        return fileUpload(file, UPLOAD_BASE_PATH, filePath);
    }

    /**
     * 标准上传
     *
     * @param file     文件名称
     * @param basePath 上传根目录路径
     * @param filePath 文件项目内指定路径
     * @author zhangmy
     * @author gcl (修改）
     * @update zhangmy 20200401 进行健壮性优化
     * @version V1.0
     * @date 2016年8月19日 上午10:54:46
     */
    public static String fileUpload(MultipartFile file, String basePath, String filePath) {
        if (file != null) {
            String fileName = file.getOriginalFilename();
            if (fileName != null && !"".equals(fileName.trim())) {
                try {
                    if (fileName.contains(".")) {
                        fileName = System.currentTimeMillis() + fileName.substring(fileName.lastIndexOf("."));
                    }
                    String filePathAndName = filePath + "/" + fileName;
                    File currentFile = new File(basePath + filePathAndName);
                    if (!currentFile.getParentFile().exists()) {
                        currentFile.getParentFile().mkdirs();
                    }
                    if (currentFile.exists()) {
                        currentFile.delete();
                    }
                    file.transferTo(currentFile);
                    return filePathAndName;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return "failed";
    }

    /**
     * 多个文件上传
     *
     * @param file
     * @param uploadPath
     * @return
     */
    public static String fileUploades(List<MultipartFile> myfiles, String uploadPath) {
    	/*String upFileName = file.getOriginalFilename();
    	if (file != null && upFileName != null && !"".equals(upFileName.trim())) {
    		try {
    			File outFile = new File(uploadPath + File.separator);
    			if (!outFile.exists()) {
    				outFile.mkdirs();
    			}
    			File myFile = new File(uploadPath + File.separator + new Date().getTime() + upFileName.substring
    			(upFileName.lastIndexOf("."), upFileName.length()));

    			if (myFile.exists()) {
    				myFile.delete();
    			}
    			file.transferTo(myFile);
    			return myFile.toString();
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
    	}*/
        return "failed";
    }

    public static void deleteFile(String fileUrl) {
        if (fileUrl != null) {
            try {
                File file = new File(fileUrl);
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
